package com.example.coffeeapp.data

import androidx.annotation.DrawableRes

// I use this data class to model one drink in the menu, including its id, name, image, description, base price, type and available sizes.
data class Drink(
    val id: Int,
    val name: String,
    @DrawableRes val imageRes: Int,
    val shortDesc: String,
    val basePrice: Double,
    val type: DrinkType,
    val sizes: List<DrinkSize> = DrinkSize.values().toList()
)