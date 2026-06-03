package com.example.simrsapotek

import android.os.Bundle
import android.widget.EditText
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.android.volley.Request
import com.android.volley.toolbox.JsonObjectRequest
import com.android.volley.toolbox.Volley
import org.json.JSONObject
class TambahObatActivity : AppCompatActivity() {

    private lateinit var edtNamaObat: EditText
    private lateinit var edtStok: EditText
    private lateinit var edtHarga: EditText
    private lateinit var btnSimpan: LinearLayout
    private lateinit var btnBatal: LinearLayout
    private lateinit var btnBack: ImageView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_tambah_obat)

        edtNamaObat = findViewById(R.id.edtNamaObat)
        edtStok = findViewById(R.id.edtStok)
        edtHarga = findViewById(R.id.edtHarga)
        btnSimpan = findViewById(R.id.btnSimpan)
        btnBatal = findViewById(R.id.btnBatal)
        btnBack = findViewById(R.id.btnBack)

        btnBack.setOnClickListener {
            finish()
        }

        btnBatal.setOnClickListener {
            finish()
        }

        btnSimpan.setOnClickListener {
            val nama = edtNamaObat.text.toString().trim()
            val stok = edtStok.text.toString().trim()
            val harga = edtHarga.text.toString().trim()

            if (nama.isEmpty() || stok.isEmpty() || harga.isEmpty()) {
                Toast.makeText(
                    this,
                    "Semua data wajib diisi",
                    Toast.LENGTH_SHORT
                ).show()
            } else {
                tambahObat(nama, stok, harga)
            }
        }
    }

    private fun tambahObat(
        nama: String,
        stok: String,
        harga: String
    ) {

        val url = "https://farmasi4d06.vps-poliban.my.id/backend/api/api_obat"

        val jsonBody = JSONObject()

        jsonBody.put("nama_obat", nama)
        jsonBody.put("stok", stok)
        jsonBody.put("harga_jual", harga)

        val request = JsonObjectRequest(
            Request.Method.POST,
            url,
            jsonBody,

            { response ->

                println("CREATE RESPONSE = $response")

                Toast.makeText(
                    this,
                    "Data obat berhasil ditambahkan",
                    Toast.LENGTH_SHORT
                ).show()

                finish()
            },

            { error ->

                val statusCode =
                    error.networkResponse?.statusCode

                Toast.makeText(
                    this,
                    "Status: $statusCode",
                    Toast.LENGTH_LONG
                ).show()

                error.printStackTrace()
            }
        )

        Volley.newRequestQueue(this).add(request)
    }

}