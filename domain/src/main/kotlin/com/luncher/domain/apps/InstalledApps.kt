package com.luncher.domain.apps

/**
 * Port: the apps installed on the device. Implemented in :platform on top of PackageManager.
 *
 * A screen that shows the apps reads them, then again whenever a listener is called: an app
 * installed, updated or removed while the home screen is shown shows at once
 * (docs/ARCHITECTURE.md#background-work-and-changes-while-shown).
 */
interface InstalledApps {

    /**
     * Apps with a launcher entry, in no particular order: those with a TV launcher entry
     * (`MAIN` + `LEANBACK_LAUNCHER`) first, then apps that only have a phone launcher entry
     * (`MAIN` + `LAUNCHER`), so sideloaded and mobile apps show too. A package with both lists
     * only its TV entry.
     */
    fun tvApps(): List<InstalledApp>

    /**
     * Calls [listener] on the main thread after apps were installed, updated, removed, enabled or
     * disabled, any app, not only TV ones: once for changes that come together, as an app store's
     * updates do.
     */
    fun addListener(listener: () -> Unit)

    fun removeListener(listener: () -> Unit)
}
