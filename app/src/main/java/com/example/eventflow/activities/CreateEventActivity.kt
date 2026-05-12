package com.example.eventflow.activities

import android.app.DatePickerDialog
import android.content.Intent   // ✅ ADD THIS
import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import com.example.eventflow.R
import java.util.*

class CreateEventActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_create_event)

        val spinner = findViewById<Spinner>(R.id.spinnerEventType)
        val dateField = findViewById<EditText>(R.id.etDate)

        val eventTypes = arrayOf(
            "Select Event Type",
            "Birthday",
            "Wedding",
            "Party",
            "Corporate",
        )

        val adapter = ArrayAdapter(
            this,
            R.layout.spinner_item,
            eventTypes
        )

        adapter.setDropDownViewResource(R.layout.spinner_dropdown_item)

        spinner.adapter = adapter

        dateField.setOnClickListener {
            val calendar = Calendar.getInstance()

            val datePicker = DatePickerDialog(
                this,
                { _, y, m, d ->
                    dateField.setText("$d/${m + 1}/$y")
                },
                calendar.get(Calendar.YEAR),
                calendar.get(Calendar.MONTH),
                calendar.get(Calendar.DAY_OF_MONTH)
            )

            datePicker.show()
        }

        val btn = findViewById<Button>(R.id.btnGenerate)

        btn.setOnClickListener {

            val eventName = findViewById<EditText>(R.id.etEventName).text.toString().trim()
            val eventType = spinner.selectedItem.toString()
            val date = dateField.text.toString().trim()
            val guests = findViewById<EditText>(R.id.etGuests).text.toString().trim()
            val budget = findViewById<EditText>(R.id.etBudget).text.toString().trim()

            // 🔴 VALIDATION (Toast only)
            if (eventName.isEmpty() || date.isEmpty() || guests.isEmpty()) {
                Toast.makeText(this, "Please fill all required fields", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            if (spinner.selectedItemPosition == 0) {
                Toast.makeText(this, "Please select event type", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            // ✅ Proceed
            val intent = Intent(this, EventSuggestionsActivity::class.java)

            intent.putExtra("EVENT_NAME", eventName)
            intent.putExtra("EVENT_TYPE", eventType)
            intent.putExtra("EVENT_DATE", date)
            intent.putExtra("EVENT_GUESTS", guests)
            intent.putExtra("EVENT_BUDGET", budget)

            startActivity(intent)
        }
    }
}