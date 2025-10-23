package com.liihuu.kline

import android.view.LayoutInflater
import androidx.appcompat.widget.Toolbar
import com.liihuu.kline.databinding.ActivityScrollingBinding

/**
 * @Author lihu hu_li888@foxmail.com
 * @Date 2019-09-23-20:14
 */
class ScrollingActivity : BasicKLineActivity<ActivityScrollingBinding>() {
    override fun getViewBindingInflater(): (LayoutInflater) -> ActivityScrollingBinding {
        return ActivityScrollingBinding::inflate
    }

    override fun getToolbarFromBinding(binding: ActivityScrollingBinding): Toolbar {
        return binding.appBarLayout.toolbar
    }
}
