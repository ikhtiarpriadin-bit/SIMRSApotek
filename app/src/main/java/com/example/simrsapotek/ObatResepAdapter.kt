package com.example.simrsapotek

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class ObatResepAdapter(
    private val listObat: List<ObatResep>
) : RecyclerView.Adapter<ObatResepAdapter.ViewHolder>() {

    class ViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val txtIdObat: TextView =
            itemView.findViewById(R.id.txtIdObatDetail)

        val txtNamaObat: TextView =
            itemView.findViewById(R.id.txtNamaObatDetail)

        val txtJumlahObat: TextView =
            itemView.findViewById(R.id.txtJumlahObatDetail)

        val txtKeterangan: TextView =
            itemView.findViewById(R.id.txtKeteranganObatDetail)
    }

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): ViewHolder {
        val view =
            LayoutInflater.from(parent.context)
                .inflate(
                    R.layout.item_obat_detail,
                    parent,
                    false
                )

        return ViewHolder(view)
    }

    override fun onBindViewHolder(
        holder: ViewHolder,
        position: Int
    ) {
        val obat =
            listObat[position]

        holder.txtIdObat.text =
            if (obat.idObat.isNotEmpty()) {
                "ID Obat : ${obat.idObat}"
            } else {
                "ID Obat : -"
            }

        holder.txtNamaObat.text =
            obat.namaObat

        holder.txtJumlahObat.text =
            "Jumlah : ${obat.jumlah} pcs"

        holder.txtKeterangan.text =
            if (obat.keterangan.isNotEmpty()) {
                "Aturan Pakai : ${obat.keterangan}"
            } else {
                "Aturan Pakai : -"
            }
    }

    override fun getItemCount(): Int {
        return listObat.size
    }
}