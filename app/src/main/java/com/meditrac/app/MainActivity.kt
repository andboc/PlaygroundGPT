package com.meditrac.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.material3.Surface
import androidx.navigation.compose.rememberNavController
import com.meditrac.app.navigation.MediTracNavHost
import com.meditrac.core.designsystem.theme.MediTracTheme
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MediTracTheme {
                Surface {
                    MediTracNavHost(navController = rememberNavController())
                }
            }
        }
    }
}
