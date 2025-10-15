package com.example.bigitalianfont1

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.example.bigitalianfont1.ui.BilingualScreen
import com.example.bigitalianfont1.ui.theme.BigItalianFont1Theme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            BigItalianFont1Theme {
                BilingualScreen()
            }
        }
    }
}
