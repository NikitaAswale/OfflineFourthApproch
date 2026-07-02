package com.example.offlinrfourthapproch

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.offlinrfourthapproch.ui.theme.OfflinrFourthApprochTheme
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            OfflinrFourthApprochTheme {
                NavComponent()
            }
        }
    }
}

@Composable
fun NavComponent() {

    val navController = rememberNavController() // to define the state of the navigation

    NavHost(navController = navController, startDestination = "CreateProfile"){
        composable("CreateProfile"){
            CreateProfile_UI(navController = navController)
        }

        composable("ProfileUI"){
            ProfileUI(navController = navController)
        }
    }
}