package com.example.icetask2

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    private lateinit var num1: EditText
    private lateinit var num2: EditText
    private lateinit var result: TextView

    private val mathFunctions = MathFunctions()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        num1 = findViewById(R.id.editTextNumber1)
        num2 = findViewById(R.id.editTextNumber2)
        result = findViewById(R.id.textViewResult)

        val addBtn = findViewById<Button>(R.id.buttonAdd)
        val subtractBtn = findViewById<Button>(R.id.buttonSubtract)
        val multiplyBtn = findViewById<Button>(R.id.buttonMultiply)
        val sqrtBtn = findViewById<Button>(R.id.buttonSqrt)

        addBtn.setOnClickListener {
            val n1 = num1.text.toString().toDoubleOrNull()
            val n2 = num2.text.toString().toDoubleOrNull()

            if (n1 != null && n2 != null) {
                val answer = mathFunctions.add(n1, n2)
                result.text = getString(R.string.result_label, answer.toString())
            } else {
                Toast.makeText(this, getString(R.string.error_invalid_numbers), Toast.LENGTH_SHORT).show()
            }
        }

        subtractBtn.setOnClickListener {
            val n1 = num1.text.toString().toDoubleOrNull()
            val n2 = num2.text.toString().toDoubleOrNull()

            if (n1 != null && n2 != null) {
                val answer = mathFunctions.subtract(n1, n2)
                result.text = getString(R.string.result_label, answer.toString())
            } else {
                Toast.makeText(this, getString(R.string.error_invalid_numbers), Toast.LENGTH_SHORT).show()
            }
        }

        multiplyBtn.setOnClickListener {
            val n1 = num1.text.toString().toDoubleOrNull()
            val n2 = num2.text.toString().toDoubleOrNull()

            if (n1 != null && n2 != null) {
                val answer = mathFunctions.multiply(n1, n2)
                result.text = getString(R.string.result_label, answer.toString())
            } else {
                Toast.makeText(this, getString(R.string.error_invalid_numbers), Toast.LENGTH_SHORT).show()
            }
        }

        sqrtBtn.setOnClickListener {
            val n1 = num1.text.toString().toDoubleOrNull()

            if (n1 != null) {
                val answer = mathFunctions.squareRoot(n1)
                result.text = getString(R.string.square_root_label, answer.toString())
            } else {
                Toast.makeText(this, getString(R.string.error_invalid_number), Toast.LENGTH_SHORT).show()
            }
        }
    }
}
