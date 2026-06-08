package com.example.mad

import android.graphics.Color
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import java.util.Locale

class BmiResultActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_bmi_result)

        val name = intent.getStringExtra("NAME")
        val age = intent.getStringExtra("AGE")
        val heightCm = intent.getFloatExtra("HEIGHT", 0f)
        val weightKg = intent.getFloatExtra("WEIGHT", 0f)

        val tvResName = findViewById<TextView>(R.id.tvResName)
        val tvResAge = findViewById<TextView>(R.id.tvResAge)
        val tvBmiValue = findViewById<TextView>(R.id.tvBmiValue)
        val tvBmiCategory = findViewById<TextView>(R.id.tvBmiCategory)
        val btnRecalculate = findViewById<Button>(R.id.btnRecalculate)

        // Calculate BMI
        // Height(m) = height (cm)/100
        val heightM = heightCm / 100
        
        if (heightM > 0) {
            // BMI = weight (kg) / (height (m))²
            val bmi = weightKg / (heightM * heightM)
            
            tvResName.text = "Name: $name"
            tvResAge.text = "Age: $age | Height: ${heightCm}cm | Weight: ${weightKg}kg"
            tvBmiValue.text = String.format(Locale.US, "%.2f", bmi)

            // Indicate BMI as:
            // Underweight (Blue): A BMI less than 18.5
            // Normal (Green): A BMI between 18.5 and 24.9
            // Overweight (Red): A BMI of 25.0 and above
            when {
                bmi < 18.5 -> {
                    tvBmiCategory.text = "Underweight"
                    tvBmiCategory.setTextColor(Color.BLUE)
                }
                bmi <= 24.9 -> {
                    tvBmiCategory.text = "Normal"
                    tvBmiCategory.setTextColor(Color.GREEN)
                }
                else -> {
                    tvBmiCategory.text = "Overweight"
                    tvBmiCategory.setTextColor(Color.RED)
                }
            }
        } else {
            tvBmiValue.text = "Error"
            tvBmiCategory.text = "Invalid Height"
            tvBmiCategory.setTextColor(Color.WHITE)
        }

        btnRecalculate.setOnClickListener {
            finish()
        }
    }
}