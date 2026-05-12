package com.example.eventflow.activities

import android.content.Intent
import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import com.example.eventflow.FirebaseHelper
import com.example.eventflow.R
import com.google.firebase.database.*

class ChecklistActivity : AppCompatActivity() {

    private lateinit var progressBar: ProgressBar
    private lateinit var tvProgress: TextView
    private val tasks = mutableListOf<CheckBox>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_checklist)

        val eventId = intent.getStringExtra("EVENT_ID") ?: return

        progressBar = findViewById(R.id.progressBar)
        tvProgress = findViewById(R.id.tvProgress)

        val container = findViewById<LinearLayout>(R.id.checklistContainer)

        val ref = FirebaseHelper.getEventsRef()
            .child(eventId)
            .child("checklist")

        ref.addValueEventListener(object : ValueEventListener {

            override fun onDataChange(snapshot: DataSnapshot) {

                container.removeAllViews()
                tasks.clear()

                for (sectionSnap in snapshot.children) {

                    val sectionName = sectionSnap.key ?: continue

                    val taskList = mutableListOf<String>()

                    for (taskSnap in sectionSnap.children) {

                        val value = taskSnap.value

                        if (value is String) {
                            // OLD FORMAT
                            taskList.add("$value||false")
                        } else {
                            // NEW FORMAT
                            val taskText = taskSnap.child("text").getValue(String::class.java) ?: ""
                            val isDone = taskSnap.child("done").getValue(Boolean::class.java) ?: false
                            taskList.add("$taskText||$isDone")
                        }
                    }

                    // 🔹 Section Title
                    val sectionTitle = TextView(this@ChecklistActivity)
                    sectionTitle.text = sectionName
                    sectionTitle.textSize = 18f
                    sectionTitle.setTextColor(getColor(R.color.black))
                    sectionTitle.setPadding(0, 16, 0, 8)
                    container.addView(sectionTitle)

                    // 🔹 Tasks
                    taskList.forEach { task ->

                        val row = LinearLayout(this@ChecklistActivity)
                        row.orientation = LinearLayout.HORIZONTAL

                        val checkBox = CheckBox(this@ChecklistActivity)

                        val parts = task.split("||")
                        val text = parts[0]
                        val isDone = parts.getOrNull(1)?.toBoolean() ?: false

                        checkBox.text = text
                        checkBox.isChecked = isDone
                        checkBox.setTextColor(getColor(R.color.black))
                        checkBox.layoutParams =
                            LinearLayout.LayoutParams(0, LinearLayout.LayoutParams.WRAP_CONTENT, 1f)

                        // 🔥 FIXED CHECKBOX LOGIC
                        checkBox.setOnCheckedChangeListener { _, isChecked ->

                            updateProgress()

                            val updatedList = taskList.map {
                                val p = it.split("||")
                                val t = p[0]

                                if (t == text) {
                                    "$t||$isChecked"
                                } else {
                                    it
                                }
                            }

                            saveSection(ref, sectionName, updatedList)
                        }

                        // 🔥 EDIT TASK
                        checkBox.setOnLongClickListener {
                            val input = EditText(this@ChecklistActivity)
                            input.setText(text)

                            android.app.AlertDialog.Builder(this@ChecklistActivity)
                                .setTitle("Edit Task")
                                .setView(input)
                                .setPositiveButton("Save") { _, _ ->
                                    val updatedList = taskList.toMutableList()
                                    updatedList.remove(task)
                                    updatedList.add("${input.text.toString()}||false")
                                    saveSection(ref, sectionName, updatedList)
                                }
                                .setNegativeButton("Cancel", null)
                                .show()
                            true
                        }

                        // 🔥 DELETE TASK
                        val deleteBtn = TextView(this@ChecklistActivity)
                        deleteBtn.text = "❌"
                        deleteBtn.textSize = 18f
                        deleteBtn.setPadding(16, 0, 0, 0)

                        deleteBtn.setOnClickListener {
                            val updatedList = taskList.toMutableList()
                            updatedList.remove(task)
                            saveSection(ref, sectionName, updatedList)
                        }

                        row.addView(checkBox)
                        row.addView(deleteBtn)

                        tasks.add(checkBox)
                        container.addView(row)
                    }

                    // 🔥 ADD TASK
                    val addBtn = Button(this@ChecklistActivity)
                    addBtn.text = "+ Add Task to $sectionName"

                    addBtn.setOnClickListener {

                        val input = EditText(this@ChecklistActivity)

                        android.app.AlertDialog.Builder(this@ChecklistActivity)
                            .setTitle("Add Task")
                            .setView(input)
                            .setPositiveButton("Add") { _, _ ->
                                val newTask = input.text.toString()
                                if (newTask.isNotEmpty()) {
                                    val updatedList = taskList.toMutableList()
                                    updatedList.add("$newTask||false")
                                    saveSection(ref, sectionName, updatedList)
                                }
                            }
                            .setNegativeButton("Cancel", null)
                            .show()
                    }

                    container.addView(addBtn)
                }

                updateProgress()
            }

            override fun onCancelled(error: DatabaseError) {
                error.toException().printStackTrace()
            }
        })

        // 🔹 Navigation
        findViewById<LinearLayout>(R.id.navHome).setOnClickListener {
            startActivity(Intent(this, HomeActivity::class.java))
        }

        findViewById<LinearLayout>(R.id.navEvents).setOnClickListener {
            startActivity(Intent(this, ToDoListActivity::class.java))
        }

        findViewById<LinearLayout>(R.id.navProfile).setOnClickListener {
            startActivity(Intent(this, ProfileActivity::class.java))
        }
    }

    private fun saveSection(ref: DatabaseReference, section: String, list: List<String>) {
        ref.child(section).setValue(list)
    }

    private fun updateProgress() {
        val completed = tasks.count { it.isChecked }
        val total = tasks.size
        val percentage = if (total > 0) (completed * 100) / total else 0

        progressBar.progress = percentage
        tvProgress.text = "$completed of $total tasks completed"
    }
}