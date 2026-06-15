package com.example.simrsapotek

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class RiwayatAdapter(
    private val listRiwayat: List<Riwayat>
) : RecyclerView.Adapter<RiwayatAdapter.ViewHolder>() {

    class ViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val txtNo: TextView = itemView.findViewById(R.id.txtNo)
        val txtNamaPasien: TextView = itemView.findViewById(R.id.txtNamaPasien)
        val txtPoli: TextView = itemView.findViewById(R.id.txtPoli)
        val txtRingkas: TextView = itemView.findViewById(R.id.txtRingkas)
        val txtStatus: TextView = itemView.findViewById(R.id.txtStatus)
        val btnExpand: ImageView = itemView.findViewById(R.id.btnExpand)
        val layoutDetail: LinearLayout = itemView.findViewById(R.id.layoutDetail)
        val txtIdPendaftaran: TextView = itemView.findViewById(R.id.txtIdPendaftaran)
        val txtObat: TextView = itemView.findViewById(R.id.txtObat)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_riwayat, parent, false)

        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val riwayat = listRiwayat[position]

        holder.txtNo.text = (position + 1).toString()
        holder.txtNamaPasien.text = riwayat.namaPasien
        holder.txtPoli.text = riwayat.unitPoli
        holder.txtRingkas.text = "${riwayat.jumlah} pcs • ${riwayat.waktuPenyerahan}"
        holder.txtStatus.text = "Obat\nDiserahkan"

        holder.txtIdPendaftaran.text = riwayat.idPendaftaran
        holder.txtObat.text = ubahObatJadiBullet(riwayat.obatDiberikan)

        holder.layoutDetail.visibility =
            if (riwayat.isExpanded) View.VISIBLE else View.GONE

        holder.btnExpand.rotation =
            if (riwayat.isExpanded) 180f else 0f

        holder.btnExpand.setOnClickListener {
            riwayat.isExpanded = !riwayat.isExpanded
            notifyItemChanged(position)
        }

        holder.itemView.setOnClickListener {
            riwayat.isExpanded = !riwayat.isExpanded
            notifyItemChanged(position)
        }
    }

    override fun getItemCount(): Int {
        return listRiwayat.size
    }

    private fun ubahObatJadiBullet(obat: String): String {
        return obat.split(",")
            .joinToString("\n") {
                "• ${it.trim()}"
            }
    }
}