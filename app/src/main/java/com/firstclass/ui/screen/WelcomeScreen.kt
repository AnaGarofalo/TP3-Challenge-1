package com.firstclass.ui.screen

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.firstclass.R
import com.firstclass.types.ButtonType
import com.firstclass.ui.components.MyButton
import com.firstclass.ui.components.MyText
import com.firstclass.ui.theme.BluePrimary

@Composable
fun WelcomeScreen(modifier: Modifier = Modifier) {
    Column (modifier = modifier.fillMaxSize(), verticalArrangement = Arrangement.SpaceBetween) {
        Image(
            modifier = Modifier.padding(horizontal = 22.dp, vertical = 16.dp ),
            painter = painterResource(id = R.drawable.welcome_image),
            contentDescription = "Welcome image"
        )

        Column (
            modifier = Modifier.padding(start = 41.dp, end = 41.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            MyText(
                text = "Discover Your Dream Job here",
                fontSize = 35.sp,
                fontWeight = FontWeight.SemiBold,
                color = BluePrimary
            )
            MyText(
                text ="Explore all the existing job roles based on your interest and study major",
                modifier = Modifier.fillMaxWidth(),
            )
        }

        Row (
            modifier = Modifier.fillMaxWidth().padding(horizontal = 20.dp, vertical = 60.dp),
            horizontalArrangement = Arrangement.spacedBy(30.dp, alignment = Alignment.CenterHorizontally)
        ) {
            MyButton(
                text = "Login",
                onClick = {},
            )
            MyButton(
                text = "Register",
                type = ButtonType.TEXT,
                onClick = {},
            )
        }
    }
}