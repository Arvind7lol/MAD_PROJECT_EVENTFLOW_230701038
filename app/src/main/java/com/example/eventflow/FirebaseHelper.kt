package com.example.eventflow

import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.database.DatabaseReference
import com.google.firebase.database.FirebaseDatabase

object FirebaseHelper {

    private val database = FirebaseDatabase.getInstance()

    fun getEventsRef(): DatabaseReference {
        val userId = FirebaseAuth.getInstance().currentUser?.uid
            ?: throw Exception("User not logged in")

        return database.getReference("users")
            .child(userId)
            .child("events")
    }
}