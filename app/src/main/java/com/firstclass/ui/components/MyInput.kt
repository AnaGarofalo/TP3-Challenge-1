package com.firstclass.ui.components

import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.*
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp

@Composable
fun MyInput(
    placeholder: String,
    isFocused: Boolean = false,
) {
    var text by remember { mutableStateOf("") }

    TextField(
        value = text,
        onValueChange = { text = it },
        placeholder = {
            Box(
                modifier = Modifier.fillMaxSize(),
                contentAlignment = Alignment.CenterStart
            ) {
                MyText(text = placeholder, textAlign = TextAlign.Left)
            }
        },
        modifier = Modifier
            .then(if (isFocused) {
                Modifier.border(
                    width = 2.dp,
                    color = Color(0xFF1F41BB),
                    shape = RoundedCornerShape(10.dp)
                )
            } else Modifier)
            .height(64.dp)
            .fillMaxWidth(),
        shape = RoundedCornerShape(10.dp),
        textStyle = TextStyle(textAlign = TextAlign.Start),
        colors = TextFieldDefaults.colors(
            focusedContainerColor = Color(0xFFF1F4FF),
            unfocusedContainerColor = Color(0xFFF1F4FF),
            focusedIndicatorColor = Color.Transparent,
            unfocusedIndicatorColor = Color.Transparent,
        ),
    )
}