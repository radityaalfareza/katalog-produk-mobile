package com.example.katalogproduk

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class ProdukAdapter(val listProduk: List<Produk>) :
    RecyclerView.Adapter<ProdukAdapter.ProdukViewHolder>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ProdukViewHolder {
        val layout: View = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_produk, parent, false)
        return ProdukViewHolder(layout)
    }

    override fun onBindViewHolder(holder: ProdukViewHolder, position: Int) {
        val produk: Produk = listProduk[position]

        holder.textViewNama.text = produk.name
        holder.textViewDesc.text = produk.desc
        holder.textViewHarga.text = "Rp ${produk.harga}"
        holder.textViewKategori.text = produk.kategori.toString()
        holder.imageViewProduk.setImageResource(produk.gambarResId)
    }


    override fun getItemCount(): Int = listProduk.size


    class ProdukViewHolder(val view: View) : RecyclerView.ViewHolder(view) {

        val imageViewProduk: ImageView = itemView.findViewById(R.id.imageViewProduk)
        val textViewNama: TextView = view.findViewById(R.id.textViewNama)
        val textViewHarga: TextView = view.findViewById(R.id.textViewHarga)
        val textViewKategori: TextView = view.findViewById(R.id.textViewKategori)
        val textViewDesc: TextView = view.findViewById(R.id.textViewDesc)
    }
}
