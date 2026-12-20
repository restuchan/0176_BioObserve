package com.chan.bioobserve.view.controlNavigasi

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.chan.bioobserve.view.HomeScreen
import com.chan.bioobserve.view.LoginScreen
import com.chan.bioobserve.view.RegisterScreen
import com.chan.bioobserve.view.SplashScreen
import com.chan.bioobserve.view.route.Destinasi

@Composable
fun AppNavHost(navController: NavHostController = rememberNavController()) {
    NavHost(navController = navController, startDestination = Destinasi.SPLASH) {
        composable(Destinasi.SPLASH) {
            SplashScreen(
                onFinished = {
                    navController.navigate(Destinasi.LOGIN) {
                        popUpTo(Destinasi.SPLASH) { inclusive = true }
                    }
                }
            )
        }
        composable(Destinasi.LOGIN) {
            LoginScreen(
                onLoginSuccess = {
                    navController.navigate(Destinasi.HOME) {
                        popUpTo(Destinasi.LOGIN) { inclusive = true }
                    }
                },
                onGoToRegister = { navController.navigate(Destinasi.REGISTER) }
            )
        }
        composable(Destinasi.REGISTER) {
            RegisterScreen(
                onRegistered = { navController.popBackStack() },
                onBack = { navController.popBackStack() }
            )
        }
        composable(Destinasi.HOME) {
            HomeScreen(
                onLogout = {
                    navController.navigate(Destinasi.LOGIN) {
                        popUpTo(Destinasi.HOME) { inclusive = true }
                    }
                }
            )
        }
    }
}
