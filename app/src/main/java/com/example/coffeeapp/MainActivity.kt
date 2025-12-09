package com.example.coffeeapp

import android.os.Bundle
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.navigation.NavType
import androidx.navigation.compose.*
import com.example.coffeeapp.data.CartManager
import com.example.coffeeapp.ui.screens.CartScreen
import com.example.coffeeapp.ui.screens.CheckoutScreen
import com.example.coffeeapp.ui.screens.DrinkDetailScreen
import com.example.coffeeapp.ui.screens.HomeScreen
import com.example.coffeeapp.ui.screens.MenuScreen
import com.example.coffeeapp.ui.theme.CoffeeAppTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            CoffeeAppTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    CoffeeNavHost(
                        onShowToast = { msg ->
                            Toast.makeText(this, msg, Toast.LENGTH_SHORT).show()
                        }
                    )
                }
            }
        }
    }
}

// we use this composable as the main NavHost where I define the navigation graph for my Home, Menu, Detail, Cart and Checkout screens.
@Composable
fun CoffeeNavHost(
    onShowToast: (String) -> Unit
) {
    val navController = rememberNavController()

    //  create a NavHost with "home" as the start destination and reuse the same navController for all my screens.
    NavHost(
        navController = navController,
        startDestination = "home"
    ) {
        composable("home") {
            HomeScreen(
                onStartOrder = { navController.navigate("menu") }
            )
        }

        composable("menu") {
            MenuScreen(
                onDrinkSelected = { drinkId ->
                    // When a drink is tapped I navigate to the detail screen and pass its id in the route as detail/{drinkId}.
                    navController.navigate("detail/$drinkId")
                },
                onBack = { navController.popBackStack() }
            )
        }

        // we declare a detail route with a drinkId argument so the screen can read which drink was selected from the menu.
        composable(
            route = "detail/{drinkId}",
            arguments = listOf(
                navArgument("drinkId") { type = NavType.IntType }
            )
        ) { backStackEntry ->
            val drinkId = backStackEntry.arguments?.getInt("drinkId") ?: 0
            DrinkDetailScreen(
                drinkId = drinkId,
                onAddToCartDone = {
                    onShowToast("Added to cart")
                    navController.navigate("cart")
                },
                onBack = { navController.popBackStack() }
            )
        }

        composable("cart") {
            CartScreen(
                onCheckout = {
                    // we only navigate to checkout when the cart has items; otherwise we show a toast saying the cart is empty.
                    if (CartManager.cartItems.isEmpty()) {
                        onShowToast("Cart is empty")
                    } else {
                        navController.navigate("checkout")
                    }
                },
                onContinueShopping = {
                    navController.navigate("menu")
                },
                onBack = { navController.popBackStack() }
            )
        }

        composable("checkout") {
            CheckoutScreen(
                onStartNewOrder = {
                    // At checkout we clear the cart and pop back to home so the user starts from a clean state.
                    CartManager.clearCart()
                    navController.navigate("home") {
                        popUpTo("home") { inclusive = true }
                    }
                }
            )
        }
    }
}