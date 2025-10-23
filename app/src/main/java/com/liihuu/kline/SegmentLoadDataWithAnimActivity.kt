package com.liihuu.kline

import android.os.Bundle
import android.os.Handler
import android.view.LayoutInflater
import android.view.View
import androidx.appcompat.widget.Toolbar
import com.liihuu.kline.databinding.ActivitySegmentLoadDataWithAnimBinding
import com.liihuu.kline.utils.DataUtils
import com.liihuu.klinechart.KLineChartView

/**
 * @Author lihu hu_li888@foxmail.com
 * @Date 2019-09-24-19:09
 */
class SegmentLoadDataWithAnimActivity : BasicKLineActivity<ActivitySegmentLoadDataWithAnimBinding>() {

    private val h = Handler {
        when (it.what) {
            SegmentLoadDataActivity.MESSAGE_LOAD_MORE -> {
                binding.loadingView.stop()
                binding.loadingView.visibility = View.GONE
                val chartDataList = binding.klineLayout.kLineChart.getDataList()
                val dataList = DataUtils.generatedKLineDataList(200, chartDataList[0].openPrice, false)
                binding.klineLayout.kLineChart.loadComplete()
                binding.klineLayout.kLineChart.addData(dataList)
            }
        }
        return@Handler true
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding.klineLayout.kLineChart.loadMoreListener = object: KLineChartView.LoadMoreListener {
            override fun loadMore() {
                binding.loadingView.visibility = View.VISIBLE
                binding.loadingView.start()
                h.sendEmptyMessageDelayed(
                    SegmentLoadDataActivity.MESSAGE_LOAD_MORE,
                    SegmentLoadDataActivity.MESSAGE_DELAY_TIME
                )
            }
        }
    }

    override fun getViewBindingInflater(): (LayoutInflater) -> ActivitySegmentLoadDataWithAnimBinding {
        return ActivitySegmentLoadDataWithAnimBinding::inflate
    }

    override fun getToolbarFromBinding(binding: ActivitySegmentLoadDataWithAnimBinding): Toolbar {
        return binding.appBarLayout.toolbar
    }

    override fun generatedKLineDataCount(): Int = 200
}