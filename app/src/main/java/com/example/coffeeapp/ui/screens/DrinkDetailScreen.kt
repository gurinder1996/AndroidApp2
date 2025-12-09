package com.example.coffeeapp.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.coffeeapp.data.CartManager
import com.example.coffeeapp.data.DrinkSize
import com.example.coffeeapp.data.MenuRepository
import com.example.coffeeapp.ui.theme.BrownDark

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DrinkDetailScreen(
    drinkId: Int,
    onAddToCartDone: () -> Unit,
    onBack: () -> Unit
) {
    val drink = remember(drinkId) {
        MenuRepository.getDrinkById(drinkId)
    }

    // I use remember with mutableStateOf to track which drink size is selected before I add it to the cart.
    var selectedSize by remember { mutableStateOf(DrinkSize.MEDIUM) }

    if (drink == null) {
        // I show a simple full-screen message if the drink id is invalid or the drink cannot be found.
        Box(
            modifier = Modifier.fillMaxSize(),
            contentAlignment = Alignment.Center
        ) {
            Text("Drink not found")
        }
        return
    }

    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = { Text(drink.name) },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(
                            painter = painterResource(id = drink.imageRes),
                            contentDescription = "Back"
                        )
                    }
                }
            )
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .padding(paddingValues)
                .padding(16.dp)
        ) {

            // I show a row with the drink icon and a short description at the top of the detail screen.
            Row(
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(
                    painter = painterResource(id = drink.imageRes),
                    contentDescription = drink.name,
                    tint = BrownDark,
                    modifier = Modifier.size(64.dp)
                )
                Spacer(modifier = Modifier.width(16.dp))
                Text(
                    text = drink.shortDesc,
                    style = MaterialTheme.typography.bodyLarge
                )
            }

            Spacer(modifier = Modifier.height(24.dp))

            Text(
                text = "Select size",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold
            )

            Spacer(modifier = Modifier.height(8.dp))

            DrinkSize.values().forEach { size ->
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier.padding(vertical = 4.dp)
                ) {
                    RadioButton(
                        selected = (selectedSize == size),
                        onClick = { selectedSize = size }
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    val sizePrice = drink.basePrice + size.priceAdjustment
                    Text("${size.label} - $${"%.2f".format(sizePrice)}")
                }
            }

            Spacer(modifier = Modifier.weight(1f))

            val currentPrice = drink.basePrice + selectedSize.priceAdjustment

            Text(
                text = "Total: $${"%.2f".format(currentPrice)}",
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.Bold
            )

            Spacer(modifier = Modifier.height(16.dp))

            Button(
                onClick = {
                    CartManager.addToCart(drink, selectedSize)
                    onAddToCartDone()
                },
                modifier = Modifier.fillMaxWidth(),
                colors = ButtonDefaults.buttonColors(
                    containerColor = BrownDark
                )
            ) {
                Text("Add to Cart")
            }
        }
    }
}