package com.example.tp04

import android.os.Bundle
import android.widget.Toast
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import androidx.appcompat.app.AppCompatActivity

class Tp11Activity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_tp11)

        val produits = listOf(
            Produit(1, getString(R.string.clavier), 150.0),
            Produit(2, getString(R.string.souris), 80.0),
            Produit(3, getString(R.string.ecran), 1200.0)
        )
        val recycler = findViewById<RecyclerView>(R.id.produitsView)
        recycler.layoutManager = LinearLayoutManager(this)
        recycler.adapter = ProduitAdapter(produits) { produit ->
            val message = getString(R.string.produit_selectionne, produit.nom, produit.prix)
            Toast.makeText(this, message, Toast.LENGTH_SHORT).show()
        }
    }
}
