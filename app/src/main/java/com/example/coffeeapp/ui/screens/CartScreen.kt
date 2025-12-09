package com.example.coffeeapp.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.coffeeapp.data.CartItem
import com.example.coffeeapp.data.CartManager
import com.example.coffeeapp.ui.theme.BrownDark

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CartScreen(
    onCheckout: () -> Unit,
    onContinueShopping: () -> Unit,
    onBack: () -> Unit
) {
    val cartItems = CartManager.cartItems

    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = { Text("Your Order") },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(
                            imageVector = Icons.Default.Delete,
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
            // I check if the cart is empty and show a centered message instead of the list and totals when there are no items.
            if (cartItems.isEmpty()) {
                Box(
                    modifier = Modifier
                        .fillMaxSize(),
                    contentAlignment = Alignment.Center
                ) {
                    Text("Your cart is empty.")
                }
                return@Column
            }

            // When the cart has items I use a LazyColumn so each cart row is shown in a scrollable list.
            LazyColumn(
                modifier = Modifier.weight(1f)
            ) {
                items(cartItems) { item ->
                    CartItemRow(item = item)
                    Divider()
                }
            }

            Spacer(modifier = Modifier.height(8.dp))

            // I show a summary card with subtotal, 14% tax and final total calculated from CartManager.
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.surface
                )
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Row(
                        Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text("Subtotal:")
                        Text("$${"%.2f".format(CartManager.getSubtotal())}")
                    }
                    Row(
                        Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text("Tax (14%):")
                        Text("$${"%.2f".format(CartManager.getTax())}")
                    }
                    Divider(modifier = Modifier.padding(vertical = 8.dp))
                    Row(
                        Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text(
                            "Total:",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = androidx.compose.ui.text.font.FontWeight.Bold
                        )
                        Text(
                            "$${"%.2f".format(CartManager.getTotal())}",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = androidx.compose.ui.text.font.FontWeight.Bold
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                OutlinedButton(
                    onClick = onContinueShopping,
                    modifier = Modifier.weight(1f)
                ) {
                    Text("Add More")
                }
                // This Checkout button calls onCheckout from the NavHost so the app can either go to checkout or show a toast.
                Button(
                    onClick = onCheckout,
                    modifier = Modifier.weight(1f),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = BrownDark
                    )
                ) {
                    Text("Checkout")
                }
            }
        }
    }
}

@Composable
private fun CartItemRow(item: CartItem) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Column(
            modifier = Modifier.weight(1f)
        ) {
            Text(
                text = item.drink.name,
                style = MaterialTheme.typography.bodyLarge,
                fontWeight = androidx.compose.ui.text.font.FontWeight.Bold
            )
            Text(
                text = "Size: ${item.size.label}",
                style = MaterialTheme.typography.bodySmall
            )
            Text(
                text = "Each: $${"%.2f".format(item.drink.basePrice + item.size.priceAdjustment)}",
                style = MaterialTheme.typography.bodySmall
            )
        }

        // I use simple plus and minus buttons as quantity controls so I can change how many of this item are in the cart.
        Row(
            verticalAlignment = Alignment.CenterVertically
        ) {
            TextButton(
                onClick = {
                    CartManager.updateQuantity(item, item.quantity - 1)
                }
            ) {
                Text("-")
            }
            Text("${item.quantity}")
            TextButton(
                onClick = {
                    CartManager.updateQuantity(item, item.quantity + 1)
                }
            ) {
                Text("+")
            }
        }

        Spacer(modifier = Modifier.width(8.dp))

        Column(
            horizontalAlignment = Alignment.End
        ) {
            Text(
                text = "$${"%.2f".format(item.itemTotal())}",
                style = MaterialTheme.typography.bodyMedium,
                fontWeight = androidx.compose.ui.text.font.FontWeight.Bold
            )
            IconButton(
                onClick = { CartManager.removeItem(item) }
            ) {
                Icon(
                    imageVector = Icons.Default.Delete,
                    contentDescription = "Remove item"
                )
            }
        }
    }
}