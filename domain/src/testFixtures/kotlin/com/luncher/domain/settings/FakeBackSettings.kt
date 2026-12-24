package com.luncher.domain.settings

/** [BackSettings] that keeps its value in memory, for tests. */
class FakeBackSettings(initialMinimize: Boolean = false) : BackSettings {

    private var minimize = initialMinimize

    private val listeners = mutableListOf<() -> Unit>()

    override fun minimizeOnBack(): Boolean = minimize

    override fun setMinimizeOnBack(minimize: Boolean) {
        this.minimize = minimize
        listeners.toList().forEach { it() }
    }

    override fun addListener(listener: () -> Unit) {
        listeners += listener
    }

    override fun removeListener(listener: () -> Unit) {
        listeners -= listener
    }
}
