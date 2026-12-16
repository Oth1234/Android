package com.example.tp04

import android.os.Bundle
import android.util.Patterns
import android.view.View
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.CheckBox
import android.widget.EditText
import android.widget.RadioButton
import android.widget.RadioGroup
import android.widget.Spinner
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity

class Tp08Activity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_tp08)

        val nom = findViewById<EditText>(R.id.editNom)
        val email = findViewById<EditText>(R.id.editEmail)
        val spinner = findViewById<Spinner>(R.id.spinnerFiliere)
        val modalite = findViewById<RadioGroup>(R.id.radioModalite)
        val conditions = findViewById<CheckBox>(R.id.checkConditions)

        val filieres = listOf("CI 1", "CI 2", "CI 3")
        val adapter = ArrayAdapter(this, android.R.layout.simple_spinner_item, filieres)
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        spinner.adapter = adapter

        findViewById<Button>(R.id.btnValider).setOnClickListener {
            val nomComplet = nom.text.toString().trim()
            val adresse = email.text.toString().trim()

            if (nomComplet.isBlank()) {
                nom.error = getString(R.string.nom_obligatoire)
                nom.requestFocus()
                return@setOnClickListener
            }
            if (!Patterns.EMAIL_ADDRESS.matcher(adresse).matches()) {
                email.error = getString(R.string.email_invalide)
                email.requestFocus()
                return@setOnClickListener
            }

            val choixId = modalite.checkedRadioButtonId
            if (choixId == View.NO_ID || !conditions.isChecked) {
                Toast.makeText(this, R.string.choix_obligatoires, Toast.LENGTH_LONG).show()
                return@setOnClickListener
            }

            val choix = findViewById<RadioButton>(choixId).text
            val recap = getString(
                R.string.recap_inscription, nomComplet, adresse, spinner.selectedItem, choix
            )
            AlertDialog.Builder(this)
                .setTitle(R.string.inscription_validee)
                .setMessage(recap)
                .setPositiveButton(android.R.string.ok, null)
                .show()
        }
    }
}
