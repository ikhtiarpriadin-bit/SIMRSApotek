package com.example.simrsapotek

import android.content.Intent
import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.android.volley.Request
import com.android.volley.toolbox.JsonObjectRequest
import com.android.volley.toolbox.Volley
import com.google.android.material.bottomnavigation.BottomNavigationView

class RiwayatActivity : AppCompatActivity() {

    private lateinit var recyclerRiwayat: RecyclerView
    private lateinit var adapter: RiwayatAdapter

    private val listRiwayat = mutableListOf<Riwayat>()
    private val listRiwayatFull = mutableListOf<Riwayat>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_riwayat)

        recyclerRiwayat = findViewById(R.id.recyclerRiwayat)
        recyclerRiwayat.layoutManager = LinearLayoutManager(this)

        adapter = RiwayatAdapter(listRiwayat)
        recyclerRiwayat.adapter = adapter

        val edtSearch =
            findViewById<EditText>(
                R.id.edtSearchRiwayat
            )

        edtSearch.addTextChangedListener(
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
                    filterRiwayat(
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
            R.id.menu_riwayat

        bottomNav.setOnItemSelectedListener { item ->

            when (item.itemId) {

                R.id.menu_antrean -> {
                    startActivity(
                        Intent(
                            this,
                            AntreanActivity::class.java
                        )
                    )

                    overridePendingTransition(
                        android.R.anim.fade_in,
                        android.R.anim.fade_out
                    )

                    finish()

                    true
                }

                R.id.menu_riwayat -> {
                    true
                }

                R.id.menu_logout -> {
                    tampilkanDialogLogout()
                    true
                }

                else -> false
            }
        }

        getDataRiwayat()
    }

    private fun getDataRiwayat() {
        val url =
            "https://farmasi4d06.vps-poliban.my.id/backend/api/log.php"

        val request =
            JsonObjectRequest(
                Request.Method.GET,
                url,
                null,
                { response ->

                    listRiwayat.clear()
                    listRiwayatFull.clear()

                    val dataArray =
                        response.getJSONArray("data")

                    for (i in 0 until dataArray.length()) {

                        val obj =
                            dataArray.getJSONObject(i)

                        val riwayat =
                            Riwayat(
                                obj.getString("id_log"),
                                obj.getString("id_pendaftaran"),
                                obj.getString("nama_pasien"),
                                obj.optString("nama_poli", "Poli -"),
                                obj.getString("obat_diberikan"),
                                obj.getString("jumlah"),
                                obj.getString("waktu_penyerahan")
                            )

                        listRiwayat.add(riwayat)
                        listRiwayatFull.add(riwayat)
                    }

                    adapter.notifyDataSetChanged()
                },
                { error ->

                    Toast.makeText(
                        this,
                        "Gagal memuat riwayat",
                        Toast.LENGTH_SHORT
                    ).show()

                    error.printStackTrace()
                }
            )

        Volley.newRequestQueue(this)
            .add(request)
    }

    private fun filterRiwayat(
        keyword: String
    ) {

        listRiwayat.clear()

        if (keyword.isEmpty()) {

            listRiwayat.addAll(
                listRiwayatFull
            )

        } else {

            val hasil =
                listRiwayatFull.filter {

                    it.namaPasien.contains(
                        keyword,
                        ignoreCase = true
                    )

                            ||

                            it.idPendaftaran.contains(
                                keyword,
                                ignoreCase = true
                            )

                            ||

                            it.obatDiberikan.contains(
                                keyword,
                                ignoreCase = true
                            )
                }

            listRiwayat.addAll(
                hasil
            )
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
            AlertDialog.Builder(this)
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
