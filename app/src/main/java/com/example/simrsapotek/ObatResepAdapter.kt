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
        val txtNamaObat: TextView =
            itemView.findViewById(R.id.txtNamaObatDetail)

        val txtJumlahObat: TextView =
            itemView.findViewById(R.id.txtJumlahObatDetail)
    }

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): ViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_obat_detail, parent, false)

        return ViewHolder(view)
    }

    override fun onBindViewHolder(
        holder: ViewHolder,
        position: Int
    ) {
        val obat = listObat[position]

        holder.txtNamaObat.text = obat.namaObat
        holder.txtJumlahObat.text = "Jumlah: ${obat.jumlah}"
    }

    override fun getItemCount(): Int {
        return listObat.size
    }
}