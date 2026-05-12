package com.example.eventflow.activities

import android.content.Intent
import android.os.Bundle
import android.widget.LinearLayout
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.example.eventflow.Event
import com.example.eventflow.FirebaseHelper
import com.example.eventflow.R
import com.google.firebase.database.*

class ToDoListActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_todo_list)

        val container = findViewById<LinearLayout>(R.id.eventsContainer)

        // 🔥 USER-SPECIFIC FIREBASE REF
        val ref = FirebaseHelper.getEventsRef()

        ref.addValueEventListener(object : ValueEventListener {

            override fun onDataChange(snapshot: DataSnapshot) {

                container.removeAllViews()

                for (eventSnap in snapshot.children) {

                    val event = eventSnap.getValue(Event::class.java)
                    val eventId = eventSnap.key // 🔥 IMPORTANT

                    if (event != null && eventId != null) {

                        val card = layoutInflater.inflate(
                            R.layout.item_event_card,
                            container,
                            false
                        )

                        val title = card.findViewById<TextView>(R.id.tvTitle)
                        val details = card.findViewById<TextView>(R.id.tvDetails)

                        title.text = event.name
                        details.text = "${event.date} • ${event.guests} Guests"

                        card.setOnClickListener {
                            val intent = Intent(this@ToDoListActivity, ChecklistActivity::class.java)

                            // 🔥 PASS EVERYTHING + EVENT ID
                            intent.putExtra("EVENT_ID", eventId)
                            intent.putExtra("EVENT_NAME", event.name)
                            intent.putExtra("EVENT_TYPE", event.type)
                            intent.putExtra("EVENT_GUESTS", event.guests)
                            intent.putExtra("EVENT_BUDGET", event.budget)

                            startActivity(intent)
                        }

                        container.addView(card)
                    }
                }
            }

            override fun onCancelled(error: DatabaseError) {
                error.toException().printStackTrace()
            }
        })

        // 🔥 Bottom Navigation
        val navHome = findViewById<LinearLayout>(R.id.navHome)
        val navEvents = findViewById<LinearLayout>(R.id.navEvents)
        val navProfile = findViewById<LinearLayout>(R.id.navProfile)

        navHome.setOnClickListener {
            startActivity(Intent(this, HomeActivity::class.java))
        }

        navEvents.setOnClickListener {
            // Already here
        }

        navProfile.setOnClickListener {
            startActivity(Intent(this, ProfileActivity::class.java))
        }
    }
}