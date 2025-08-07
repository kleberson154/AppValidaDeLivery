package com.kleberson.appvalidadelivery

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import androidx.appcompat.app.AppCompatActivity

class LoginActivity: AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_login)

        val email = findViewById<EditText>(R.id.editTextInputEmail)
        val password = findViewById<EditText>(R.id.editTextInputPassword)
        val btnEnter = findViewById<Button>(R.id.buttonEnter)

        btnEnter.setOnClickListener {
            val emailText = email.text.toString()
            val passwordText = password.text.toString()

            if (emailText.isEmpty() || passwordText.isEmpty()) {
                email.error = "Email cannot be empty"
                password.error = "Password cannot be empty"
            } else {
                startActivity(Intent(this, MainActivity::class.java))
            }
        }
    }
}