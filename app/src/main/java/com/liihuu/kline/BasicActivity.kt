package com.liihuu.kline

import android.os.Build
import android.os.Bundle
import android.view.LayoutInflater
import androidx.annotation.RequiresApi
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.Toolbar
import androidx.viewbinding.ViewBinding
// import java.lang.reflect.ParameterizedType

/**
 * @Author lihu hu_li888@foxmail.com
 * @Date 2019-09-23-20:36
 */
abstract class BasicActivity<VB : ViewBinding> : AppCompatActivity() {

    protected lateinit var binding: VB
        private set

    @RequiresApi(Build.VERSION_CODES.LOLLIPOP)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
//        binding = inflateBinding()
        // 自动初始化 binding 并设置 contentView
        binding = getViewBindingInflater().invoke(layoutInflater)
        setContentView(binding.root)
//        val root = binding.root as ViewGroup
//        root.addView(appBarLayoutBinding.root)
//        val toolbar = getToolbarFromBinding(binding)
        val toolbar = binding.getToolbar()
        setSupportActionBar(toolbar)
        setToolbarHomeAsUpEnabled(true)
//        自定义返回按钮图标
//        appBarLayoutBinding.toolbar.setNavigationIcon(R.drawable.arrow_left)
        // 可选：设置颜色，确保和背景对比明显
//        appBarLayoutBinding.toolbar.navigationIcon?.setTint(Color.WHITE)
        toolbar?.setNavigationOnClickListener {
            onBackPressed()
        }
    }

    /**
     * 子类必须实现，提供 inflate 方法引用
     */
    protected abstract fun getViewBindingInflater(): (LayoutInflater) -> VB

    /**
     * 根据具体 ActivityBinding 提取 Toolbar
     */
    protected abstract fun getToolbarFromBinding(binding: VB): Toolbar

    /**
     * 设置返回按钮是否可用
     * @param enabled Boolean
     */
    fun setToolbarHomeAsUpEnabled(enabled: Boolean) {
        supportActionBar?.setDisplayHomeAsUpEnabled(enabled)
//        supportActionBar?.setDisplayShowHomeEnabled(enabled)
    }

    private fun <B : ViewBinding> B.getToolbar(): Toolbar? {
        return try {
            val field = this::class.java.getDeclaredField("appBarLayout")
            val appbar = field.get(this)
            val toolbarField = appbar::class.java.getDeclaredField("toolbar")
            toolbarField.get(appbar) as? Toolbar
        } catch (e: Exception) {
            null
        }
    }

    /**
     * 通过反射获取 VB 的 inflate 方法并返回实例
     */
//    @Suppress("UNCHECKED_CAST")
//    private fun inflateBinding(): VB {
//        // 获取泛型 VB 的 class
//        val superclass = javaClass.genericSuperclass
//        if (superclass is ParameterizedType) {
//            val vbClass = superclass.actualTypeArguments[0] as Class<VB>
//            val method = vbClass.getMethod("inflate", android.view.LayoutInflater::class.java)
//            return method.invoke(null, layoutInflater) as VB
//        } else {
//            throw IllegalArgumentException("Unable to get ViewBinding class")
//        }
//    }
}