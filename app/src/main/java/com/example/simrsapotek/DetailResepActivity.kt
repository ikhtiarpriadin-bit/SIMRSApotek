package com.example.simrsapotek

import com.android.volley.toolbox.JsonArrayRequest
import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.android.volley.DefaultRetryPolicy
import com.android.volley.Request
import com.android.volley.toolbox.JsonObjectRequest
import com.android.volley.toolbox.Volley
import org.json.JSONArray
import org.json.JSONObject

class DetailResepActivity : AppCompatActivity() {

    private lateinit var txtNoAntrian: TextView
    private lateinit var txtNamaPasien: TextView
    private lateinit var txtUnitPoli: TextView
    private lateinit var txtIdPendaftaran: TextView
    private lateinit var recyclerObatDetail: RecyclerView
    private lateinit var btnBack: ImageView
    private lateinit var btnSerahkan: Button

    private val listObat = mutableListOf<ObatResep>()
    private lateinit var adapter: ObatResepAdapter

    private var idPendaftaran = ""
    private var noAntrian = ""
    private var namaPasien = ""
    private var unitPoli = ""
    private var obatJson = "[]"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_detail_resep)

        txtNoAntrian = findViewById(R.id.txtNoAntrian)
        txtNamaPasien = findViewById(R.id.txtNamaPasien)
        txtUnitPoli = findViewById(R.id.txtUnitPoli)
        txtIdPendaftaran = findViewById(R.id.txtIdPendaftaran)
        recyclerObatDetail = findViewById(R.id.recyclerObatDetail)
        btnBack = findViewById(R.id.btnBack)
        btnSerahkan = findViewById(R.id.btnSerahkan)

        recyclerObatDetail.layoutManager =
            LinearLayoutManager(this)

        adapter = ObatResepAdapter(listObat)
        recyclerObatDetail.adapter = adapter

        idPendaftaran =
            intent.getStringExtra("id_pendaftaran") ?: ""

        noAntrian =
            intent.getStringExtra("no_antrian") ?: ""

        namaPasien =
            intent.getStringExtra("nama_pasien") ?: ""

        unitPoli =
            intent.getStringExtra("unit_poli") ?: ""

        obatJson =
            intent.getStringExtra("obat_json") ?: "[]"

        txtNoAntrian.text = noAntrian
        txtNamaPasien.text = namaPasien
        txtUnitPoli.text = unitPoli
        txtIdPendaftaran.text = idPendaftaran

        tampilkanObat(obatJson)
        ambilDetailResep()

        btnBack.setOnClickListener {
            finish()
        }

        btnSerahkan.setOnClickListener {
            tampilkanKonfirmasiSerahkan()
        }
    }

    private fun tampilkanObat(obatJson: String) {
        listObat.clear()

        val jsonArray =
            JSONArray(obatJson)

        for (i in 0 until jsonArray.length()) {
            val item =
                jsonArray.getJSONObject(i)

            val obat =
                ObatResep(
                    "",
                    item.getString("nama_obat"),
                    item.getInt("jumlah"),
                    ""
                )

            listObat.add(obat)
        }

        adapter.notifyDataSetChanged()
    }

    private fun ambilDetailResep() {
        val url =
            "https://farmasi4d06.vps-poliban.my.id/backend/api/detail.php"

        val request =
            JsonArrayRequest(
                Request.Method.GET,
                url,
                null,
                { response ->

                    val listDetail =
                        mutableListOf<JSONObject>()

                    for (i in 0 until response.length()) {
                        val obj =
                            response.getJSONObject(i)

                        if (obj.getString("id_pendaftaran") == idPendaftaran) {
                            listDetail.add(obj)
                        }
                    }

                    for (i in listObat.indices) {

                        if (i < listDetail.size) {

                            val detail =
                                listDetail[i]

                            val obatLama =
                                listObat[i]

                            listObat[i] =
                                ObatResep(
                                    detail.getString("id_obat"),
                                    obatLama.namaObat,
                                    obatLama.jumlah,
                                    detail.optString(
                                        "keterangan",
                                        ""
                                    )
                                )
                        }
                    }

                    adapter.notifyDataSetChanged()
                },
                { error ->
                    error.printStackTrace()
                }
            )

        Volley.newRequestQueue(this)
            .add(request)
    }

    private fun tampilkanKonfirmasiSerahkan() {
        val dialogView =
            layoutInflater.inflate(
                R.layout.dialog_serahkan,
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
                R.id.btnTidakSerahkan
            )

        val btnYa =
            dialogView.findViewById<TextView>(
                R.id.btnYaSerahkan
            )

        btnTidak.setOnClickListener {
            dialog.dismiss()
        }

        btnYa.setOnClickListener {
            dialog.dismiss()
            simpanLogPenyerahan()
        }

        dialog.show()
    }

    private fun simpanLogPenyerahan() {
        val url =
            "https://farmasi4d06.vps-poliban.my.id/backend/api/simpan_log"

        val dataObat =
            buatObatDiberikanDanJumlah(obatJson)

        val obatDiberikan =
            dataObat.first

        val jumlah =
            dataObat.second

        val body =
            JSONObject()

        body.put(
            "id_pendaftaran",
            idPendaftaran
        )

        body.put(
            "nama_pasien",
            namaPasien
        )

        body.put(
            "nama_poli",
            unitPoli
        )
        body.put(
            "obat_diberikan",
            obatDiberikan
        )

        body.put(
            "jumlah",
            jumlah
        )

        btnSerahkan.isEnabled = false
        btnSerahkan.text = "Memproses..."

        val request =
            JsonObjectRequest(
                Request.Method.POST,
                url,
                body,
                { response ->

                    val status =
                        response.optString("status")

                    val message =
                        response.optString(
                            "message",
                            "Obat berhasil diserahkan"
                        )

                    Toast.makeText(
                        this,
                        message,
                        Toast.LENGTH_SHORT
                    ).show()

                    if (status == "success") {

                        startActivity(
                            Intent(
                                this,
                                RiwayatActivity::class.java
                            )
                        )

                        finish()

                    } else {

                        btnSerahkan.isEnabled = true
                        btnSerahkan.text =
                            "Selesaikan & Serahkan Obat"
                    }
                },
                { error ->

                    val statusCode =
                        error.networkResponse?.statusCode

                    val responseBody =
                        error.networkResponse?.data?.let {
                            String(it)
                        }

                    println("STATUS = $statusCode")
                    println("BODY = $responseBody")

                    Toast.makeText(
                        this,
                        "Gagal menyimpan log: $statusCode",
                        Toast.LENGTH_LONG
                    ).show()

                    btnSerahkan.isEnabled = true
                    btnSerahkan.text =
                        "Selesaikan & Serahkan Obat"

                    error.printStackTrace()
                }
            )

        request.retryPolicy =
            DefaultRetryPolicy(
                60000,
                1,
                1.0f
            )

        Volley.newRequestQueue(this)
            .add(request)
    }

    private fun buatObatDiberikanDanJumlah(
        obatJson: String
    ): Pair<String, Int> {

        val jsonArray =
            JSONArray(obatJson)

        val listNamaObat =
            mutableListOf<String>()

        var totalJumlah = 0

        for (i in 0 until jsonArray.length()) {

            val item =
                jsonArray.getJSONObject(i)

            val namaObat =
                item.getString("nama_obat")

            val jumlah =
                item.getInt("jumlah")

            listNamaObat.add(
                "$namaObat ($jumlah)"
            )

            totalJumlah += jumlah
        }

        val obatDiberikan =
            listNamaObat.joinToString(", ")

        return Pair(
            obatDiberikan,
            totalJumlah
        )
    }
}