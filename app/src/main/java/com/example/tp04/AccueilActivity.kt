package com.example.tp04

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity

class AccueilActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_accueil)

        findViewById<Button>(R.id.btnTp04).setOnClickListener {
            startActivity(Intent(this, MainActivity::class.java))
        }

        findViewById<Button>(R.id.btnTp05).setOnClickListener {
            startActivity(Intent(this, Tp05Activity::class.java))
        }

        findViewById<Button>(R.id.btnTp08).setOnClickListener {
            startActivity(Intent(this, Tp08Activity::class.java))
        }

        findViewById<Button>(R.id.btnTp09).setOnClickListener {
            startActivity(Intent(this, Tp09Activity::class.java))
        }

        findViewById<Button>(R.id.btnTp10).setOnClickListener {
            startActivity(Intent(this, Tp10Activity::class.java))
        }

        findViewById<Button>(R.id.btnTp11).setOnClickListener {
            startActivity(Intent(this, Tp11Activity::class.java))
        }

        findViewById<Button>(R.id.btnTp12).setOnClickListener {
            startActivity(Intent(this, Tp12Activity::class.java))
        }

        findViewById<Button>(R.id.btnTp13).setOnClickListener {
            startActivity(Intent(this, Tp13Activity::class.java))
        }

        findViewById<Button>(R.id.btnTp14).setOnClickListener {
            startActivity(Intent(this, Tp14Activity::class.java))
        }
    }
}
