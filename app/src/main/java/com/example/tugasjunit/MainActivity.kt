package com.example.tugasjunit

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val etEmail = findViewById<EditText>(R.id.et_email)
        val btnValidate = findViewById<Button>(R.id.btn_validate)
        val tvResult = findViewById<TextView>(R.id.tv_result)
        val validator = Validator()

        btnValidate.setOnClickListener {
            val email = etEmail.text.toString()
            if (validator.validateEmail(email)) {
                tvResult.text = "Email Valid"
            } else {
                tvResult.text = "Email Invalid"
            }
        }
    }
}