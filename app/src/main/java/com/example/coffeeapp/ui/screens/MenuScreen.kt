package com.example.coffeeapp.ui.screens

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Coffee
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.coffeeapp.data.Drink
import com.example.coffeeapp.data.DrinkType
import com.example.coffeeapp.data.MenuRepository
import com.example.coffeeapp.ui.theme.BrownDark
import com.example.coffeeapp.ui.theme.BrownLight

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MenuScreen(
    onDrinkSelected: (Int) -> Unit,
    onBack: () -> Unit
) {
    // we keep the selected drink type in state so the list updates when we tap a different category chip.
    var selectedType by remember { mutableStateOf(DrinkType.COFFEE) }

    val drinks: List<Drink> = MenuRepository.drinksByType(selectedType)

    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = { Text("Menu") },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(
                            imageVector = Icons.Default.Coffee,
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
            // we use a Row of FilterChips so we can switch the visible drinks between coffee, latte and tea.
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceEvenly
            ) {
                DrinkType.values().forEach { type ->
                    FilterChip(
                        selected = (type == selectedType),
                        onClick = { selectedType = type },
                        label = {
                            Text(
                                text = when (type) {
                                    DrinkType.COFFEE -> "Coffee"
                                    DrinkType.LATTE -> "Latte"
                                    DrinkType.TEA -> "Tea"
                                }
                            )
                        },
                        colors = FilterChipDefaults.filterChipColors(
                            selectedContainerColor = BrownDark,
                            selectedLabelColor = MaterialTheme.colorScheme.onPrimary
                        )
                    )
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            // we use LazyColumn so the drink cards are displayed in a scrollable list that only composes what is visible.
            LazyColumn {
                items(drinks) { drink ->
                    DrinkCard(
                        drink = drink,
                        onClick = { onDrinkSelected(drink.id) }
                    )
                }
            }
        }
    }
}

@Composable
private fun DrinkCard(
    drink: Drink,
    onClick: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp)
            .clickable(onClick = onClick),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surface
        ),
        elevation = CardDefaults.cardElevation(4.dp)
    ) {
        Row(
            modifier = Modifier
                .padding(12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            // we show a small icon on the left so each drink card has a simple visual for the drink.
            Icon(
                painter = painterResource(id = drink.imageRes),
                contentDescription = drink.name,
                tint = BrownLight,
                modifier = Modifier
                    .size(48.dp)
                    .clip(RectangleShape)
            )

            Spacer(modifier = Modifier.width(12.dp))

            Column(
                modifier = Modifier.weight(1f)
            ) {
                Text(
                    text = drink.name,
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    text = drink.shortDesc,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f)
                )
            }

            Text(
                text = "$${"%.2f".format(drink.basePrice)}",
                style = MaterialTheme.typography.bodyMedium,
                fontWeight = FontWeight.Bold
            )
        }
    }
}