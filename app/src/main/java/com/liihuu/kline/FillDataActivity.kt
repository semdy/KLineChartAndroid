package com.liihuu.kline

import android.os.Bundle
import android.os.Handler
import android.view.LayoutInflater
import androidx.appcompat.widget.Toolbar
import com.liihuu.kline.databinding.ActivityFillDataBinding
import com.liihuu.kline.utils.DataUtils
import com.liihuu.klinechart.model.KLineModel

/**
 * @Author lihu hu_li888@foxmail.com
 * @Date 2019-09-24-22:47
 */
class FillDataActivity : BasicKLineActivity<ActivityFillDataBinding>() {
    private lateinit var fillDataList: MutableList<KLineModel>
    private var fillDataPos = 0

    companion object {
        const val MESSAGE_FILL_DATA = 0x002
        const val FILL_DATA_DELAY_TIME = 500L
    }

    private val h = Handler {
        when (it.what) {
            MESSAGE_FILL_DATA -> {
                binding.klineLayout.kLineChart.addData(fillDataList[fillDataPos])
                fillDataPos++
                sendDelayMessage()
            }
        }
        return@Handler true
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val dataList = binding.klineLayout.kLineChart.getDataList()
        fillDataList = DataUtils.generatedKLineDataList(2000, dataList[dataList.size - 1].closePrice)
        binding.btnFillData.setOnClickListener {
            h.removeMessages(MESSAGE_FILL_DATA)
            sendDelayMessage()
        }
    }

    override fun getViewBindingInflater(): (LayoutInflater) -> ActivityFillDataBinding {
        return ActivityFillDataBinding::inflate
    }

    override fun getToolbarFromBinding(binding: ActivityFillDataBinding): Toolbar {
        return binding.appBarLayout.toolbar
    }

    override fun generatedKLineDataCount(): Int = 200

    private fun sendDelayMessage() {
        if (fillDataPos < fillDataList.size) {
            h.sendEmptyMessageDelayed(MESSAGE_FILL_DATA, FILL_DATA_DELAY_TIME)
        }
    }

    override fun onDestroy() {
        h.removeMessages(MESSAGE_FILL_DATA)
        super.onDestroy()
    }

}