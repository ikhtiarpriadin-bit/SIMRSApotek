package com.example.simrsapotek
import android.content.Intent
import android.graphics.Color
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageButton
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class AntreanAdapter(
    private val listAntrean: List<Antrean>
) : RecyclerView.Adapter<AntreanAdapter.ViewHolder>() {

    class ViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val txtIdPendaftaran: TextView = itemView.findViewById(R.id.txtIdPendaftaran)
        val txtNoAntrean: TextView = itemView.findViewById(R.id.txtNoAntrean)
        val txtNamaPasien: TextView = itemView.findViewById(R.id.txtNamaPasien)
        val txtUnitPoli: TextView = itemView.findViewById(R.id.txtUnitPoli)
        val txtStatusBayar: TextView = itemView.findViewById(R.id.txtStatusBayar)
        val btnAksi: ImageButton = itemView.findViewById(R.id.btnAksi)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_antrean, parent, false)

        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val antrean = listAntrean[position]

        holder.txtIdPendaftaran.text = antrean.idPendaftaran
        holder.txtNoAntrean.text = antrean.noAntrian
        holder.txtNamaPasien.text = antrean.namaPasien
        holder.txtUnitPoli.text = antrean.unitPoli

        val status = antrean.statusBayar.lowercase()

        if (status == "lunas") {
            holder.txtStatusBayar.text = "Lunas"
            holder.txtStatusBayar.setTextColor(Color.parseColor("#2E7D32"))
            holder.txtStatusBayar.setBackgroundResource(R.drawable.status_lunas)

            holder.btnAksi.setImageResource(R.drawable.check)
            holder.btnAksi.setBackgroundResource(R.drawable.button_primary)
            holder.btnAksi.isEnabled = true
            holder.btnAksi.setOnClickListener {

                val intent = Intent(
                    holder.itemView.context,
                    DetailResepActivity::class.java
                )

                intent.putExtra(
                    "id_pendaftaran",
                    antrean.idPendaftaran
                )

                intent.putExtra(
                    "no_antrian",
                    antrean.noAntrian
                )

                intent.putExtra(
                    "nama_pasien",
                    antrean.namaPasien
                )

                intent.putExtra(
                    "unit_poli",
                    antrean.unitPoli
                )

                intent.putExtra(
                    "obat_json",
                    antrean.obatJson
                )

                holder.itemView.context.startActivity(intent)
            }
        } else {
            holder.txtStatusBayar.text = "Belum\nLunas"
            holder.txtStatusBayar.setTextColor(Color.parseColor("#E53935"))
            holder.txtStatusBayar.setBackgroundResource(R.drawable.status_belum_lunas)

            holder.btnAksi.setImageResource(R.drawable.ic_lock)
            holder.btnAksi.setBackgroundResource(R.drawable.button_lock_gray)
            holder.btnAksi.isEnabled = false
        }
    }

    override fun getItemCount(): Int {
        return listAntrean.size
    }
}