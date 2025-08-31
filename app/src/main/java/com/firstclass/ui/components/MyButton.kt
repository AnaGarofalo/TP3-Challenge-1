package com.firstclass.ui.components

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.firstclass.types.ButtonType
import com.firstclass.ui.theme.Poppins

@Composable
fun MyButton (
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    fullWidth: Boolean = false,
    type: ButtonType = ButtonType.PRIMARY,
    text: String
) {
    val finalModifier = modifier
        .height(60.dp)
        .then(if (fullWidth) modifier.fillMaxWidth() else modifier.width(160.dp))
        .then(if (type == ButtonType.PRIMARY) {
            modifier.shadow(
                elevation = 20.dp,
                shape = RoundedCornerShape(10.dp),
                ambientColor = Color(0xFFCBD6FF),
                spotColor = Color(0xFFCBD6FF)
            )
        } else modifier)

    Button(
        onClick = onClick,
        modifier = finalModifier,
        enabled = enabled,
        shape = RoundedCornerShape(10.dp),
        colors = ButtonDefaults.buttonColors(
          containerColor = type.backgroundColor
        ),
        content = { Text(
            text = text,
            modifier = Modifier,
            fontFamily = Poppins,
            fontWeight = FontWeight.SemiBold,
            fontSize = 20.sp,
            color = type.contentColor
        ) }
    )
}