package com.luncher.domain.settings

/**
 * Whether Back on the home screen, when nothing else uses it (an app being moved, a menu, a
 * dialog), sends Luncher to the background instead of doing nothing: for using it as an app
 * drawer over another app, rather than as the device's home screen. Off by default, so a home
 * screen stays where Back leaves it.
 */
interface BackSettings {

    /** Whether Back sends the home screen to the background when nothing else uses it. */
    fun minimizeOnBack(): Boolean

    /** Stores [minimize] at once, and tells the listeners. */
    fun setMinimizeOnBack(minimize: Boolean)

    /** Calls [listener] on the main thread after every [setMinimizeOnBack]. */
    fun addListener(listener: () -> Unit)

    fun removeListener(listener: () -> Unit)
}
