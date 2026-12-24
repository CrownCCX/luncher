package com.luncher.domain.appearance

/** How much the focused tile grows: [scale] is its scale while focused. */
enum class FocusZoom(val scale: Float) {
    /** Not at all. */
    OFF(1.0f),

    /** A little. */
    SUBTLE(1.08f),

    /** As the home screen zooms it without settings. */
    NORMAL(1.15f),
}
