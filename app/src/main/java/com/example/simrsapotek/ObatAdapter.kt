package com.example.simrsapotek

import android.content.Intent
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageButton
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class ObatAdapter(
    private val listObat: List<Obat>
) : RecyclerView.Adapter<ObatAdapter.ObatViewHolder>() {

    class ObatViewHolder(itemView: View)
        : RecyclerView.ViewHolder(itemView) {

        val txtKode: TextView =
            itemView.findViewById(R.id.txtKode)

        val txtNama: TextView =
            itemView.findViewById(R.id.txtNama)

        val txtHarga: TextView =
            itemView.findViewById(R.id.txtHarga)

        val txtStok: TextView =
            itemView.findViewById(R.id.txtStok)

        val btnDetail: ImageButton =
            itemView.findViewById(R.id.btnDetail)
    }

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): ObatViewHolder {

        val view = LayoutInflater.from(parent.context)
            .inflate(
                R.layout.item_obat,
                parent,
                false
            )

        return ObatViewHolder(view)
    }

    override fun onBindViewHolder(
        holder: ObatViewHolder,
        position: Int
    ) {

        val obat = listObat[position]

        holder.txtKode.text = obat.idObat
        holder.txtNama.text = obat.namaObat
        holder.txtHarga.text = obat.hargaJual
        holder.txtStok.text = obat.stok

        holder.btnDetail.setOnClickListener {

            val context =
                holder.itemView.context

            val intent = Intent(
                context,
                EditObatActivity::class.java
            )

            intent.putExtra(
                "id_obat",
                obat.idObat
            )

            intent.putExtra(
                "nama_obat",
                obat.namaObat
            )

            intent.putExtra(
                "stok",
                obat.stok
            )

            intent.putExtra(
                "harga_jual",
                obat.hargaJual
            )

            context.startActivity(intent)
        }
    }

    override fun getItemCount(): Int {
        return listObat.size
    }
}