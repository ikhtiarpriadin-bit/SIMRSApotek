package com.example.simrsapotek

import android.app.AlertDialog
import android.content.Intent
import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.view.View
import android.widget.Button
import android.widget.EditText
import android.widget.ProgressBar
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.android.volley.Request
import com.android.volley.toolbox.JsonArrayRequest
import com.android.volley.toolbox.Volley
import com.google.android.material.bottomnavigation.BottomNavigationView
import java.text.NumberFormat
import java.util.Locale

class ObatActivity : AppCompatActivity() {

    private lateinit var recyclerObat: RecyclerView
    private lateinit var progressBar: ProgressBar
    private lateinit var adapter: ObatAdapter

    private val listObat = mutableListOf<Obat>()
    private val listObatFull = mutableListOf<Obat>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_obat)

        recyclerObat = findViewById(R.id.recyclerObat)
        progressBar = findViewById(R.id.progressBar)

        val edtSearchObat =
            findViewById<EditText>(R.id.edtSearchObat)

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

        edtSearchObat.addTextChangedListener(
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
                    filterObat(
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
                R.id.bottomNavAdmin
            )

        bottomNav.selectedItemId =
            R.id.menu_obat

        bottomNav.setOnItemSelectedListener { item ->

            when (item.itemId) {

                R.id.menu_obat -> {
                    true
                }

                R.id.menu_logout -> {
                    tampilkanDialogLogout()
                    true
                }

                else -> false
            }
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
                listObatFull.clear()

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
                    listObatFull.add(obat)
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

    private fun filterObat(keyword: String) {
        listObat.clear()

        if (keyword.isEmpty()) {
            listObat.addAll(listObatFull)
        } else {
            val hasil =
                listObatFull.filter {
                    it.idObat.lowercase()
                        .contains(keyword.lowercase()) ||
                            it.namaObat.lowercase()
                                .contains(keyword.lowercase())
                }

            listObat.addAll(hasil)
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