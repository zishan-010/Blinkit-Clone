package com.example.blinkitclone.viewmodel

import androidx.lifecycle.ViewModel
import com.example.blinkitclone.data.repository.ProductRepository
import com.example.blinkitclone.model.DeliveryType
import com.example.blinkitclone.model.Order
import com.example.blinkitclone.model.OrderStatus
import com.example.blinkitclone.model.Product
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import java.util.UUID
import javax.inject.Inject

@HiltViewModel
class CartViewModel @Inject constructor(
    private val repository: ProductRepository
) : ViewModel() {

    private val _cartItems = MutableStateFlow<List<Product>>(emptyList())
    val cartItems: StateFlow<List<Product>> = _cartItems

    private val _orderHistory = MutableStateFlow<List<Order>>(emptyList())
    val orderHistory: StateFlow<List<Order>> = _orderHistory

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
        return _cartItems.value.sumOf { (it.discountPrice ?: it.price) * it.quantity }
    }

    fun placeOrder(deliveryType: DeliveryType, address: String?) {
        val order = Order(
            orderId = UUID.randomUUID().toString().substring(0, 8).uppercase(),
            items = _cartItems.value,
            totalPrice = getTotalPrice(),
            status = OrderStatus.PLACED,
            deliveryType = deliveryType,
            address = address
        )
        
        // Update stock
        _cartItems.value.forEach { product ->
            repository.updateStock(product.id, product.quantity)
        }

        _orderHistory.value = _orderHistory.value + order
        clearCart()
    }

    fun clearCart() {
        _cartItems.value = emptyList()
    }
}
