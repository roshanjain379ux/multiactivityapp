package com.example.multiactivityapp

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class FactorialActivity : AppCompatActivity() {

    private lateinit var edit: EditText
    private lateinit var result: TextView
    private lateinit var factorialBtn: Button
    private lateinit var navHome: Button
    private lateinit var navCalculator: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.factorial)

        // views
        edit = findViewById(R.id.editFactorial)
        result = findViewById(R.id.factorialResult)
        factorialBtn = findViewById(R.id.btnFactorial)

        navHome = findViewById(R.id.nav1)
        navCalculator = findViewById(R.id.nav2)

        // navigation
        navHome.setOnClickListener {
            startActivity(Intent(this, MainActivity::class.java))
        }

        navCalculator.setOnClickListener {
            startActivity(Intent(this, CalculatorActivity::class.java))
        }

        // factorial logic
        factorialBtn.setOnClickListener {

            val input = edit.text.toString()

            if (input.isEmpty()) {
                result.text = "Please enter number"
                return@setOnClickListener
            }

            val number = input.toInt()

            var fact = 1L
            for (i in 1..number) {
                fact *= i
            }

            result.text = "Factorial = $fact"
        }
    }
}