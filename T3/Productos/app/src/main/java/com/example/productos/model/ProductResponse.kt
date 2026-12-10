package com.example.productos.model

data class ProductResponse (
    val products: List<Product?>? = null,
    val total: Long? = null,
    val skip: Long? = null,
    val limit: Long? = null
)