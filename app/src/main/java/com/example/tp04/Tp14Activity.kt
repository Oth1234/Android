package com.example.tp04

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import java.io.IOException
import androidx.appcompat.app.AppCompatActivity

class Tp14Activity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_tp14)

        val prefs = getSharedPreferences("profil", MODE_PRIVATE)
        val nom = findViewById<EditText>(R.id.editNom)
        val note = findViewById<EditText>(R.id.editNote)
        val statut = findViewById<TextView>(R.id.txtStatut)
        val fichier = "note.txt"

        if (savedInstanceState == null) {
            nom.setText(prefs.getString("nom", ""))
            try {
                if (getFileStreamPath(fichier).exists()) {
                    note.setText(openFileInput(fichier).bufferedReader().use { it.readText() })
                }
            } catch (e: IOException) {
                statut.setText(R.string.erreur_lecture)
            }
        }

        findViewById<Button>(R.id.btnEnregistrer).setOnClickListener {
            try {
                openFileOutput(fichier, MODE_PRIVATE).bufferedWriter().use {
                    it.write(note.text.toString())
                }
                prefs.edit().putString("nom", nom.text.toString()).apply()
                statut.setText(R.string.enregistre)
            } catch (e: IOException) {
                statut.setText(R.string.erreur_ecriture)
            }
        }

        findViewById<Button>(R.id.btnEffacer).setOnClickListener {
            if (getFileStreamPath(fichier).exists() && !deleteFile(fichier)) {
                statut.setText(R.string.erreur_effacement)
                return@setOnClickListener
            }
            prefs.edit().remove("nom").apply()
            nom.text.clear()
            note.text.clear()
            statut.setText(R.string.efface)
        }
    }
}
