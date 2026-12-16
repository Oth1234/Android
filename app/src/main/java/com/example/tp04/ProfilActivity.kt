package com.example.tp04

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class ProfilActivity : AppCompatActivity() {
    companion object {
        const val EXTRA_NOM = "nom"
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_profil)

        val nom = intent.getStringExtra(EXTRA_NOM) ?: getString(R.string.etudiant)
        findViewById<TextView>(R.id.txtBienvenue).text = getString(R.string.bienvenue, nom)
        findViewById<Button>(R.id.btnRetour).setOnClickListener {
            finish()
        }
    }
}
