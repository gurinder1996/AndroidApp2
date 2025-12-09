package com.example.coffeeapp.data

import com.example.coffeeapp.R

// here is an in-memory list of drinks here so we can build and filter a fake menu without setting up a real database.
object MenuRepository {

    val drinks: List<Drink> = listOf(
        Drink(
            id = 1,
            name = "Regular Coffee",
            imageRes = R.drawable.coffee,
            shortDesc = "Fresh brewed coffee.",
            basePrice = 1.99,
            type = DrinkType.COFFEE
        ),
        Drink(
            id = 2,
            name = "Dark Roast",
            imageRes = R.drawable.coffee,
            shortDesc = "Bold, rich and smooth.",
            basePrice = 2.19,
            type = DrinkType.COFFEE
        ),
        Drink(
            id = 3,
            name = "Vanilla Latte",
            imageRes = R.drawable.latte,
            shortDesc = "Espresso with steamed milk and vanilla.",
            basePrice = 3.49,
            type = DrinkType.LATTE
        ),
        Drink(
            id = 4,
            name = "Mocha Latte",
            imageRes = R.drawable.latte,
            shortDesc = "Chocolate, espresso and milk.",
            basePrice = 3.79,
            type = DrinkType.LATTE
        ),
        Drink(
            id = 5,
            name = "Green Tea",
            imageRes = R.drawable.tea,
            shortDesc = "Light and refreshing steeped tea.",
            basePrice = 1.79,
            type = DrinkType.TEA
        ),
        Drink(
            id = 6,
            name = "Earl Grey Tea",
            imageRes = R.drawable.tea,
            shortDesc = "Classic black tea with bergamot.",
            basePrice = 1.89,
            type = DrinkType.TEA
        )
    )

    // we use this helper to return only the drinks that match a selected DrinkType for the menu screen.
    fun drinksByType(type: DrinkType): List<Drink> =
        drinks.filter { it.type == type }

    // we use this helper to look up a single drink by id when I navigate to the detail screen.
    fun getDrinkById(id: Int): Drink? =
        drinks.find { it.id == id }
}