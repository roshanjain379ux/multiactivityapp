package com.example.multiactivityapp

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    private lateinit var edit: EditText
    private lateinit var resultText: TextView
    private lateinit var checkBtn: Button
    private lateinit var navFactorial: Button
    private lateinit var navCalculator: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        edit = findViewById(R.id.edit)
        resultText = findViewById(R.id.result)
        checkBtn = findViewById(R.id.checkbutton)
        navFactorial = findViewById(R.id.nav1)
        navCalculator = findViewById(R.id.nav2)

        checkBtn.setOnClickListener {
            val input = edit.text.toString()
            if (input.isEmpty()) {
                resultText.text = "Please enter a number"
            } else {
                try {
                    val num = input.toInt()
                    if (num % 2 == 0) {
                        resultText.text = "$num is Even"
                    } else {
                        resultText.text = "$num is Odd"
                    }
                } catch (e: Exception) {
                    resultText.text = "Invalid Input"
                }
            }
        }

        navFactorial.setOnClickListener {
            startActivity(Intent(this, FactorialActivity::class.java))
        }

        navCalculator.setOnClickListener {
            startActivity(Intent(this, CalculatorActivity::class.java))
        }
    }
}
