package com.bignerdranch.android.pavlovmi_03_02

import android.content.Intent
import android.content.SharedPreferences
import android.os.Bundle
import android.text.TextUtils
import android.widget.Button
import android.widget.EditText
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity


class MainActivity : AppCompatActivity() {

    private lateinit var etLogin: EditText
    private lateinit var etPassword: EditText
    private lateinit var btnStart: Button
    private lateinit var sharedPreferences: SharedPreferences

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        etLogin = findViewById(R.id.etLogin)
        etPassword = findViewById(R.id.etPassword)
        btnStart = findViewById(R.id.btnStart)
        sharedPreferences = getSharedPreferences(PREFS_NAME, MODE_PRIVATE)

        btnStart.setOnClickListener {
            val login = etLogin.text.toString().trim()
            val password = etPassword.text.toString().trim()

            //  Проверка на пустые поля
            if (TextUtils.isEmpty(login) || TextUtils.isEmpty(password)) {
                showAlertDialog("Введите логин и пароль")
                return@setOnClickListener
            }

            //  Логика входа/регистрации
            val savedLogin = sharedPreferences.getString(KEY_LOGIN, "") ?: ""
            val savedPassword = sharedPreferences.getString(KEY_PASSWORD, "") ?: ""

            if (savedLogin.isEmpty()) {
                // Первый вход — регистрация
                if (login == DEFAULT_LOGIN && password == DEFAULT_PASSWORD) {
                    sharedPreferences.edit()
                        .putString(KEY_LOGIN, login)
                        .putString(KEY_PASSWORD, password)
                        .apply()
                    goToSecondActivity()
                } else {
                    showAlertDialog("Для регистрации используйте:\nЛогин: ects\nПароль: ects2026")
                }
            } else {
                // Повторный вход — проверка
                if (login == savedLogin && password == savedPassword) {
                    goToSecondActivity()
                } else {
                    showAlertDialog("Неверный логин или пароль")
                }
            }
        }
    }

    private fun showAlertDialog(message: String) {
        AlertDialog.Builder(this)
            .setTitle("Ошибка")
            .setMessage(message)
            .setPositiveButton("OK") { dialog, _ -> dialog.dismiss() }
            .show()
    }

    private fun goToSecondActivity() {
        val intent = Intent(this, SecondActivity::class.java)
        startActivity(intent)
    }

    companion object {
        private const val PREFS_NAME = "UserPrefs"
        private const val KEY_LOGIN = "login"
        private const val KEY_PASSWORD = "password"
        private const val DEFAULT_LOGIN = "ects"
        private const val DEFAULT_PASSWORD = "ects2026"
    }
}