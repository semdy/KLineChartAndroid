package com.liihuu.kline

import android.view.Menu
import android.view.MenuItem
import android.widget.ArrayAdapter
import androidx.appcompat.app.AlertDialog
import com.liihuu.kline.databinding.ActivityBasicKlineBinding
import com.liihuu.klinechart.component.Indicator

/**
 * @Author lihu hu_li888@foxmail.com
 * @Date 2018/12/28-20:48
 */
class StyleSettingActivity : BasicKLineActivity<ActivityBasicKlineBinding>(){
    
    override fun onCreateOptionsMenu(menu: Menu?): Boolean {
        menuInflater.inflate(R.menu.menu_kchart_setting, menu)
        return true
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        when (item.itemId) {

            R.id.grid_line -> {
                binding.klineLayout.kLineChart.grid.displayGridLine = !binding.klineLayout.kLineChart.grid.displayGridLine
                binding.klineLayout.kLineChart.invalidate()
            }

            R.id.show_hide_vol_index -> {
                binding.klineLayout.kLineChart.setShowVolIndicatorChart(!binding.klineLayout.kLineChart.isDisplayVolChart())
                binding.klineLayout.kLineChart.invalidate()
            }

            R.id.show_hide_index -> {
                val indexType = if (binding.klineLayout.kLineChart.isDisplayIndicatorChart()) Indicator.Type.NO else Indicator.Type.MACD
                binding.klineLayout.kLineChart.setSubIndicatorType(indexType)
                binding.klineLayout.kLineChart.invalidate()
            }

            R.id.candle_style -> {
                val arrayAdapter = ArrayAdapter<String>(this, android.R.layout.simple_list_item_1, resources.getStringArray(R.array.candle_style))
                AlertDialog.Builder(this)
                    .setTitle(R.string.candle_style)
                    .setAdapter(arrayAdapter) {
                            dialog, which ->
                        binding.klineLayout.kLineChart.candle.candleStyle = which
                        binding.klineLayout.kLineChart.invalidate()
                        dialog.dismiss()
                    }.create().show()
            }

            R.id.main_chart_type -> {
                val arrayAdapter = ArrayAdapter<String>(this, android.R.layout.simple_list_item_1, resources.getStringArray(R.array.main_chart_style))
                AlertDialog.Builder(this)
                    .setTitle(R.string.main_chart_type)
                    .setAdapter(arrayAdapter) {
                            dialog, which ->
                        binding.klineLayout.kLineChart.candle.chartStyle = which
                        binding.klineLayout.kLineChart.invalidate()
                        dialog.dismiss()
                    }.create().show()
            }

            R.id.mark_highest_price -> {
                binding.klineLayout.kLineChart.candle.displayHighestPriceMark = !binding.klineLayout.kLineChart.candle.displayHighestPriceMark
                binding.klineLayout.kLineChart.invalidate()
            }

            R.id.mark_lowest_price -> {
                binding.klineLayout.kLineChart.candle.displayLowestPriceMark = !binding.klineLayout.kLineChart.candle.displayLowestPriceMark
                binding.klineLayout.kLineChart.invalidate()
            }

            R.id.mark_last_price -> {
                binding.klineLayout.kLineChart.candle.displayLastPriceMark = !binding.klineLayout.kLineChart.candle.displayLastPriceMark
                binding.klineLayout.kLineChart.invalidate()
            }

            R.id.mark_last_price_style -> {
                val arrayAdapter = ArrayAdapter<String>(this, android.R.layout.simple_list_item_1, resources.getStringArray(R.array.line_style))
                AlertDialog.Builder(this)
                    .setTitle(R.string.mark_last_price_style)
                    .setAdapter(arrayAdapter) {
                            dialog, which ->
                        binding.klineLayout.kLineChart.candle.lastPriceMarkLineStyle = which
                        binding.klineLayout.kLineChart.invalidate()
                        dialog.dismiss()
                    }.create().show()
            }

            R.id.cross_line_style -> {
                val arrayAdapter = ArrayAdapter<String>(this, android.R.layout.simple_list_item_1, resources.getStringArray(R.array.line_style))
                AlertDialog.Builder(this)
                    .setTitle(R.string.cross_line_style)
                    .setAdapter(arrayAdapter) {
                            dialog, which ->
                        binding.klineLayout.kLineChart.tooltip.crossLineStyle = which
                        binding.klineLayout.kLineChart.invalidate()
                        dialog.dismiss()
                    }.create().show()
            }

            R.id.index_tooltip_text_display_rule -> {
                val arrayAdapter = ArrayAdapter<String>(this, android.R.layout.simple_list_item_1, resources.getStringArray(R.array.index_tooltip_display_rule))
                AlertDialog.Builder(this)
                    .setTitle(R.string.index_tooltip_text_display_rule)
                    .setAdapter(arrayAdapter) {
                            dialog, which ->
                        binding.klineLayout.kLineChart.tooltip.indicatorDisplayRule = which
                        binding.klineLayout.kLineChart.invalidate()
                        dialog.dismiss()
                    }.create().show()
            }

            R.id.show_hide_x_axis_line -> {
                binding.klineLayout.kLineChart.xAxis.displayAxisLine = !binding.klineLayout.kLineChart.xAxis.displayAxisLine
                binding.klineLayout.kLineChart.invalidate()
            }

            R.id.show_hide_x_axis_text -> {
                binding.klineLayout.kLineChart.xAxis.displayTickText = !binding.klineLayout.kLineChart.xAxis.displayTickText
                binding.klineLayout.kLineChart.invalidate()
            }

            R.id.show_hide_x_axis_tick_line -> {
                binding.klineLayout.kLineChart.xAxis.displayTickLine = !binding.klineLayout.kLineChart.xAxis.displayTickLine
                binding.klineLayout.kLineChart.invalidate()
            }

            R.id.show_hide_x_axis_separator_line -> {
                binding.klineLayout.kLineChart.xAxis.displaySeparatorLine = !binding.klineLayout.kLineChart.xAxis.displaySeparatorLine
                binding.klineLayout.kLineChart.invalidate()
            }

            R.id.x_axis_separator_line_style -> {
                val arrayAdapter = ArrayAdapter<String>(this, android.R.layout.simple_list_item_1, resources.getStringArray(R.array.line_style))
                AlertDialog.Builder(this)
                    .setTitle(R.string.x_axis_separator_line_style)
                    .setAdapter(arrayAdapter) {
                            dialog, which ->
                        binding.klineLayout.kLineChart.xAxis.separatorLineStyle = which
                        binding.klineLayout.kLineChart.invalidate()
                        dialog.dismiss()
                    }.create().show()
            }

            R.id.y_axis_position -> {
                val arrayAdapter = ArrayAdapter<String>(this, android.R.layout.simple_list_item_1, resources.getStringArray(R.array.y_axis_postion))
                AlertDialog.Builder(this)
                    .setTitle(R.string.y_axis_position)
                    .setAdapter(arrayAdapter) {
                            dialog, which ->
                        binding.klineLayout.kLineChart.yAxis.yAxisPosition = which
                        binding.klineLayout.kLineChart.invalidate()
                        dialog.dismiss()
                    }.create().show()
            }

            R.id.show_hide_y_axis_line -> {
                binding.klineLayout.kLineChart.yAxis.displayAxisLine = !binding.klineLayout.kLineChart.yAxis.displayAxisLine
                binding.klineLayout.kLineChart.invalidate()
            }

            R.id.show_hide_y_axis_text -> {
                binding.klineLayout.kLineChart.yAxis.displayTickText = !binding.klineLayout.kLineChart.yAxis.displayTickText
                binding.klineLayout.kLineChart.invalidate()
            }

            R.id.y_axis_text_position -> {
                val arrayAdapter = ArrayAdapter<String>(this, android.R.layout.simple_list_item_1, resources.getStringArray(R.array.y_axis_text_position))
                AlertDialog.Builder(this)
                    .setTitle(R.string.y_axis_text_position)
                    .setAdapter(arrayAdapter) {
                            dialog, which ->
                        binding.klineLayout.kLineChart.yAxis.yAxisTextPosition = which
                        binding.klineLayout.kLineChart.calcOffsets()
                        binding.klineLayout.kLineChart.invalidate()
                        dialog.dismiss()
                    }.create().show()
            }

            R.id.show_hide_y_axis_tick_line -> {
                binding.klineLayout.kLineChart.yAxis.displayTickLine = !binding.klineLayout.kLineChart.yAxis.displayTickLine
                binding.klineLayout.kLineChart.invalidate()
            }

            R.id.show_hide_y_axis_separator_line -> {
                binding.klineLayout.kLineChart.yAxis.displaySeparatorLine = !binding.klineLayout.kLineChart.yAxis.displaySeparatorLine
                binding.klineLayout.kLineChart.invalidate()
            }

            R.id.y_axis_separator_line_style -> {
                val arrayAdapter = ArrayAdapter<String>(this, android.R.layout.simple_list_item_1, resources.getStringArray(R.array.line_style))
                AlertDialog.Builder(this)
                    .setTitle(R.string.y_axis_separator_line_style)
                    .setAdapter(arrayAdapter) {
                            dialog, which ->
                        binding.klineLayout.kLineChart.yAxis.separatorLineStyle = which
                        binding.klineLayout.kLineChart.invalidate()
                        dialog.dismiss()
                    }.create().show()
            }
        }
        return true
    }
}
