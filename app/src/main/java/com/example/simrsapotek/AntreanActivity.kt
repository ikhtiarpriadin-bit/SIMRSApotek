package com.example.simrsapotek

import Antrean
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class AntreanActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_antrean)

        val recycler =
            findViewById<RecyclerView>(
                R.id.recyclerAntrean
            )

        recycler.layoutManager =
            LinearLayoutManager(this)

        val data = listOf(
            Antrean("A-001", "R-001", "REG-007", "10:30"),
            Antrean("A-002", "R-002", "REG-002", "10:45"),
            Antrean("A-003", "R-003", "REG-010", "11:00")
        )

        recycler.adapter =
            AntreanAdapter(data)
    }
}