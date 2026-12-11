
package com.example.task13form

import android.os.Bundle
import android.util.Patterns
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val nameInput = findViewById<EditText>(R.id.nameInput)
        val emailInput = findViewById<EditText>(R.id.emailInput)
        val passwordInput = findViewById<EditText>(R.id.passwordInput)
        val submitButton = findViewById<Button>(R.id.submitButton)
        val resultText = findViewById<TextView>(R.id.resultText)

        submitButton.setOnClickListener {
            val name = nameInput.text.toString().trim()
            val email = emailInput.text.toString().trim()
            val password = passwordInput.text.toString()

            when {
                name.isEmpty() -> {
                    nameInput.error = "Введите имя"
                    nameInput.requestFocus()
                }

                email.isEmpty() -> {
                    emailInput.error = "Введите email"
                    emailInput.requestFocus()
                }

                !Patterns.EMAIL_ADDRESS.matcher(email).matches() -> {
                    emailInput.error = "Некорректный email"
                    emailInput.requestFocus()
                }

                password.length < 6 -> {
                    passwordInput.error = "Минимум 6 символов"
                    passwordInput.requestFocus()
                }

                else -> {
                    resultText.text = "Регистрация успешна!\nИмя: $name"
                    Toast.makeText(
                        this,
                        "Данные проверены",
                        Toast.LENGTH_SHORT
                    ).show()
                }
            }
        }
    }
}
