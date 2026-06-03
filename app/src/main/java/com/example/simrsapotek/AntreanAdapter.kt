package com.example.simrsapotek

import Antrean
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class AntreanAdapter(
    private val listAntrean: List<Antrean>
) : RecyclerView.Adapter<AntreanAdapter.ViewHolder>() {

    class ViewHolder(itemView: View)
        : RecyclerView.ViewHolder(itemView) {

        val txtNomor =
            itemView.findViewById<TextView>(R.id.txtNoAntrean)

        val txtResep =
            itemView.findViewById<TextView>(R.id.txtResep)

        val txtReg =
            itemView.findViewById<TextView>(R.id.txtPendaftaran)

        val txtWaktu =
            itemView.findViewById<TextView>(R.id.txtWaktu)
    }

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): ViewHolder {

        val view = LayoutInflater.from(parent.context)
            .inflate(
                R.layout.item_antrean,
                parent,
                false
            )

        return ViewHolder(view)
    }

    override fun onBindViewHolder(
        holder: ViewHolder,
        position: Int
    ) {

        val antrean = listAntrean[position]

        holder.txtNomor.text = antrean.noAntrean
        holder.txtResep.text = antrean.noResep
        holder.txtReg.text = antrean.reg
        holder.txtWaktu.text = antrean.waktu
    }

    override fun getItemCount(): Int {
        return listAntrean.size
    }
}