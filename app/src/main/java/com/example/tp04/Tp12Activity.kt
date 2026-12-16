package com.example.tp04

import android.os.Bundle
import android.widget.Toast
import com.google.android.material.button.MaterialButton
import androidx.appcompat.app.AppCompatActivity

class Tp12Activity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_tp12)

        findViewById<MaterialButton>(R.id.btnModifier).setOnClickListener {
            Toast.makeText(this, R.string.modification_profil, Toast.LENGTH_SHORT).show()
        }
    }
}
