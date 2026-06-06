package com.example.simrsapotek

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.ProgressBar
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.android.volley.Request
import com.android.volley.toolbox.JsonArrayRequest
import com.android.volley.toolbox.Volley
import java.text.NumberFormat
import java.util.Locale

class ObatActivity : AppCompatActivity() {

    private lateinit var recyclerObat: RecyclerView
    private lateinit var progressBar: ProgressBar
    private lateinit var adapter: ObatAdapter
    private val listObat = mutableListOf<Obat>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_obat)

        recyclerObat = findViewById(R.id.recyclerObat)
        progressBar = findViewById(R.id.progressBar)

        recyclerObat.layoutManager =
            LinearLayoutManager(this)

        adapter = ObatAdapter(listObat)
        recyclerObat.adapter = adapter

        val btnTambah =
            findViewById<Button>(
                R.id.btnTambahObat
            )

        btnTambah.setOnClickListener {
            startActivity(
                Intent(
                    this,
                    TambahObatActivity::class.java
                )
            )
        }

        getDataObat()
    }

    override fun onResume() {
        super.onResume()
        getDataObat()
    }

    private fun getDataObat() {

        progressBar.visibility = View.VISIBLE

        val url =
            "https://farmasi4d06.vps-poliban.my.id/backend/api/api_obat"

        val requestQueue =
            Volley.newRequestQueue(this)

        val request = JsonArrayRequest(
            Request.Method.GET,
            url,
            null,

            { response ->

                listObat.clear()

                for (i in 0 until response.length()) {

                    val jsonObject =
                        response.getJSONObject(i)

                    val hargaAngka =
                        jsonObject.getString("harga_jual")
                            .toDouble()
                            .toInt()

                    val hargaFormat =
                        NumberFormat.getNumberInstance(
                            Locale("id", "ID")
                        ).format(hargaAngka)

                    val obat = Obat(
                        jsonObject.getString("id_obat"),
                        jsonObject.getString("nama_obat"),
                        "Rp $hargaFormat",
                        "Stok: ${jsonObject.getString("stok")}"
                    )

                    listObat.add(obat)
                }

                adapter.notifyDataSetChanged()
                progressBar.visibility = View.GONE
            },

            { error ->
                progressBar.visibility = View.GONE
                error.printStackTrace()
            }
        )

        requestQueue.add(request)
    }
}