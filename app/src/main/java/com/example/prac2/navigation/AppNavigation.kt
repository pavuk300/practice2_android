package com.example.prac2.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.prac2.LazyList
import com.example.prac2.SimpleCounter
import com.example.prac2.ui.theme.AppTheme

@Composable
fun AppNavigation(navController: NavHostController = rememberNavController()) {
    NavHost(navController, startDestination = NavData.LazyListPage.name) {
        composable(NavData.LazyListPage.name) { LazyList(onNavigate = {
            navController.navigate(NavData.SimpleCounterPage.name)
        }) }
        composable(NavData.SimpleCounterPage.name) { SimpleCounter(onNavigate = {
            navController.navigate(NavData.LazyListPage.name)
        }) }
    }
}


@Preview (showBackground = true)
@Composable
fun PagesPreview () {
    AppTheme(dynamicColor = false) {
        AppNavigation()
    }
}

