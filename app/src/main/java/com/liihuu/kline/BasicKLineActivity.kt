package com.liihuu.kline

import android.os.Bundle
import android.view.LayoutInflater
import androidx.appcompat.widget.Toolbar
import androidx.viewbinding.ViewBinding
import com.liihuu.kline.databinding.ActivityBasicKlineBinding
import com.liihuu.kline.utils.DataUtils
import com.liihuu.klinechart.KLineChartView

/**
 * @Author lihu hu_li888@foxmail.com
 * @Date 2019-09-23-23:23
 */
open class BasicKLineActivity<VB : ViewBinding> : BasicActivity<VB>() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val dataList = DataUtils.generatedKLineDataList(generatedKLineDataCount())
        binding.getKLineChart()?.addData(dataList)
    }

    /**
     * 子类可以覆盖，返回自定义 VB 的 inflate 方法
     * 默认返回 ActivityBasicKlineBinding 的 inflate（可选）
     */
    override fun getViewBindingInflater(): (LayoutInflater) -> VB {
        @Suppress("UNCHECKED_CAST")
        return { inflater -> ActivityBasicKlineBinding.inflate(inflater) as VB }
    }

    override fun getToolbarFromBinding(binding: VB): Toolbar {
        return (binding as ActivityBasicKlineBinding).appBarLayout.toolbar
    }

    private fun <B : ViewBinding> B.getKLineChart(): KLineChartView? {
        return try {
            val field = this::class.java.getDeclaredField("klineLayout")
            val klineLayout = field.get(this)
            val kLineChart = klineLayout::class.java.getDeclaredField("kLineChart")
            kLineChart.get(klineLayout) as? KLineChartView
        } catch (e: Exception) {
            null
        }
    }

    /**
     * 获取需要生成k线数据的个数
     * @return Int
     */
    open fun generatedKLineDataCount(): Int = 2000
}