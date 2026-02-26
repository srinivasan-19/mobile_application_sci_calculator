package com.example.scicalculator

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import kotlin.math.*

class MainActivity : AppCompatActivity() {

    private lateinit var display: TextView
    private var currentInput = ""
    private var firstNumber = 0.0
    private var operator = ""

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        display = findViewById(R.id.display)

        val buttonIds = listOf(
            R.id.btn0, R.id.btn1, R.id.btn2, R.id.btn3,
            R.id.btn4, R.id.btn5, R.id.btn6,
            R.id.btn7, R.id.btn8, R.id.btn9,
            R.id.btnDot,
            R.id.btnPlus, R.id.btnMinus,
            R.id.btnMultiply, R.id.btnDivide,
            R.id.btnEqual, R.id.btnClear,
            R.id.btnSin, R.id.btnCos,
            R.id.btnTan, R.id.btnLog,
            R.id.btnSqrt
        )

        for (id in buttonIds) {
            val button = findViewById<Button>(id)
            button.setOnClickListener {
                handleClick(button.text.toString())
            }
        }
    }

    private fun handleClick(value: String) {

        when (value) {

            "C" -> {
                currentInput = ""
                firstNumber = 0.0
                operator = ""
                display.text = "0"
            }

            "+", "-", "×", "÷" -> {
                if (currentInput.isNotEmpty()) {
                    firstNumber = currentInput.toDouble()
                    operator = value
                    currentInput = ""
                }
            }

            "=" -> {
                if (currentInput.isNotEmpty() && operator.isNotEmpty()) {

                    val secondNumber = currentInput.toDouble()
                    val result = when (operator) {
                        "+" -> firstNumber + secondNumber
                        "-" -> firstNumber - secondNumber
                        "×" -> firstNumber * secondNumber
                        "÷" -> if (secondNumber != 0.0) firstNumber / secondNumber else 0.0
                        else -> 0.0
                    }

                    display.text = result.toString()
                    currentInput = result.toString()
                    operator = ""
                }
            }

            "SIN" -> {
                if (currentInput.isNotEmpty()) {
                    val number = currentInput.toDouble()
                    val result = sin(Math.toRadians(number))
                    display.text = result.toString()
                    currentInput = result.toString()
                }
            }

            "COS" -> {
                if (currentInput.isNotEmpty()) {
                    val number = currentInput.toDouble()
                    val result = cos(Math.toRadians(number))
                    display.text = result.toString()
                    currentInput = result.toString()
                }
            }

            "TAN" -> {
                if (currentInput.isNotEmpty()) {
                    val number = currentInput.toDouble()
                    val result = tan(Math.toRadians(number))
                    display.text = result.toString()
                    currentInput = result.toString()
                }
            }

            "LOG" -> {
                if (currentInput.isNotEmpty()) {
                    val number = currentInput.toDouble()
                    if (number > 0) {
                        val result = log10(number)
                        display.text = result.toString()
                        currentInput = result.toString()
                    }
                }
            }

            "√" -> {
                if (currentInput.isNotEmpty()) {
                    val number = currentInput.toDouble()
                    if (number >= 0) {
                        val result = sqrt(number)
                        display.text = result.toString()
                        currentInput = result.toString()
                    }
                }
            }

            else -> {
                currentInput += value
                display.text = currentInput
            }
        }
    }
}