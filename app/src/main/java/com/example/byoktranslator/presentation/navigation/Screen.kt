package com.example.byoktranslator.presentation.navigation

sealed class Screen(val route: String) {
    object HomeScreen : Screen("translate")
    object SettingScreen : Screen("settings")

    object TemplateScreen : Screen("template")
}