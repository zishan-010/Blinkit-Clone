package com.example.blinkitclone.viewmodel

import androidx.lifecycle.ViewModel
import com.example.blinkitclone.model.Product
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import javax.inject.Inject

@HiltViewModel
class CartViewModel @Inject constructor() : ViewModel() {

    private val _cartItems = MutableStateFlow<List<Product>>(emptyList())
    val cartItems: StateFlow<List<Product>> = _cartItems

    fun addToCart(product: Product) {
        val currentList = _cartItems.value.toMutableList()
        val existingProduct = currentList.find { it.id == product.id }

        if (existingProduct != null) {
            val updatedProduct = existingProduct.copy(
                quantity = existingProduct.quantity + 1
            )
            val index = currentList.indexOf(existingProduct)
            currentList[index] = updatedProduct
        } else {
            currentList.add(product.copy(quantity = 1))
        }

        _cartItems.value = currentList
    }

    fun removeFromCart(product: Product) {
        val currentList = _cartItems.value.toMutableList()
        val existingProduct = currentList.find { it.id == product.id }

        if (existingProduct != null) {
            if (existingProduct.quantity > 1) {
                val updatedProduct = existingProduct.copy(
                    quantity = existingProduct.quantity - 1
                )
                val index = currentList.indexOf(existingProduct)
                currentList[index] = updatedProduct
            } else {
                currentList.remove(existingProduct)
            }
        }

        _cartItems.value = currentList
    }

    fun getTotalPrice(): Double {
        return _cartItems.value.sumOf { it.price * it.quantity }
    }

    fun clearCart() {
        _cartItems.value = emptyList()
    }
}