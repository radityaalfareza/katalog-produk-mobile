package com.example.katalogproduk

import android.os.Bundle
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val textViewWelcomeMessage: TextView = findViewById(R.id.textViewWelcomeMessage)
        val email: String = intent.getStringExtra(LoginActivity.KEY_USERNAME) ?: ""
        textViewWelcomeMessage.text = "Hello, $email"

        val recyclerView = findViewById<RecyclerView>(R.id.recyclerView)
        recyclerView.layoutManager = LinearLayoutManager(this)

        val produkAdapter = ProdukAdapter(getProduk())
        recyclerView.adapter = produkAdapter
    }

    fun getProduk(): MutableList<Produk> {
        return mutableListOf(
            Produk(
                name = "Es Jeruk Segar",
                desc = "Minuman dingin dari perasan jeruk asli.",
                harga = "7.000",
                kategori = Kategori.Minuman,
                gambarResId = R.drawable.esjeruk
            ),
            Produk(
                name = "Es Teh Manis",
                desc = "Teh hitam pilihan disajikan dingin.",
                harga = "5.000",
                kategori = Kategori.Minuman,
                gambarResId = R.drawable.esteh
            ),
            Produk(
                name = "Mie Goreng Spesial",
                desc = "Mie yang digoreng dengan bumbu khas dan topping lengkap.",
                harga = "14.000",
                kategori = Kategori.Makanan,
                gambarResId = R.drawable.migor
            ),
            Produk(
                name = "Tempe Goreng",
                desc = "Tempe tradisional disajikan gosong.",
                harga = "14.000",
                kategori = Kategori.Makanan,
                gambarResId = R.drawable.tempe
            ),
            Produk(
                name = "Nasi Goreng Kampung",
                desc = "Nasi digoreng dengan bumbu tradisional dan telur mata sapi.",
                harga = "15.000",
                kategori = Kategori.Makanan,
                gambarResId = R.drawable.nasgor
            ),
            Produk(
                name = "Soda Gembira",
                desc = "Susu dicampur soda yang memberi kegembiraan.",
                harga = "18.000",
                kategori = Kategori.Minuman,
                gambarResId = R.drawable.sorgem
            ),
        )
    }
}