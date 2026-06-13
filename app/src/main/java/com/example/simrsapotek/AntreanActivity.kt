package com.example.simrsapotek

import android.content.Intent
import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.widget.EditText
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
    private val listAntreanFull = mutableListOf<Antrean>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_antrean)

        recyclerAntrean = findViewById(R.id.recyclerAntrean)
        recyclerAntrean.layoutManager = LinearLayoutManager(this)

        adapter = AntreanAdapter(listAntrean)
        recyclerAntrean.adapter = adapter

        val edtSearchAntrean =
            findViewById<EditText>(
                R.id.edtSearchAntrean
            )

        edtSearchAntrean.addTextChangedListener(
            object : TextWatcher {

                override fun beforeTextChanged(
                    s: CharSequence?,
                    start: Int,
                    count: Int,
                    after: Int
                ) {
                }

                override fun onTextChanged(
                    s: CharSequence?,
                    start: Int,
                    before: Int,
                    count: Int
                ) {
                    filterAntrean(
                        s.toString()
                    )
                }

                override fun afterTextChanged(
                    s: Editable?
                ) {
                }
            }
        )

        val bottomNav =
            findViewById<BottomNavigationView>(
                R.id.bottomNav
            )

        bottomNav.selectedItemId =
            R.id.menu_antrean

        bottomNav.setOnItemSelectedListener { item ->
            when (item.itemId) {

                R.id.menu_antrean -> {
                    true
                }

                R.id.menu_riwayat -> {
                    startActivity(
                        Intent(
                            this,
                            RiwayatActivity::class.java
                        )
                    )

                    overridePendingTransition(
                        android.R.anim.fade_in,
                        android.R.anim.fade_out
                    )

                    finish()

                    true
                }

                R.id.menu_logout -> {
                    tampilkanDialogLogout()
                    true
                }

                else -> false
            }
        }

        getDataAntrean()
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

                listAntrean.clear()
                listAntreanFull.clear()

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
                    listAntreanFull.add(antrean)
                }

                adapter.notifyDataSetChanged()
            },
            { error ->
                Toast.makeText(
                    this,
                    "Error: ${error.javaClass.simpleName}",
                    Toast.LENGTH_LONG
                ).show()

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

    private fun filterAntrean(keyword: String) {
        listAntrean.clear()

        if (keyword.isEmpty()) {
            listAntrean.addAll(listAntreanFull)
        } else {
            val hasil =
                listAntreanFull.filter {
                    it.noAntrian.lowercase()
                        .contains(keyword.lowercase()) ||
                            it.namaPasien.lowercase()
                                .contains(keyword.lowercase()) ||
                            it.idPendaftaran.lowercase()
                                .contains(keyword.lowercase())
                }

            listAntrean.addAll(hasil)
        }

        adapter.notifyDataSetChanged()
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