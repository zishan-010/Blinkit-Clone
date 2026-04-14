package com.example.blinkitclone.model

data class Product(
    val id: Int,
    val name: String,
    val price: Double,
    val image: Any, // Changed from imageResId to Any to support both Resource IDs and URLs
    val quantity: Int = 1,
    val category: String = "General"
)
