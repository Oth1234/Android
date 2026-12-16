package com.example.tp04

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import java.text.NumberFormat

data class Produit(val id: Int, val nom: String, val prix: Double)

class ProduitAdapter(
    private val produits: List<Produit>,
    private val onClick: (Produit) -> Unit
) : RecyclerView.Adapter<ProduitAdapter.ProduitHolder>() {
    private val formatPrix = NumberFormat.getNumberInstance().apply {
        isGroupingUsed = false
        maximumFractionDigits = 2
    }

    class ProduitHolder(view: View) : RecyclerView.ViewHolder(view) {
        val nom: TextView = view.findViewById(R.id.txtNom)
        val prix: TextView = view.findViewById(R.id.txtPrix)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ProduitHolder {
        val vue = LayoutInflater.from(parent.context).inflate(R.layout.item_produit, parent, false)
        return ProduitHolder(vue)
    }

    override fun onBindViewHolder(holder: ProduitHolder, position: Int) {
        val produit = produits[position]
        holder.nom.text = produit.nom
        holder.prix.text = holder.itemView.context.getString(R.string.prix_dh, formatPrix.format(produit.prix))
        holder.itemView.setOnClickListener { onClick(produit) }
    }

    override fun getItemCount() = produits.size
}
