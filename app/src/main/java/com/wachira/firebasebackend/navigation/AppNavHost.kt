package com.wachira.firebasebackend.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.wachira.firebasebackend.ui.theme.screen.getstarted.GetStartedScreen
import com.wachira.firebasebackend.ui.theme.screen.login.LoginScreen
import com.wachira.firebasebackend.ui.theme.screen.main.MainContainer
import com.wachira.firebasebackend.ui.theme.screen.products.AddProductsScreen
import com.wachira.firebasebackend.ui.theme.screen.products.UpdateProductsScreen
import com.wachira.firebasebackend.ui.theme.screen.products.ViewProductsScreen
import com.wachira.firebasebackend.ui.theme.screen.registration.RegistrationScreen
import com.wachira.firebasebackend.ui.theme.screen.splash.SplashScreen


@Composable
fun AppNavHost(
    modifier: Modifier = Modifier,
    navController: NavHostController = rememberNavController(),
    startDestination: String = ROUTE_SPLASH
) {
    NavHost(
        navController = navController,
        modifier = modifier,
        startDestination = startDestination
    ) {
        composable(ROUTE_SPLASH) {
            SplashScreen(onNavigateToLogin = {
                navController.navigate(ROUTE_GET_STARTED) {
                    popUpTo(ROUTE_SPLASH) { inclusive = true }
                }
            })
        }
        composable(ROUTE_GET_STARTED) {
            GetStartedScreen(
                onNavigateToLogin = {
                    navController.navigate(ROUTE_LOGIN)
                },
                onNavigateToRegistration = {
                    navController.navigate(ROUTE_REGISTRATION)
                },
                onNavigateToMain = {
                    navController.navigate(ROUTE_MAIN_CONTAINER) {
                        popUpTo(ROUTE_GET_STARTED) { inclusive = true }
                    }
                }
            )
        }
        composable(ROUTE_LOGIN) {
            LoginScreen(
                onNavigateToRegistration = {
                    navController.navigate(ROUTE_REGISTRATION)
                },
                onLoginSuccess = {
                    navController.navigate(ROUTE_MAIN_CONTAINER) {
                        popUpTo(ROUTE_LOGIN) { inclusive = true }
                    }
                }
            )
        }
        composable(ROUTE_REGISTRATION) {
            RegistrationScreen(
                navController = navController,
                onNavigateToLogin = {
                    navController.navigate(ROUTE_LOGIN)
                }
            )
        }
        composable(ROUTE_MAIN_CONTAINER) {
            MainContainer(navController)
        }
        composable(ROUTE_ADD_PRODUCT) {
            AddProductsScreen(navController)
        }
        composable(ROUTE_VIEW_PRODUCTS) {
            ViewProductsScreen(navController)
        }
        composable(
            route = "$ROUTE_UPDATE_PRODUCT/{id}",
            arguments = listOf(navArgument("id") { type = NavType.StringType })
        ) { backStackEntry ->
            val id = backStackEntry.arguments?.getString("id")
            UpdateProductsScreen(navController, id ?: "")
        }
    }
}
