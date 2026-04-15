package com.example.blinkitclone.data.repository

import com.example.blinkitclone.model.Product
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class ProductRepository @Inject constructor() {

    private val _products = MutableStateFlow<List<Product>>(
        listOf(
            // --- FRUITS ---
            Product(
                id = 1,
                name = "Fresh Apple",
                price = 180.0,
                discountPrice = 150.0,
                image = "https://images.unsplash.com/photo-1567306226416-28f0efdc88ce?q=80&w=500",
                category = "Fruits",
                stock = 100
            ),
            Product(
                id = 2,
                name = "Banana",
                price = 60.0,
                image = "https://images.unsplash.com/photo-1481349518771-20055b2a7b24?q=80&w=500",
                category = "Fruits",
                stock = 200
            ),
            Product(
                id = 3,
                name = "Pineapple",
                price = 95.0,
                image = "https://images.unsplash.com/photo-1589820296156-2454bb8a6ad1?q=80&w=500",
                category = "Fruits",
                stock = 50
            ),
            Product(
                id = 4,
                name = "Papaya",
                price = 70.0,
                discountPrice = 55.0,
                image = "https://plus.unsplash.com/premium_photo-1723126209077-f298ec1aa178?w=600&auto=format&fit=crop&q=60&ixlib=rb-4.1.0&ixid=M3wxMjA3fDB8MHxzZWFyY2h8MTN8fHBhcGF5YXxlbnwwfHwwfHx8MA%3D%3D",
                category = "Fruits",
                stock = 80
            ),

            // --- SNACKS & DRINKS ---
            Product(
                id = 5,
                name = "Potato Wafer",
                price = 20.0,
                image = "https://images.unsplash.com/photo-1694101493127-eca6dfef5011?w=600&auto=format&fit=crop&q=60&ixlib=rb-4.1.0&ixid=M3wxMjA3fDB8MHxzZWFyY2h8MTB8fHBvdGF0byUyMHdhZmVyfGVufDB8fDB8fHww",
                category = "Snacks",
                stock = 300
            ),
            Product(
                id = 6,
                name = "Cold Drink (Coca Cola)",
                price = 65.0,
                image = "https://images.unsplash.com/photo-1622483767028-3f66f32aef97?q=80&w=500",
                category = "Drinks",
                stock = 150
            ),
            Product(
                id = 7,
                name = "Fresh Bread",
                price = 45.0,
                image = "https://images.unsplash.com/photo-1509440159596-0249088772ff?q=80&w=500",
                category = "Bakery",
                stock = 40
            ),

            // --- MAKEUP ---
            Product(
                id = 8,
                name = "Maybelline Lipstick",
                price = 450.0,
                discountPrice = 399.0,
                image = "https://images.unsplash.com/photo-1586495777744-4413f21062fa?q=80&w=500",
                category = "Makeup",
                stock = 60
            ),
            Product(
                id = 9,
                name = "Matte Eyeliner",
                price = 299.0,
                image = "https://images.unsplash.com/photo-1631214524020-7e18db9a8f92?w=900&auto=format&fit=crop&q=60&ixlib=rb-4.1.0&ixid=M3wxMjA3fDB8MHxzZWFyY2h8Mnx8bWF0dGUlMjBleWVsaW5lcnxlbnwwfHwwfHx8MA%3D%3D",
                category = "Makeup",
                stock = 100
            ),
            Product(
                id = 10,
                name = "Eyeshadow Palette",
                price = 899.0,
                image = "https://images.unsplash.com/photo-1512496015851-a90fb38ba796?q=80&w=500",
                category = "Makeup",
                stock = 25
            )
        )
    )

    val products: StateFlow<List<Product>> = _products

    fun getProducts(): List<Product> = _products.value

    fun addProduct(product: Product) {
        val currentList = _products.value.toMutableList()
        currentList.add(product)
        _products.value = currentList
    }

    fun updateProduct(product: Product) {
        val currentList = _products.value.toMutableList()
        val index = currentList.indexOfFirst { it.id == product.id }
        if (index != -1) {
            currentList[index] = product
            _products.value = currentList
        }
    }

    fun deleteProduct(productId: Int) {
        val currentList = _products.value.toMutableList()
        currentList.removeAll { it.id == productId }
        _products.value = currentList
    }

    fun updateStock(productId: Int, quantitySold: Int) {
        val currentList = _products.value.toMutableList()
        val index = currentList.indexOfFirst { it.id == productId }
        if (index != -1) {
            val product = currentList[index]
            currentList[index] = product.copy(stock = product.stock - quantitySold)
            _products.value = currentList
        }
    }
}
