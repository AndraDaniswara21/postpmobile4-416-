package com.example.datakewarganegaraan

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class WargaAdapter(private var listWarga: MutableList<Warga>) :
    RecyclerView.Adapter<WargaAdapter.WargaViewHolder>() {

    inner class WargaViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val tvNama: TextView = itemView.findViewById(R.id.tvNama)
        val tvNik: TextView = itemView.findViewById(R.id.tvNik)
        val tvAlamat: TextView = itemView.findViewById(R.id.tvAlamat)
        val tvGender: TextView = itemView.findViewById(R.id.tvGender)
        val tvStatus: TextView = itemView.findViewById(R.id.tvStatus)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): WargaViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_warga, parent, false)
        return WargaViewHolder(view)
    }

    override fun onBindViewHolder(holder: WargaViewHolder, position: Int) {
        val warga = listWarga[position]

        holder.tvNama.text = warga.nama
        holder.tvNik.text = "NIK: ${warga.nik}"

        val alamatLengkap = buildString {
            if (warga.desa.isNotEmpty()) append("${warga.desa}, ")
            if (warga.kecamatan.isNotEmpty()) append("Kec. ${warga.kecamatan}, ")
            if (warga.kabupaten.isNotEmpty()) append(warga.kabupaten)
            if (warga.rt.isNotEmpty() || warga.rw.isNotEmpty()) {
                append(" (RT ${warga.rt}/RW ${warga.rw})")
            }
        }
        holder.tvAlamat.text = if (alamatLengkap.isNotEmpty()) alamatLengkap else "Alamat tidak lengkap"

        holder.tvGender.text = warga.gender
        holder.tvStatus.text = warga.status
    }

    override fun getItemCount(): Int = listWarga.size

    fun updateData(newList: List<Warga>) {
        listWarga.clear()
        listWarga.addAll(newList)
        notifyDataSetChanged()
    }
}