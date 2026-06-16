package com.example.simrsapotek

import android.os.Bundle
import android.widget.EditText
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.android.volley.Request
import com.android.volley.toolbox.JsonObjectRequest
import com.android.volley.toolbox.Volley
import org.json.JSONObject

class EditObatActivity : AppCompatActivity() {

    private lateinit var edtNamaObat: EditText
    private lateinit var edtStok: EditText
    private lateinit var edtHarga: EditText
    private lateinit var btnSimpan: LinearLayout
    private lateinit var btnBatal: LinearLayout
    private lateinit var btnHapus: LinearLayout
    private lateinit var btnBack: ImageView

    private var idObat: String = ""

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_edit_obat)

        edtNamaObat = findViewById(R.id.edtNamaObat)
        edtStok = findViewById(R.id.edtStok)
        edtHarga = findViewById(R.id.edtHarga)
        btnSimpan = findViewById(R.id.btnSimpan)
        btnBatal = findViewById(R.id.btnBatal)
        btnHapus = findViewById(R.id.btnHapus)
        btnBack = findViewById(R.id.btnBack)

        idObat = intent.getStringExtra("id_obat") ?: ""

        val nama = intent.getStringExtra("nama_obat") ?: ""
        val stok = intent.getStringExtra("stok") ?: ""
        val harga = intent.getStringExtra("harga_jual") ?: ""

        edtNamaObat.setText(nama)

        edtStok.setText(
            stok.replace("Stok: ", "")
        )

        val hargaBersih =
            harga
                .replace("Rp", "")
                .replace(" ", "")
                .replace(".", "")
                .replace(",00", "")
                .replace(".00", "")
                .trim()

        edtHarga.setText(hargaBersih)

        btnBack.setOnClickListener {
            finish()
        }

        btnBatal.setOnClickListener {
            finish()
        }

        btnSimpan.setOnClickListener {
            val namaBaru = edtNamaObat.text.toString().trim()
            val stokBaru = edtStok.text.toString().trim()
            val hargaBaru = edtHarga.text.toString().trim()

            if (namaBaru.isEmpty() || stokBaru.isEmpty() || hargaBaru.isEmpty()) {
                Toast.makeText(
                    this,
                    "Semua data wajib diisi",
                    Toast.LENGTH_SHORT
                ).show()
            } else {
                updateObat(
                    idObat,
                    namaBaru,
                    stokBaru,
                    hargaBaru
                )
            }
        }

        btnHapus.setOnClickListener {
            tampilkanDialogHapus()
        }
    }

    private fun tampilkanDialogHapus() {
        val dialogView = layoutInflater.inflate(
            R.layout.dialog_hapus_obat,
            null
        )

        val dialog = android.app.AlertDialog.Builder(this)
            .setView(dialogView)
            .create()

        dialog.window?.setBackgroundDrawableResource(
            android.R.color.transparent
        )

        val txtNamaObatDialog =
            dialogView.findViewById<TextView>(
                R.id.txtNamaObatDialog
            )

        val btnBatalDialog =
            dialogView.findViewById<TextView>(
                R.id.btnBatalDialog
            )

        val btnHapusDialog =
            dialogView.findViewById<TextView>(
                R.id.btnHapusDialog
            )

        txtNamaObatDialog.text =
            edtNamaObat.text.toString()

        btnBatalDialog.setOnClickListener {
            dialog.dismiss()
        }

        btnHapusDialog.setOnClickListener {
            dialog.dismiss()
            hapusObat(idObat)
        }

        dialog.show()
    }

    private fun updateObat(
        id: String,
        nama: String,
        stok: String,
        harga: String
    ) {
        val url = "https://farmasi4d06.vps-poliban.my.id/backend/api/api_obat"

        val jsonBody = JSONObject()
        jsonBody.put("id_obat", id)
        jsonBody.put("nama_obat", nama)
        jsonBody.put("stok", stok)
        jsonBody.put("harga_jual", harga)

        val request = JsonObjectRequest(
            Request.Method.PUT,
            url,
            jsonBody,
            { response ->
                Toast.makeText(
                    this,
                    "Data obat berhasil diperbarui",
                    Toast.LENGTH_SHORT
                ).show()

                finish()
            },
            { error ->
                val statusCode = error.networkResponse?.statusCode

                Toast.makeText(
                    this,
                    "Gagal update. Status: $statusCode",
                    Toast.LENGTH_LONG
                ).show()

                error.printStackTrace()
            }
        )

        Volley.newRequestQueue(this).add(request)
    }

    private fun hapusObat(id: String) {
        val url = "https://farmasi4d06.vps-poliban.my.id/backend/api/api_obat?id_obat=$id"

        val request = JsonObjectRequest(
            Request.Method.DELETE,
            url,
            null,
            { response ->
                Toast.makeText(
                    this,
                    "Data obat berhasil dihapus",
                    Toast.LENGTH_SHORT
                ).show()

                finish()
            },
            { error ->
                val statusCode = error.networkResponse?.statusCode

                Toast.makeText(
                    this,
                    "Gagal hapus. Status: $statusCode",
                    Toast.LENGTH_LONG
                ).show()

                error.printStackTrace()
            }
        )

        Volley.newRequestQueue(this).add(request)
    }
}