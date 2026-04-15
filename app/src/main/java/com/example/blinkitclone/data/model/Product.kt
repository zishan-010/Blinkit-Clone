package com.example.blinkitclone.model

data class Product(
    val id: Int,
    val name: String,
    val price: Double,
    val discountPrice: Double? = null,
    val image: Any, 
    val quantity: Int = 1,
    val stock: Int = 50,
    val category: String = "General",
    val description: String = "Fresh and high quality product"
)
