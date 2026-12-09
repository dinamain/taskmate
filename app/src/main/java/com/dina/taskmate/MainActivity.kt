package com.dina.taskmate

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.material3.Text
import androidx.compose.ui.Modifier
import com.dina.taskmate.ui.theme.TaskMateTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            TaskMateTheme {
                Column(Modifier.safeDrawingPadding()) {
                    Text("Flavor: ${BuildConfig.FLAVOR}")
                    Text("Base URL: ${BuildConfig.BASE_URL}")
                }
            }
        }
    }
}