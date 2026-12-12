package de.visualdigits.common.presentation.components.util

import androidx.compose.ui.Alignment

fun Alignment.isTop(): Boolean =
    this == Alignment.Top ||
    this == Alignment.TopStart ||
    this == Alignment.TopCenter ||
    this == Alignment.TopEnd

fun Alignment.isBottom(): Boolean =
    this == Alignment.Bottom ||
    this == Alignment.BottomStart ||
    this == Alignment.BottomCenter ||
    this == Alignment.BottomEnd

fun Alignment.isLeft(): Boolean =
    this == Alignment.Start ||
    this == Alignment.TopStart ||
    this == Alignment.CenterStart ||
    this == Alignment.BottomStart

fun Alignment.isRight(): Boolean =
    this == Alignment.End ||
    this == Alignment.TopEnd ||
    this == Alignment.CenterEnd ||
    this == Alignment.BottomEnd
