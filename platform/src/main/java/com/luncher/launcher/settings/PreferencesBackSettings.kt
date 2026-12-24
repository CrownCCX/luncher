package com.luncher.launcher.settings

import android.content.Context
import com.luncher.domain.settings.BackSettings

/**
 * [BackSettings] in SharedPreferences: one boolean under [KEY], absent while it's false, as
 * [com.luncher.launcher.appearance.PreferencesAppearanceSettings] keeps its options. Read from
 * storage once per process, then kept; a write stores in the background (`apply`) and tells the
 * listeners at once. Every screen gets this one instance from AppGraph, so a write made by one
 * reaches the listeners of another.
 */
class PreferencesBackSettings(context: Context) : BackSettings {

    private val preferences = context.getSharedPreferences(FILE, Context.MODE_PRIVATE)

    private val listeners = mutableListOf<() -> Unit>()

    private var current: Boolean? = null

    override fun minimizeOnBack(): Boolean {
        current?.let { return it }
        return preferences.getBoolean(KEY, false).also { current = it }
    }

    override fun setMinimizeOnBack(minimize: Boolean) {
        current = minimize
        preferences.edit().putBoolean(KEY, minimize).apply()
        listeners.toList().forEach { it() }
    }

    override fun addListener(listener: () -> Unit) {
        listeners += listener
    }

    override fun removeListener(listener: () -> Unit) {
        listeners -= listener
    }

    private companion object {
        const val FILE = "back"
        const val KEY = "minimize_on_back"
    }
}
