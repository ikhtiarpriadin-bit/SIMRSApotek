package com.example.simrsapotek

import android.content.Intent
import android.os.Bundle
import android.text.InputType
import android.view.MotionEvent
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.android.volley.Request
import com.android.volley.toolbox.JsonObjectRequest
import com.android.volley.toolbox.Volley
import org.json.JSONObject

class LoginActivity : AppCompatActivity() {

    private lateinit var edtEmail: EditText
    private lateinit var edtPassword: EditText
    private lateinit var btnLogin: Button
    private lateinit var txtTentangKami: TextView

    private var passwordVisible = false

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_login)

        edtEmail = findViewById(R.id.edtEmail)
        edtPassword = findViewById(R.id.edtPassword)
        btnLogin = findViewById(R.id.btnLogin)
        txtTentangKami = findViewById(R.id.txtTentangKami)

        edtPassword.setOnTouchListener { _, event ->

            val drawableEnd = 2

            if (event.action == MotionEvent.ACTION_UP) {

                val drawable =
                    edtPassword.compoundDrawables[drawableEnd]

                if (drawable != null &&
                    event.rawX >=
                    edtPassword.right -
                    drawable.bounds.width() -
                    edtPassword.paddingEnd
                ) {

                    passwordVisible =
                        !passwordVisible

                    if (passwordVisible) {
                        edtPassword.inputType =
                            InputType.TYPE_CLASS_TEXT or
                                    InputType.TYPE_TEXT_VARIATION_VISIBLE_PASSWORD
                    } else {
                        edtPassword.inputType =
                            InputType.TYPE_CLASS_TEXT or
                                    InputType.TYPE_TEXT_VARIATION_PASSWORD
                    }

                    edtPassword.setSelection(
                        edtPassword.text.length
                    )

                    true
                } else {
                    false
                }

            } else {
                false
            }
        }

        txtTentangKami.setOnClickListener {
            startActivity(
                Intent(
                    this,
                    AboutActivity::class.java
                )
            )
        }

        btnLogin.setOnClickListener {
            val email =
                edtEmail.text.toString().trim()

            val password =
                edtPassword.text.toString().trim()

            if (email.isEmpty() || password.isEmpty()) {
                Toast.makeText(
                    this,
                    "Email dan password wajib diisi",
                    Toast.LENGTH_SHORT
                ).show()
            } else {
                loginApi(
                    email,
                    password
                )
            }
        }
    }

    private fun loginApi(
        email: String,
        password: String
    ) {
        val url =
            "https://farmasi4d06.vps-poliban.my.id/backend/api/api_login.php"

        val jsonBody =
            JSONObject()

        jsonBody.put(
            "email",
            email
        )

        jsonBody.put(
            "password",
            password
        )

        val request =
            JsonObjectRequest(
                Request.Method.POST,
                url,
                jsonBody,
                { response ->

                    val status =
                        response.optString("status")

                    if (status == "success") {
                        val data =
                            response.getJSONObject("data")

                        val role =
                            data.getString("role_name")

                        Toast.makeText(
                            this,
                            "Login berhasil sebagai $role",
                            Toast.LENGTH_SHORT
                        ).show()

                        if (role == "admin") {
                            startActivity(
                                Intent(
                                    this,
                                    ObatActivity::class.java
                                )
                            )
                            finish()
                        } else if (role == "apoteker") {
                            startActivity(
                                Intent(
                                    this,
                                    AntreanActivity::class.java
                                )
                            )
                            finish()
                        } else {
                            Toast.makeText(
                                this,
                                "Role tidak dikenali",
                                Toast.LENGTH_SHORT
                            ).show()
                        }

                    } else {
                        val message =
                            response.optString(
                                "message",
                                "Email atau password salah"
                            )

                        Toast.makeText(
                            this,
                            message,
                            Toast.LENGTH_SHORT
                        ).show()
                    }
                },
                { error ->

                    val statusCode =
                        error.networkResponse?.statusCode

                    val responseBody =
                        error.networkResponse?.data?.let {
                            String(it)
                        }

                    println("LOGIN STATUS = $statusCode")
                    println("LOGIN BODY = $responseBody")

                    val pesan =
                        if (statusCode == 400 || statusCode == 401) {
                            "Email atau password salah"
                        } else if (statusCode == 500) {
                            "Server sedang bermasalah"
                        } else {
                            "Gagal terhubung ke server"
                        }

                    Toast.makeText(
                        this,
                        pesan,
                        Toast.LENGTH_SHORT
                    ).show()

                    error.printStackTrace()
                }
            )

        Volley.newRequestQueue(this)
            .add(request)
    }
}