package com.example.typesafenavigation

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute
import com.example.typesafenavigation.navigation.NavDestinations
import com.example.typesafenavigation.ui.theme.TypeSafeNavigationTheme
import kotlinx.serialization.Serializable

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            TypeSafeNavigationTheme {
                val navController = rememberNavController()
                NavHost(
                    navController = navController,
                    startDestination = NavDestinations.ScreenA
                ) {
                    composable<NavDestinations.ScreenA> {
                        Column(
                            modifier = Modifier.fillMaxSize(),
                            verticalArrangement = Arrangement.Center,
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            Text("Screen A")
                            Button({
                                navController.navigate(
                                    NavDestinations.ScreenB(
                                        name = "Morpheus",
                                        age = 67
                                    )
                                )
                            }) {
                                Text("Go to Screen B")
                            }
                        }
                    }

                    composable<NavDestinations.ScreenB> {
                        // Retrieve arguments passed to this screen
                        val args = it.toRoute<NavDestinations.ScreenB>()
                        Column(
                            modifier = Modifier.fillMaxSize(),
                            verticalArrangement = Arrangement.Center,
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            Text("Screen B")
                            Text("Name: ${args.name}")
                            if(args.age!=null) {
                                Text("Age: ${args.age}")
                            } else {
                                Text("Age not specified")
                            }
                            Button({ navController.popBackStack() }) {
                                Text("Go back")
                            }
                        }
                    }
                }
            }
        }
    }
}