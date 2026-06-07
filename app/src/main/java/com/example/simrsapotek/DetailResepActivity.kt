package com.example.simrsapotek

import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import org.json.JSONArray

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

        recyclerObatDetail.layoutManager = LinearLayoutManager(this)
        adapter = ObatResepAdapter(listObat)
        recyclerObatDetail.adapter = adapter

        val idPendaftaran = intent.getStringExtra("id_pendaftaran") ?: ""
        val noAntrian = intent.getStringExtra("no_antrian") ?: ""
        val namaPasien = intent.getStringExtra("nama_pasien") ?: ""
        val unitPoli = intent.getStringExtra("unit_poli") ?: ""
        val obatJson = intent.getStringExtra("obat_json") ?: "[]"

        txtNoAntrian.text = noAntrian
        txtNamaPasien.text = namaPasien
        txtUnitPoli.text = unitPoli
        txtIdPendaftaran.text = idPendaftaran

        tampilkanObat(obatJson)

        btnBack.setOnClickListener {
            finish()
        }
    }

    private fun tampilkanObat(obatJson: String) {
        listObat.clear()

        val jsonArray = JSONArray(obatJson)

        for (i in 0 until jsonArray.length()) {
            val item = jsonArray.getJSONObject(i)

            val obat = ObatResep(
                item.getString("nama_obat"),
                item.getInt("jumlah")
            )

            listObat.add(obat)
        }

        adapter.notifyDataSetChanged()
    }
}