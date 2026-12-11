package com.example.product

import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.product.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    private val products = listOf(
        Product("Смартфон", 24990, 4.8, true, "📱"),
        Product("Наушники", 5490, 4.6, true, "🎧"),
        Product("Умные часы", 8990, 4.5, false, "⌚"),
        Product("Ноутбук", 75990, 4.9, true, "💻")
    )

    private val cart = Cart()
    private var currentIndex = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        showProduct()

        binding.nextButton.setOnClickListener {
            currentIndex = (currentIndex + 1) % products.size
            showProduct()
        }

        binding.addButton.setOnClickListener {
            val product = products[currentIndex]

            if (product.inStock) {
                cart.add(product)
                updateCart()
            } else {
                Toast.makeText(
                    this,
                    "Товара нет в наличии",
                    Toast.LENGTH_SHORT
                ).show()
            }
        }

        binding.clearButton.setOnClickListener {
            cart.clear()
            updateCart()
        }
    }

    private fun showProduct() {
        val product = products[currentIndex]

        binding.productEmoji.text = product.emoji
        binding.productName.text = product.name
        binding.productPrice.text = "${product.price} ₽"
        binding.productRating.text = "⭐ ${product.rating}"

        binding.productAvailability.text =
            if (product.inStock) "В наличии" else "Нет в наличии"

        binding.productAvailability.setTextColor(
            getColor(
                if (product.inStock) {
                    R.color.in_stock
                } else {
                    R.color.out_of_stock
                }
            )
        )
    }

    private fun updateCart() {
        binding.cartInfo.text =
            "Товаров в корзине: ${cart.count()}\nСумма: ${cart.total()} ₽"
    }
}