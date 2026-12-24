package com.luncher.launcher.settings

import android.app.Activity
import android.os.Bundle
import android.widget.LinearLayout
import android.widget.TextView
import com.luncher.domain.settings.BackSettings
import com.luncher.launcher.ui.styleAll
import com.luncher.launcher.ui.stylePanel

/**
 * The settings panel's Behavior list: a side sheet in the panel's place, one row per choice of
 * how Back behaves on the home screen. OK on a row turns it on or off at once, and the row shows
 * its state; the home screen reads the choice through [BackSettings] when it comes back.
 */
class BehaviorActivity : Activity() {

    private val backSettings: BackSettings by lazy { graph.backSettings }
    private lateinit var rows: LinearLayout
    private lateinit var state: TextView
    private val theme by lazy {
        ScreenTheme(graph.appearanceSettings) {
            checkNotNull(window).stylePanel(it)
            show()
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.settings_behavior_activity)
        placeAsSheet(checkNotNull(window), graph.appearanceSettings.read().topBar)
        rows = findViewById(R.id.settings_behavior_rows)
        val entry = layoutInflater.inflate(R.layout.settings_behavior_row, rows, false)
        entry.findViewById<TextView>(R.id.settings_behavior_title).setText(R.string.settings_minimize_on_back)
        state = entry.findViewById(R.id.settings_behavior_state)
        entry.setOnClickListener {
            backSettings.setMinimizeOnBack(!backSettings.minimizeOnBack())
            show()
        }
        rows.addView(entry)
        window.stylePanel(theme.roles)
        show()
        entry.requestFocus()
    }

    override fun onStart() {
        super.onStart()
        theme.start()
        show()
    }

    override fun onStop() {
        super.onStop()
        theme.stop()
    }

    /** The row's state. */
    private fun show() {
        if (!::state.isInitialized) return
        state.text = getString(if (backSettings.minimizeOnBack()) R.string.settings_appearance_on else R.string.settings_appearance_off)
        rows.styleAll(theme.roles)
    }
}
