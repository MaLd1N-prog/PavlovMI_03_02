package com.bignerdranch.android.pavlovmi_03_02

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class ThirdActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_third)

        // Находим элементы
        val tvResultValue = findViewById<TextView>(R.id.tvResultValue)
        val btnRegisterAgain = findViewById<Button>(R.id.btnRegisterAgain)

        // Получаем данные, переданные со SecondActivity
        val result = intent.getStringExtra("RESULT")
        val unit = intent.getStringExtra("UNIT")

        // Выводим результат, если данные пришли
        if (result != null && unit != null) {
            tvResultValue.text = "$result $unit"
        }

        // Кнопка "Регистрация" — возврат на первый экран
        btnRegisterAgain.setOnClickListener {
            val intent = Intent(this, MainActivity::class.java)
            intent.flags = Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_NEW_TASK
            startActivity(intent)
            finish()
        }
    }
}