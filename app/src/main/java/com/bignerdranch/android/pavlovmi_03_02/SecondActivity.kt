package com.bignerdranch.android.pavlovmi_03_02

import android.content.Intent
import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.EditText
import android.widget.Spinner
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import java.util.Locale

class SecondActivity : AppCompatActivity() {

    private lateinit var etInputNumber: EditText
    private lateinit var spinnerFrom: Spinner
    private lateinit var spinnerTo: Spinner
    private lateinit var btnCalculate: Button
    private lateinit var tvResultSecond: TextView

    // Единицы измерения
    private val units = arrayOf("Байт", "Килобайт", "Мегабайт", "Гигабайт")

    // Коэффициенты перевода в байты
    private val multipliers = doubleArrayOf(
        1.0,
        1024.0,
        1024.0 * 1024.0,
        1024.0 * 1024.0 * 1024.0
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_second)

        etInputNumber = findViewById(R.id.etInputNumber)
        spinnerFrom = findViewById(R.id.spinnerFrom)
        spinnerTo = findViewById(R.id.spinnerTo)
        btnCalculate = findViewById(R.id.btnCalculate)
        tvResultSecond = findViewById(R.id.tvResultSecond)

        // Адаптер для спиннеров
        val adapter = ArrayAdapter(
            this,
            android.R.layout.simple_spinner_item,
            units
        )
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        spinnerFrom.adapter = adapter
        spinnerTo.adapter = adapter

        btnCalculate.setOnClickListener {
            calculateAndShowResult()
        }
    }

    private fun calculateAndShowResult() {
        val inputStr = etInputNumber.text.toString().trim()
        if (inputStr.isEmpty()) {
            Toast.makeText(this, "Введите число", Toast.LENGTH_SHORT).show()
            return
        }

        try {
            val value = inputStr.toDouble()
            val fromIndex = spinnerFrom.selectedItemPosition
            val toIndex = spinnerTo.selectedItemPosition


            val inBytes = value * multipliers[fromIndex]
            val result = inBytes / multipliers[toIndex]


            val resultStr = String.format(Locale.US, "%.4f", result)
            val targetUnit = units[toIndex]


            tvResultSecond.text = "$resultStr $targetUnit"


            val intent = Intent(this, ThirdActivity::class.java)
            intent.putExtra("RESULT", resultStr)
            intent.putExtra("UNIT", targetUnit)
            startActivity(intent)

        } catch (e: NumberFormatException) {
            Toast.makeText(this, "Некорректное число", Toast.LENGTH_SHORT).show()
        }
    }
}