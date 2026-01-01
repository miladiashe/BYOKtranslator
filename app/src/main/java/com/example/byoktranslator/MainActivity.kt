package com.example.byoktranslator

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.BottomAppBar
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.byoktranslator.presentation.navigation.Screen
import com.example.byoktranslator.presentation.screen.home.HomeScreen
import com.example.byoktranslator.presentation.screen.settings.SettingsScreen
import com.example.byoktranslator.presentation.screen.template.TemplateScreen
import com.example.byoktranslator.ui.theme.BYOKTranslatorTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            BYOKTranslatorTheme {

                val navController = rememberNavController()

                Scaffold(
                    modifier = Modifier.fillMaxSize(),
                    bottomBar = {
                        BottomAppBar() {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.Absolute.SpaceAround
                            ) {
                                IconButton(onClick = {
                                    navController.navigate(Screen.HomeScreen.route) {
                                        launchSingleTop = true
                                    }
                                }, modifier = Modifier
                                    .clip(RectangleShape)
                                    .size(48.dp)) {
                                    Icon(Icons.Default.Edit, "번역")
                                }
                                IconButton(onClick = {
                                    navController.navigate(Screen.TemplateScreen.route) {
                                        launchSingleTop = true
                                    }
                                }, modifier = Modifier
                                    .clip(RectangleShape)
                                    .size(48.dp)) {
                                    Icon(
                                        painterResource(id = R.drawable.outline_edit_note_24),
                                        modifier = Modifier.padding(12.dp),
                                        contentDescription = "프롬프트 설정"
                                    )
                                }
                                IconButton(onClick = {
                                    navController.navigate(Screen.SettingScreen.route) {
                                        launchSingleTop = true
                                    }
                                }, modifier = Modifier
                                    .clip(RectangleShape)
                                    .size(48.dp)) {
                                    Icon(Icons.Default.Settings, "앱 설정")
                                }
                            }
                        }
                    }
                ) { innerPadding ->
                    NavHost(
                        navController = navController,
                        startDestination = Screen.HomeScreen.route,
                        modifier = Modifier.padding(innerPadding)
                    ) {
                        composable(Screen.HomeScreen.route) {
                            HomeScreen()
                        }
                        composable(Screen.SettingScreen.route) {
                            SettingsScreen()
                        }
                        composable(Screen.TemplateScreen.route) {
                            TemplateScreen()
                        }
                    }
                }
            }
        }
    }
}
