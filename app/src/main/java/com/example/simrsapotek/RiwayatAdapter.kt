package com.example.simrsapotek

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class RiwayatAdapter(
    private val listRiwayat: List<Riwayat>
) : RecyclerView.Adapter<RiwayatAdapter.ViewHolder>() {

    class ViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val txtNo: TextView = itemView.findViewById(R.id.txtNo)
        val txtIdPendaftaran: TextView = itemView.findViewById(R.id.txtIdPendaftaran)
        val txtNamaPasien: TextView = itemView.findViewById(R.id.txtNamaPasien)
        val txtObat: TextView = itemView.findViewById(R.id.txtObat)
        val txtTotal: TextView = itemView.findViewById(R.id.txtTotal)
        val txtWaktu: TextView = itemView.findViewById(R.id.txtWaktu)
        val txtStatus: TextView = itemView.findViewById(R.id.txtStatus)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_riwayat, parent, false)

        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val riwayat = listRiwayat[position]

        holder.txtNo.text = (position + 1).toString()
        holder.txtIdPendaftaran.text = riwayat.idPendaftaran
        holder.txtNamaPasien.text = riwayat.namaPasien
        holder.txtObat.text = riwayat.obatDiberikan
        holder.txtTotal.text = "${riwayat.jumlah} pcs"
        holder.txtWaktu.text = riwayat.waktuPenyerahan
        holder.txtStatus.text = "Diserahkan"
    }

    override fun getItemCount(): Int {
        return listRiwayat.size
    }
}