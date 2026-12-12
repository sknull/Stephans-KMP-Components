package de.visualdigits.common.domain.model.lcars.elbow

enum class ElbowLabelPosition {

    HORIZONTAL_TOP,
    HORIZONTAL_BOTTOM,
    VERTICAL_OUTER,
    VERTICAL_INNER
    ;

    val isVertical: Boolean
        get() = this == VERTICAL_INNER || this == VERTICAL_OUTER

    val isHorizontal: Boolean
        get() = this == HORIZONTAL_TOP || this == HORIZONTAL_BOTTOM
}
