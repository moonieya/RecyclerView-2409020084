package com.coba.a2409020084

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class TokohAdapter(
    private val daftarTokoh: List<Tokoh>
) : RecyclerView.Adapter<TokohAdapter.TokohViewHolder>() {

    class TokohViewHolder(itemView: View) :
        RecyclerView.ViewHolder(itemView) {

        val imgTokoh: ImageView =
            itemView.findViewById(R.id.imgTokoh)

        val txtNama: TextView =
            itemView.findViewById(R.id.txtNama)

        val txtDeskripsi: TextView =
            itemView.findViewById(R.id.txtDeskripsi)
    }

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): TokohViewHolder {

        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_tokoh, parent, false)

        return TokohViewHolder(view)
    }

    override fun onBindViewHolder(
        holder: TokohViewHolder,
        position: Int
    ) {

        val tokoh = daftarTokoh[position]

        holder.imgTokoh.setImageResource(tokoh.gambar)
        holder.txtNama.text = tokoh.nama
        holder.txtDeskripsi.text = tokoh.deskripsi
    }

    override fun getItemCount(): Int {
        return daftarTokoh.size
    }
}