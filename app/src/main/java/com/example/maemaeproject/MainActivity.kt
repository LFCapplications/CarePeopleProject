package com.example.maemaeproject

import android.os.Bundle
import android.util.Log
import android.view.View
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.cardview.widget.CardView
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.welcome_screen)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main_register)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val btn_house = findViewById<CardView>(R.id.btnRegistrarIdoso)
        val btnHelp = findViewById<CardView>(R.id.btnHelp)
        val cardTutorialBalloon = findViewById<CardView>(R.id.cardTutorialBalloon)
        val btnCloseTutorial = findViewById<TextView>(R.id.btnCloseTutorial)
        val btnGotIt = findViewById<TextView>(R.id.btnGotIt)

        btn_house?.setOnClickListener {
            Log.d("AppNav", "Register a new oldpeople process initialized")
            setContentView(R.layout.home_screen)
        }

        btnHelp?.setOnClickListener {
            if (cardTutorialBalloon?.visibility == View.VISIBLE) {
                cardTutorialBalloon.visibility = View.GONE
            } else {
                cardTutorialBalloon?.visibility = View.VISIBLE
            }
        }

        btnCloseTutorial?.setOnClickListener {
            cardTutorialBalloon?.visibility = View.GONE
        }

        btnGotIt?.setOnClickListener {
            cardTutorialBalloon?.visibility = View.GONE
        }
    }
}
