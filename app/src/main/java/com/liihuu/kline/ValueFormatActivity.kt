package com.liihuu.kline

import android.os.Bundle
import com.liihuu.kline.databinding.ActivityBasicKlineBinding
import com.liihuu.kline.utils.formatDate
import com.liihuu.kline.utils.formatDecimal
import com.liihuu.klinechart.component.*

/**
 * @Author lihu hu_li888@foxmail.com
 * @Date 2019-09-30-11:05
 */
class ValueFormatActivity : BasicKLineActivity<ActivityBasicKlineBinding>() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding.klineLayout.kLineChart.candle.valueFormatter = object: Candle.ValueFormatter {
            override fun format(value: String?): String = value?.format("%5.f") ?: "--"
        }
        binding.klineLayout.kLineChart.tooltip.valueFormatter = object: Tooltip.ValueFormatter {
            override fun format(seat: Int, indicatorType: String?, value: String): String {
                when (seat) {
                    Tooltip.ValueFormatter.CHART -> {
                        return when (indicatorType) {
                            Indicator.Type.MA -> value.toDouble().formatDecimal(3)
                            Indicator.Type.MACD -> value.toDouble().formatDecimal(5)
                            else -> value.toDouble().formatDecimal(1)
                        }
                    }
                    Tooltip.ValueFormatter.X_AXIS -> {
                        val timestamp = value.toLong()
                        return timestamp.formatDate("HH:mm")
                    }
                    Tooltip.ValueFormatter.Y_AXIS -> return value.toDouble().formatDecimal(1)
                }
                return "--"
            }
        }
        binding.klineLayout.kLineChart.xAxis.valueFormatter = object: XAxis.ValueFormatter {
            override fun format(value: Long): String = value.formatDate("HH:mm")
        }
        binding.klineLayout.kLineChart.yAxis.valueFormatter = object: YAxis.ValueFormatter {
            override fun format(indicatorType: String, value: Double): String = value.formatDecimal(1)
        }
    }
}