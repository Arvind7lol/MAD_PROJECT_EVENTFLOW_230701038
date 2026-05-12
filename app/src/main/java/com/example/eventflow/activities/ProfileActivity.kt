package com.example.eventflow.activities

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.LinearLayout
import androidx.appcompat.app.AppCompatActivity
import com.example.eventflow.R
import com.google.firebase.auth.FirebaseAuth

class ProfileActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_profile)

        // 🔹 Bottom Navigation
        val navHome = findViewById<LinearLayout>(R.id.navHome)
        val navEvents = findViewById<LinearLayout>(R.id.navEvents)
        val navProfile = findViewById<LinearLayout>(R.id.navProfile)

        // 🔹 Logout Button
        val btnLogout = findViewById<Button>(R.id.btnLogout)

        // 🔥 LOGOUT LOGIC
        btnLogout.setOnClickListener {

            FirebaseAuth.getInstance().signOut()

            val intent = Intent(this, LoginActivity::class.java)
            intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
            startActivity(intent)
            finish()
        }

        // Go to Home
        navHome.setOnClickListener {
            startActivity(Intent(this, HomeActivity::class.java))
        }

        // Go to Events
        navEvents.setOnClickListener {
            startActivity(Intent(this, ToDoListActivity::class.java))
        }

        // Already on Profile
        navProfile.setOnClickListener {
            // do nothing
        }
    }
}