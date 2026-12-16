package com.example.tp04

import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.widget.Button
import android.widget.EditText
import androidx.appcompat.app.AppCompatActivity

class Tp09Activity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_tp09)

        val edit = findViewById<EditText>(R.id.editNom)
        findViewById<Button>(R.id.btnOuvrir).setOnClickListener {
            val nom = edit.text.toString().trim()
            if (nom.isEmpty()) {
                edit.error = getString(R.string.nom_obligatoire)
                edit.requestFocus()
                return@setOnClickListener
            }

            val intention = Intent(this, ProfilActivity::class.java)
            intention.putExtra(ProfilActivity.EXTRA_NOM, nom)
            startActivity(intention)
        }
    }

    override fun onStart() {
        super.onStart()
        Log.d("TP09", "onStart")
    }

    override fun onResume() {
        super.onResume()
        Log.d("TP09", "onResume")
    }

    override fun onPause() {
        super.onPause()
        Log.d("TP09", "onPause")
    }

    override fun onStop() {
        super.onStop()
        Log.d("TP09", "onStop")
    }
}
