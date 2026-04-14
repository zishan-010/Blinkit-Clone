package com.example.blinkitclone.navigation

import androidx.compose.runtime.Composable
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.*
import com.example.blinkitclone.ui.screens.*
import com.example.blinkitclone.viewmodel.CartViewModel
import com.example.blinkitclone.viewmodel.ProductViewModel

@Composable
fun NavGraph(navController: NavHostController) {
    // Initialize ViewModels here to share them across all screens
    val productViewModel: ProductViewModel = hiltViewModel()
    val cartViewModel: CartViewModel = hiltViewModel()

    NavHost(
        navController = navController,
        startDestination = "login"
    ) {
        composable("login") {
            LoginScreen(navController = navController)
        }

        composable("otp/{phoneNumber}") { backStackEntry ->
            val phoneNumber = backStackEntry.arguments?.getString("phoneNumber") ?: ""
            OtpScreen(navController = navController, phoneNumber = phoneNumber)
        }

        composable("home") {
            HomeScreen(
                navController = navController,
                productViewModel = productViewModel,
                cartViewModel = cartViewModel
            )
        }

        composable("cart") {
            CartScreen(
                navController = navController,
                cartViewModel = cartViewModel
            )
        }

        composable("checkout") {
            CheckoutScreen(
                navController = navController,
                cartViewModel = cartViewModel
            )
        }

        composable("order_success") {
            OrderSuccessScreen(navController = navController)
        }
    }
}
