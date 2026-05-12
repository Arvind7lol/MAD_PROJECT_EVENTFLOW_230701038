package com.example.eventflow.activities

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.example.eventflow.EventPlanner
import com.example.eventflow.Event
import com.example.eventflow.R
import com.example.eventflow.FirebaseHelper

class EventSuggestionsActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_event_suggestions)

        // 🔹 Receive data
        val eventName = intent.getStringExtra("EVENT_NAME")
        val eventType = intent.getStringExtra("EVENT_TYPE")
        val eventDate = intent.getStringExtra("EVENT_DATE")
        val eventGuests = intent.getStringExtra("EVENT_GUESTS")
        val eventBudget = intent.getStringExtra("EVENT_BUDGET")

        val guestsInt = eventGuests?.toIntOrNull() ?: 0
        val budgetInt = eventBudget?.toIntOrNull() ?: 0

        // 🔹 UI
        val tvTitle = findViewById<TextView>(R.id.tvEventTitle)
        val tvDetails = findViewById<TextView>(R.id.tvEventDetails)
        val tvDate = findViewById<TextView>(R.id.tvEventDate)

        tvTitle.text = "${eventName ?: "Event"} 🎉"
        tvDetails.text = "$eventGuests Guests"
        tvDate.text = eventDate

        val activityContainer = findViewById<LinearLayout>(R.id.activityContainer)
        val timelineContainer = findViewById<LinearLayout>(R.id.timelineContainer)

        // 🔥 Smart Suggestions
        val activities = EventPlanner.getActivities(eventType ?: "", guestsInt, budgetInt)
        val timeline = EventPlanner.getTimeline(eventDate ?: "")

        // 🔹 Show activities
        activityContainer.removeAllViews()
        activities.forEach {
            val tv = TextView(this)
            tv.text = it
            tv.textSize = 16f
            tv.setTextColor(getColor(R.color.black))
            tv.setPadding(0, 8, 0, 8)
            activityContainer.addView(tv)
        }

        // 🔹 Show timeline
        timelineContainer.removeAllViews()
        timeline.forEach {
            val tv = TextView(this)
            tv.text = it
            tv.textSize = 15f
            tv.setTextColor(getColor(R.color.gray))
            tv.setPadding(0, 6, 0, 6)
            timelineContainer.addView(tv)
        }

        // 🔥 SAVE EVENT (WITH STRUCTURED CHECKLIST)
        val btnChecklist = findViewById<Button>(R.id.btnChecklist)

        btnChecklist.setOnClickListener {

            // 🔥 Get structured checklist (SECTION BASED)
            val checklistMap = HashMap(
                EventPlanner.getChecklist(
                    eventType ?: "",
                    guestsInt,
                    budgetInt
                )
            )

            val event = Event(
                name = eventName ?: "Event",
                date = eventDate ?: "",
                guests = eventGuests ?: "",
                type = eventType ?: "",
                budget = eventBudget ?: "0",
                checklist = checklistMap
            )

            val ref = FirebaseHelper.getEventsRef()
            val id = ref.push().key ?: return@setOnClickListener

            ref.child(id).setValue(event)
                .addOnSuccessListener {

                    // 🔥 Go to event list
                    val intent = Intent(this, ToDoListActivity::class.java)
                    startActivity(intent)
                }
                .addOnFailureListener {
                    it.printStackTrace()
                }
        }
    }
}