package com.example.simrsapotek

import android.content.Intent
import android.os.Bundle
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.android.volley.DefaultRetryPolicy
import com.android.volley.Request
import com.android.volley.toolbox.JsonArrayRequest
import com.android.volley.toolbox.Volley
import com.google.android.material.bottomnavigation.BottomNavigationView

class AntreanActivity : AppCompatActivity() {

    private lateinit var recyclerAntrean: RecyclerView
    private lateinit var adapter: AntreanAdapter
    private val listAntrean = mutableListOf<Antrean>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_antrean)

        recyclerAntrean = findViewById(R.id.recyclerAntrean)
        recyclerAntrean.layoutManager = LinearLayoutManager(this)

        adapter = AntreanAdapter(listAntrean)
        recyclerAntrean.adapter = adapter

        getDataAntrean()

        val bottomNav = findViewById<BottomNavigationView>(R.id.bottomNav)

        bottomNav.setOnItemSelectedListener { item ->
            when (item.itemId) {

                R.id.menu_antrean -> {
                    true
                }

                R.id.menu_riwayat -> {
                    Toast.makeText(
                        this,
                        "Riwayat belum tersedia",
                        Toast.LENGTH_SHORT
                    ).show()
                    true
                }

                R.id.menu_logout -> {
                    tampilkanDialogLogout()
                    true
                }

                else -> false
            }
        }

        bottomNav.selectedItemId = R.id.menu_antrean
    }

    private fun getDataAntrean() {
        val url =
            "https://farmasi4d06.vps-poliban.my.id/backend/api/get_pasien.php"

        val requestQueue =
            Volley.newRequestQueue(this)

        val request = JsonArrayRequest(
            Request.Method.GET,
            url,
            null,
            { response ->

                Toast.makeText(
                    this,
                    "Jumlah antrean: ${response.length()}",
                    Toast.LENGTH_SHORT
                ).show()

                listAntrean.clear()

                for (i in 0 until response.length()) {
                    val jsonObject =
                        response.getJSONObject(i)

                    val obatJson =
                        jsonObject.getJSONArray("obat").toString()

                    val antrean = Antrean(
                        jsonObject.getString("id_pendaftaran"),
                        jsonObject.getString("no_antrian"),
                        jsonObject.getString("nama_pasien"),
                        jsonObject.getString("unit_poli"),
                        jsonObject.getString("status_bayar"),
                        obatJson
                    )

                    listAntrean.add(antrean)
                }

                adapter.notifyDataSetChanged()
            },
            { error ->
                val statusCode =
                    error.networkResponse?.statusCode

                val body =
                    error.networkResponse?.data?.let {
                        String(it)
                    }

                Toast.makeText(
                    this,
                    "Error: ${error.javaClass.simpleName}",
                    Toast.LENGTH_LONG
                ).show()

                println("ANTREAN ERROR TYPE = ${error.javaClass.simpleName}")
                println("ANTREAN ERROR MESSAGE = ${error.message}")
                println("ANTREAN ERROR STATUS = $statusCode")
                println("ANTREAN ERROR BODY = $body")

                error.printStackTrace()
            }
        )

        request.retryPolicy = DefaultRetryPolicy(
            60000,
            1,
            1.0f
        )

        requestQueue.add(request)
    }

    private fun tampilkanDialogLogout() {
        val dialogView =
            layoutInflater.inflate(
                R.layout.dialog_logout,
                null
            )

        val dialog =
            android.app.AlertDialog.Builder(this)
                .setView(dialogView)
                .create()

        dialog.window?.setBackgroundDrawableResource(
            android.R.color.transparent
        )

        val btnTidak =
            dialogView.findViewById<TextView>(
                R.id.btnTidakLogout
            )

        val btnYa =
            dialogView.findViewById<TextView>(
                R.id.btnYaLogout
            )

        btnTidak.setOnClickListener {
            dialog.dismiss()
        }

        btnYa.setOnClickListener {
            dialog.dismiss()

            startActivity(
                Intent(
                    this,
                    LoginActivity::class.java
                )
            )

            finish()
        }

        dialog.show()
    }
}