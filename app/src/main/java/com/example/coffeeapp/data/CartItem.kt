package com.example.coffeeapp.data

//  this data class is used for a single row in the cart, tying a drink, a size and a quantity together.
data class CartItem(
    val drink: Drink,
    var size: DrinkSize,
    var quantity: Int = 1
) {
    // I calculate the total price for this cart line by adding the size adjustment to the base price and then multiplying by the quantity.
    fun itemTotal(): Double {
        return (drink.basePrice + size.priceAdjustment) * quantity
    }
}