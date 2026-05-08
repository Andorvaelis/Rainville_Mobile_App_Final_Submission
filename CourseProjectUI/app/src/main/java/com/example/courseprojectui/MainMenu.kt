package com.example.courseprojectui

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainMenu : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main_menu)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val txtWelcomeMsg = findViewById<TextView>(R.id.txtWelcomeMsg)
        val username = intent.getStringExtra("username")
        txtWelcomeMsg.text = "Welcome, $username"

        val btnSubmit = findViewById<Button>(R.id.btnSubmit)
        btnSubmit.setOnClickListener {
            startActivity(Intent(this, SubmitRequests::class.java))
        }
        val btnViewReqs = findViewById<Button>(R.id.btnViewReqs)
        btnViewReqs.setOnClickListener {
            startActivity(Intent(this, ViewRequests::class.java))
        }
        val btnMainMenu = findViewById<Button>(R.id.btnMainMenu)
        btnMainMenu.setOnClickListener {
            startActivity(Intent(this, MainActivity::class.java))
        }
    }
}