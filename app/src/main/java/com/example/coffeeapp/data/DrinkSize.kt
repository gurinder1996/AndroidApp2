package com.example.coffeeapp.data

// I use this enum to define fixed drink sizes and how much each size changes the base price.
enum class DrinkSize(val label: String, val priceAdjustment: Double) {
    SMALL("Small", 0.0),
    MEDIUM("Medium", 0.50),
    LARGE("Large", 1.00)
}