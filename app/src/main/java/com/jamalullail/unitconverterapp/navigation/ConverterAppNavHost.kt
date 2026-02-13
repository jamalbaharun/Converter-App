package com.jamalullail.unitconverterapp.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.jamalullail.unitconverterapp.screen.calculate.MainScreen
import com.jamalullail.unitconverterapp.screen.calculate.SecondScreen

@Composable
fun ConverterAppNavHost(
    navController: NavHostController = rememberNavController(),
) {

    NavHost(navController = navController, startDestination = "main_screen") {

        composable(route = "main_screen") {
            MainScreen(onNavigateToSecondScreen = {
                navController.navigate("second_screen/$it")
            })
        }

        composable(
            route = "second_screen/{inputMessage}",
            arguments = listOf(
                navArgument("inputMessage") {
                    type = NavType.StringType
                }
            )) {
            SecondScreen(
                textToDisplay = it.arguments?.getString("inputMessage").toString()
            )
        }


    }
}