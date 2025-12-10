package com.example.katalogproduk

import android.R


data class Produk(
    val name: String,
    val desc: String,
    val harga: String,
    val kategori: Kategori,
    val gambarResId: Int
)


enum class Kategori {
    Makanan,
    Minuman
}
