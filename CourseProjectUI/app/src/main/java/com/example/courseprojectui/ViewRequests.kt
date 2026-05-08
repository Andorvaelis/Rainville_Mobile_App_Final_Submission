package com.example.courseprojectui

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import android.content.Intent
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class ViewRequests : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_view_requests)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val txtRequest1 = findViewById<TextView>(R.id.txtRequest1)
        val txtRequest2 = findViewById<TextView>(R.id.txtRequest2)
        val txtRequest3 = findViewById<TextView>(R.id.txtRequest3)
        val btnMainMenu = findViewById<Button>(R.id.btnMainMenu)
        val requestViews = listOf(txtRequest1, txtRequest2, txtRequest3)

        for (i in requestViews.indices) {
            if (i < RequestStorage.requests.size) {
                val request = RequestStorage.requests[i]

                requestViews[i].text = "Title: ${request.title}\nLocation: ${request.location}\nPriority: ${request.priority}\nStatus: ${request.status}"

                requestViews[i].setOnClickListener {
                    openRequest(
                        request.title,
                        request.location,
                        request.description,
                        request.priority,
                        request.status
                    )
                }
            } else {
                requestViews[i].text = ""
                requestViews[i].setOnClickListener(null)
            }
        }

        txtRequest1.setOnClickListener {
            openRequest("Leaking Sink", "Room 101", "Sink is leaking under the cabinet.", "High", "Open")
        }

        txtRequest2.setOnClickListener {
            openRequest("Broken Light", "Hallway", "Light fixture needs replacement.", "Medium", "In Progress")
        }

        txtRequest3.setOnClickListener {
            openRequest("AC Issue", "Office", "Room is not cooling properly.", "High", "Open")
        }

        btnMainMenu.setOnClickListener {
            startActivity(Intent(this, MainMenu::class.java))
        }
    }

    fun openRequest(
        string: String,
        string2: String,
        string3: String,
        string4: String,
        string5: String
    ) {
    }
}