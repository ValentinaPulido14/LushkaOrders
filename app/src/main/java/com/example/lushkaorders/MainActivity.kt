package com.example.lushkaorders

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import com.example.lushkaorders.ui.navegacion.NavGraph
import com.example.lushkaorders.ui.theme.LushkaOrdersTheme

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            LushkaOrdersTheme {
                NavGraph()
            }
        }
    }
}