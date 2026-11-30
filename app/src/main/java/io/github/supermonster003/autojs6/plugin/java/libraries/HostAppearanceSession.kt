package io.github.supermonster003.autojs6.plugin.java.libraries

import android.app.Activity
import android.content.ComponentCallbacks
import android.content.Context
import android.content.res.Configuration

/**
 * AutoJs6's appearance ([HostAppearance]) for one activity, whatever its base class: the language and night mode through
 * the base context ([attach]), and a fresh answer on every resume that recreates the activity when it differs and the
 * page was not touched. [HostAppearanceActivity] and the Compose pages (which must extend `ComponentActivity`) share it.
 * zh-CN: 一个 Activity 使用的 AutoJs6 外观 ([HostAppearance]), 与其基类无关: 语言与夜间模式经 base context 生效 ([attach]),
 * 每次恢复时重新询问宿主, 应答不同且页面未被操作时重建. [HostAppearanceActivity] 与 Compose 页面 (必须继承 `ComponentActivity`) 共用.
 */
internal class HostAppearanceSession(private val activity: Activity) {

    lateinit var appearance: HostAppearance
        private set
    private var generation = 0
    private var interacted = false

    private val processConfiguration = object : ComponentCallbacks {
        /**
         * The process can get its new night mode after a page was recreated for it, with no further callback to the page;
         * only a page that shows the system's night mode depends on it.
         * zh-CN: 进程可能在页面为新的夜间模式重建之后才得到它, 且不再回调页面; 只有按系统夜间模式显示的页面受影响.
         */
        override fun onConfigurationChanged(newConfig: Configuration) {
            val drawn = activity.resources.configuration.uiMode and Configuration.UI_MODE_NIGHT_MASK == Configuration.UI_MODE_NIGHT_YES
            if (!interacted && appearance.dark == null && systemDark() != drawn) activity.recreate()
        }

        @Deprecated("Deprecated in Java")
        override fun onLowMemory() = Unit
    }

    /** Call from `attachBaseContext`: the base context in the host's language and night mode. zh-CN: 在 `attachBaseContext` 中调用. */
    fun attach(newBase: Context): Context {
        appearance = HostAppearance.load(newBase)
        ApplicationNightModeSync.sync(newBase, appearance)
        return appearance.wrap(newBase)
    }

    fun onResume() {
        interacted = false
        activity.applicationContext.registerComponentCallbacks(processConfiguration)
        val current = ++generation
        HostAppearance.refresh(activity) { host ->
            activity.runOnUiThread {
                if (current != generation || activity.isFinishing || activity.isDestroyed) return@runOnUiThread
                if (!interacted && host != appearance) {
                    // Both land together: the recorded mode and the page recreated for it. zh-CN: 记录的模式与为它重建的页面同时生效.
                    ApplicationNightModeSync.sync(activity, host)
                    activity.recreate()
                }
            }
        }
    }

    fun onUserInteraction() {
        interacted = true
    }

    fun onPause() {
        activity.applicationContext.unregisterComponentCallbacks(processConfiguration)
        generation++
    }

}

/** A color attribute of this context's theme, [fallback] when the theme has none. zh-CN: 当前主题的颜色属性, 没有时为 [fallback]. */
internal fun Context.themeColor(attribute: Int, fallback: Int): Int {
    val attributes = theme.obtainStyledAttributes(intArrayOf(attribute))
    return try {
        attributes.getColor(0, fallback)
    } finally {
        attributes.recycle()
    }
}
