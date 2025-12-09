package com.example.coffeeapp.data

import androidx.compose.runtime.mutableStateListOf

// I use a singleton object so my cart data lives in memory and is shared across all screens without adding a database yet.
object CartManager {

    // I use a mutableStateList so Compose UI auto-updates when the cart changes.
    val cartItems = mutableStateListOf<CartItem>()

    // I use this function to either add a new cart line or increment the quantity when the same drink and size are already present.
    fun addToCart(drink: Drink, size: DrinkSize) {
        val existing = cartItems.find { it.drink.id == drink.id && it.size == size }
        if (existing != null) {
            existing.quantity += 1
        } else {
            cartItems.add(CartItem(drink, size, 1))
        }
    }
    // I update the quantity here and if it drops to zero I remove the item from the cart so I never keep empty lines.
    fun updateQuantity(item: CartItem, newQuantity: Int) {
        if (newQuantity <= 0) {
            cartItems.remove(item)
        } else {
            item.quantity = newQuantity
        }
    }
    // This helper lets me completely remove a single item row from the cart.
    fun removeItem(item: CartItem) {
        cartItems.remove(item)
    }

    fun clearCart() {
        cartItems.clear()
    }

    // I calculate the subtotal by summing itemTotal() for every CartItem so all of the price math stays in this data layer instead of the UI.
    fun getSubtotal(): Double =
        cartItems.sumOf { it.itemTotal() }

    // I calculate the tax as 14% of the subtotal (tax = subtotal * 0.14) so I can easily change the rate later in one place.
    fun getTax(): Double =
        getSubtotal() * 0.14

    // I calculate the final total by adding the subtotal and the tax so every screen shows the same consistent number.
    fun getTotal(): Double =
        getSubtotal() + getTax()
}