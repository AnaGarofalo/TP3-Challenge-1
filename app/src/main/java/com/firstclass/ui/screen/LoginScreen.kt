package com.firstclass.ui.screen

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.firstclass.ui.components.IconButton
import com.firstclass.ui.components.MyButton
import com.firstclass.ui.components.MyInput
import com.firstclass.ui.components.MyText
import com.firstclass.ui.theme.BluePrimary
import com.firstclass.R
@Composable
fun LoginScreen(modifier: Modifier = Modifier) {
    Column(modifier = modifier.fillMaxSize(), verticalArrangement = Arrangement.SpaceAround) {
         Column (
             modifier = Modifier.padding(start = 41.dp, end = 41.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
         ) {
            MyText(
                text = "Login here",
                fontSize = 30.sp,
                fontWeight = FontWeight.Bold,
                color = BluePrimary
            )
            MyText(
                text ="Welcome back you’ve\n" +
                        "been missed!",
                fontSize = 20.sp,
                fontWeight = FontWeight.SemiBold,
            )
        }

        Column (
            modifier = Modifier.padding(horizontal = 30.dp),
            verticalArrangement = Arrangement.spacedBy(30.dp)
        ) {
            MyInput(placeholder = "Email", isFocused = true)
            MyInput(placeholder = "Password")
            MyText(text = "Forgot your password?", color = BluePrimary, textAlign = TextAlign.Right, fontWeight = FontWeight.SemiBold)
            MyButton(text = "Sign in", onClick = {}, fullWidth = true)
            MyText(text = "Create new account", color = Color(0xFF494949), fontWeight = FontWeight.SemiBold, modifier = Modifier.padding(vertical = 10.dp))
        }

        Column(
            verticalArrangement = Arrangement.spacedBy(30.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            MyText(text = "Or continue with", color = BluePrimary, fontWeight = FontWeight.SemiBold)

            Row (
                horizontalArrangement = Arrangement.spacedBy(10.dp),
            ) {
                IconButton(contentDescription = "Google", painter = painterResource(id = R.drawable.ic_google), onClick = {})
                IconButton(contentDescription = "Facebook", painter = painterResource(id = R.drawable.ic_facebook), onClick = {})
                IconButton(contentDescription = "Apple", painter = painterResource(id = R.drawable.ic_apple), onClick = {})
            }
        }
    }
}