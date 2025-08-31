package com.firstclass

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.ui.Modifier
import com.firstclass.ui.screen.LoginScreen
import com.firstclass.ui.screen.RegisterScreen
import com.firstclass.ui.screen.WelcomeScreen
import com.firstclass.ui.theme.FirstclassTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            // tema
            FirstclassTheme {

                // estructura de la pantalla
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
//                    WelcomeScreen(
//                        modifier = Modifier.padding(innerPadding)
//                    )
//                    LoginScreen(
//                        modifier = Modifier.padding(innerPadding)
//                    )
                    RegisterScreen(
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }

    override fun onPause() {
        super.onPause()
    }
}


