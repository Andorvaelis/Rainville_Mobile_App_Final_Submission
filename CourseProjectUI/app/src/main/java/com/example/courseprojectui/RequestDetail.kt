package com.example.courseprojectui

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class RequestDetail : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_request_detail)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val txtDetailTitle = findViewById<TextView>(R.id.txtDetailTitle)
        val txtDetailStatus = findViewById<TextView>(R.id.txtDetailStatus)
        val txtDetailPriority = findViewById<TextView>(R.id.txtDetailPriority)
        val txtDetailDescription = findViewById<TextView>(R.id.txtDetailDescription)
        val btnMainMenu = findViewById<Button>(R.id.btnMainMenu)
        val btnUpdateStatus = findViewById<Button>(R.id.btnUpdateStatus)

        val title = intent.getStringExtra("title") ?: "Maintenance Request"
        val location = intent.getStringExtra("location") ?: "No location"
        val description = intent.getStringExtra("description") ?: "No description"
        val priority = intent.getStringExtra("priority") ?: "Medium"

        var status = intent.getStringExtra("status") ?: "Open"

        txtDetailTitle.text = "Title: $title"
        txtDetailStatus.text = "Status: $status"
        txtDetailPriority.text = "Priority: $priority"
        txtDetailDescription.text = "Location: $location\n\nDescription: $description"

        btnUpdateStatus.setOnClickListener {
            status = when (status) {
                "Open" -> "In Progress"
                "In Progress" -> "Closed"
                else -> "Open"
            }

            txtDetailStatus.text = "Status: $status"
        }

        btnMainMenu.setOnClickListener {
            startActivity(Intent(this, MainMenu::class.java))
        }
    }
}