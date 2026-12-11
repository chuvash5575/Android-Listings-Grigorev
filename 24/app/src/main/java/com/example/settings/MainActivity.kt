package com.example.settings

import android.content.SharedPreferences
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.app.AppCompatDelegate
import androidx.core.content.edit
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.core.widget.doAfterTextChanged
import com.example.settings.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    companion object {
        private const val PREFS_NAME = "settings"
        private const val KEY_NAME = "name"
        private const val KEY_TEXT_SIZE = "text_size"
        private const val KEY_DARK = "dark_theme"
        private const val KEY_NOTIFICATIONS = "notifications"
    }

    private lateinit var binding: ActivityMainBinding
    private lateinit var prefs: SharedPreferences

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        ViewCompat.setOnApplyWindowInsetsListener(binding.main) { v, insets ->
            val bars = insets.getInsets(
                WindowInsetsCompat.Type.systemBars()
            )
            v.setPadding(bars.left, bars.top, bars.right, bars.bottom)
            insets
        }

        prefs = getSharedPreferences(PREFS_NAME, MODE_PRIVATE)

        binding.etName.setText(prefs.getString(KEY_NAME, ""))
        binding.sliderSize.value = prefs.getFloat(KEY_TEXT_SIZE, 18f)
        binding.swDark.isChecked = prefs.getBoolean(KEY_DARK, false)
        binding.swNotifications.isChecked =
            prefs.getBoolean(KEY_NOTIFICATIONS, true)

        updatePreview()

        binding.etName.doAfterTextChanged { text ->
            prefs.edit {
                putString(KEY_NAME, text.toString())
            }
            updatePreview()
        }

        binding.sliderSize.addOnChangeListener { _, value, _ ->
            prefs.edit {
                putFloat(KEY_TEXT_SIZE, value)
            }
            updatePreview()
        }

        binding.swNotifications.setOnCheckedChangeListener { _, checked ->
            prefs.edit {
                putBoolean(KEY_NOTIFICATIONS, checked)
            }
        }

        binding.swDark.setOnCheckedChangeListener { _, checked ->
            prefs.edit {
                putBoolean(KEY_DARK, checked)
            }
            applyTheme(checked)
        }
    }

    private fun updatePreview() {
        val name = binding.etName.text.toString().ifEmpty {
            "незнакомец"
        }
        binding.tvPreview.text = "Привет, $name!"
        binding.tvPreview.textSize = binding.sliderSize.value
    }

    private fun applyTheme(dark: Boolean) {
        val mode = if (dark) {
            AppCompatDelegate.MODE_NIGHT_YES
        } else {
            AppCompatDelegate.MODE_NIGHT_NO
        }

        AppCompatDelegate.setDefaultNightMode(mode)
    }
}