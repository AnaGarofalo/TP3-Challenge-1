package com.firstclass.ui.components

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.TextUnit
import com.firstclass.ui.theme.Black
import com.firstclass.ui.theme.Poppins

@Composable
fun MyText(
    text: String,
    modifier: Modifier = Modifier,
    fontWeight: FontWeight = FontWeight.Normal,
    textAlign: TextAlign = TextAlign.Center,
    color: Color = Black,
    fontSize: TextUnit = TextUnit.Unspecified,
) {
    Text(
        text = text,
        modifier = modifier.fillMaxWidth(),
        fontFamily = Poppins,
        fontWeight = fontWeight,
        fontSize = fontSize,
        lineHeight = fontSize,
        color = color,
        textAlign = textAlign
    )
}