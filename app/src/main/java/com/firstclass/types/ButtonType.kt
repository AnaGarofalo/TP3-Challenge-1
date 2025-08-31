package com.firstclass.types

import androidx.compose.ui.graphics.Color
import com.firstclass.ui.theme.Black
import com.firstclass.ui.theme.BluePrimary

enum class ButtonType(val backgroundColor: Color, val contentColor: Color) {
    PRIMARY(backgroundColor = BluePrimary, contentColor = Color.White),
    TEXT(backgroundColor = Color.Transparent, contentColor = Black)
}