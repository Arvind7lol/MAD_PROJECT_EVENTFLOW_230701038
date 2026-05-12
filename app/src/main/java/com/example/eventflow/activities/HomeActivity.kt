package com.example.eventflow.activities

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.LinearLayout
import androidx.appcompat.app.AppCompatActivity
import com.example.eventflow.R
import com.google.firebase.auth.FirebaseAuth

class HomeActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // 🔥 CHECK LOGIN FIRST
        if (FirebaseAuth.getInstance().currentUser == null) {
            startActivity(Intent(this, LoginActivity::class.java))
            finish()
            return
        }

        setContentView(R.layout.activity_home)

        // 🔹 Quick Action Buttons
        val btnCreateEvent = findViewById<Button>(R.id.btnCreateEvent)
        val btnSavedEvents = findViewById<Button>(R.id.btnSavedEvents)

        // Create New Event
        btnCreateEvent.setOnClickListener {
            startActivity(Intent(this, CreateEventActivity::class.java))
        }

        // My Saved Events
        btnSavedEvents.setOnClickListener {
            startActivity(Intent(this, ToDoListActivity::class.java))
        }

        // 🔹 Bottom Navigation
        val navHome = findViewById<LinearLayout>(R.id.navHome)
        val navEvents = findViewById<LinearLayout>(R.id.navEvents)
        val navProfile = findViewById<LinearLayout>(R.id.navProfile)

        // Already on Home
        navHome.setOnClickListener {
            // No action needed
        }

        // Go to Events
        navEvents.setOnClickListener {
            startActivity(Intent(this, ToDoListActivity::class.java))
        }

        // Go to Profile
        navProfile.setOnClickListener {
            startActivity(Intent(this, ProfileActivity::class.java))
        }
    }
}