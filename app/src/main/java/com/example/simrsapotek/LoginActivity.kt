package com.example.simrsapotek

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class LoginActivity : AppCompatActivity() {

    private lateinit var edtEmail: EditText
    private lateinit var edtPassword: EditText
    private lateinit var btnLogin: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_login)

        edtEmail = findViewById(R.id.edtEmail)
        edtPassword = findViewById(R.id.edtPassword)
        var passwordVisible = false

        edtPassword.setOnTouchListener { _, event ->
            val drawableEnd = 2

            if (event.action == android.view.MotionEvent.ACTION_UP) {
                if (event.rawX >= edtPassword.right - edtPassword.compoundDrawables[drawableEnd].bounds.width() - edtPassword.paddingEnd) {

                    passwordVisible = !passwordVisible

                    if (passwordVisible) {
                        edtPassword.inputType =
                            android.text.InputType.TYPE_CLASS_TEXT or
                                    android.text.InputType.TYPE_TEXT_VARIATION_VISIBLE_PASSWORD
                    } else {
                        edtPassword.inputType =
                            android.text.InputType.TYPE_CLASS_TEXT or
                                    android.text.InputType.TYPE_TEXT_VARIATION_PASSWORD
                    }

                    edtPassword.setSelection(edtPassword.text.length)
                    true
                } else {
                    false
                }
            } else {
                false
            }
        }
        btnLogin = findViewById(R.id.btnLogin)

        btnLogin.setOnClickListener {
            val email = edtEmail.text.toString().trim()
            val password = edtPassword.text.toString().trim()

            if (email.isEmpty() || password.isEmpty()) {
                Toast.makeText(
                    this,
                    "Email dan password wajib diisi",
                    Toast.LENGTH_SHORT
                ).show()
                return@setOnClickListener
            }

            when {
                email == "admin@rs.com" && password == "12345" -> {
                    startActivity(
                        Intent(
                            this,
                            ObatActivity::class.java
                        )
                    )
                    finish()
                }

                email == "apoteker@rs.com" && password == "12345" -> {
                    startActivity(
                        Intent(
                            this,
                            AntreanActivity::class.java
                        )
                    )
                    finish()
                }

                else -> {
                    Toast.makeText(
                        this,
                        "Email atau password tidak sesuai",
                        Toast.LENGTH_SHORT
                    ).show()
                }
            }
        }
    }
}