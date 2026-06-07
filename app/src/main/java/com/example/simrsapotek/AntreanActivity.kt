package com.example.simrsapotek

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.android.volley.Request
import com.android.volley.toolbox.JsonArrayRequest
import com.android.volley.toolbox.Volley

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
    }

    private fun getDataAntrean() {
        val url = "https://farmasi4d06.vps-poliban.my.id/backend/api/get_pasien.php"

        val requestQueue = Volley.newRequestQueue(this)

        val request = JsonArrayRequest(
            Request.Method.GET,
            url,
            null,
            { response ->
                listAntrean.clear()

                for (i in 0 until response.length()) {
                    val jsonObject = response.getJSONObject(i)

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
                error.printStackTrace()
            }
        )

        requestQueue.add(request)
    }
}