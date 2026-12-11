package com.example.product

class Cart {

    private val items = mutableListOf<Product>()

    fun add(product: Product) {
        items.add(product)
    }

    fun count(): Int {
        return items.size
    }

    fun total(): Int {
        return items.sumOf { it.price }
    }

    fun clear() {
        items.clear()
    }
}