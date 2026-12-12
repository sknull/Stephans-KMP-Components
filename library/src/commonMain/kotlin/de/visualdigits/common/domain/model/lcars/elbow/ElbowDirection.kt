package de.visualdigits.common.domain.model.lcars.elbow

enum class ElbowDirection {

    TOP_LEFT,
    TOP_RIGHT,
    BOTTOM_LEFT,
    BOTTOM_RIGHT
    ;

    val isTop: Boolean
        get() = this == TOP_LEFT || this == TOP_RIGHT

    val isBottom: Boolean
        get() = this == BOTTOM_LEFT || this == BOTTOM_RIGHT

    val isLeft: Boolean
        get() = this == TOP_LEFT || this == BOTTOM_LEFT

    val isRight: Boolean
        get() = this == TOP_RIGHT || this == BOTTOM_RIGHT
}
