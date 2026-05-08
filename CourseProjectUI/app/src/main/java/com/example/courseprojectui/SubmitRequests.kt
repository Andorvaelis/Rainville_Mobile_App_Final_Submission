package com.example.courseprojectui

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Spinner
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class SubmitRequests : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_submit_requests)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val txtIssueTitle = findViewById<EditText>(R.id.txtIssueTitle)
        val txtIssueLocation = findViewById<EditText>(R.id.txtIssueLocation)
        val txtIssueDesc = findViewById<EditText>(R.id.txtIssueDesc)
        val spinnerPriority = findViewById<Spinner>(R.id.spinnerPriority)
        val btnSubmitNew = findViewById<Button>(R.id.btnSubmitNew)
        val btnMainMenu = findViewById<Button>(R.id.btnMainMenu)

        btnSubmitNew.setOnClickListener {
            val title = txtIssueTitle.text.toString()
            val location = txtIssueLocation.text.toString()
            val description = txtIssueDesc.text.toString()
            val priority = spinnerPriority.selectedItem.toString()

            if (title.isBlank() || location.isBlank() || description.isBlank()) {
                Toast.makeText(this, "Please complete all fields", Toast.LENGTH_SHORT).show()
            } else {
                val newRequest = MaintenanceRequest(
                    title = title,
                    location = location,
                    description = description,
                    priority = priority,
                    status = "Open"
                )

                RequestStorage.requests.add(newRequest)

                Toast.makeText(this, "Request submitted", Toast.LENGTH_SHORT).show()

                val intent = Intent(this, RequestDetail::class.java)
                intent.putExtra("title", title)
                intent.putExtra("location", location)
                intent.putExtra("description", description)
                intent.putExtra("priority", priority)
                intent.putExtra("status", "Open")
                startActivity(intent)
            }
        }

        btnMainMenu.setOnClickListener {
            startActivity(Intent(this, MainMenu::class.java))
        }
    }
}