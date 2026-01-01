package com.example.byoktranslator.presentation.navigation

sealed class Screen(val route: String) {
    object HomeScreen : Screen("home")
    object SettingScreen : Screen("settings")

    object TemplateScreen : Screen("template")
}