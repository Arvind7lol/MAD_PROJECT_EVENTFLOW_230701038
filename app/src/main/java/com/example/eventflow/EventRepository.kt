package com.example.eventflow

import android.content.Context
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken

object EventRepository {

    private val gson = Gson()
    private const val PREF_NAME = "EVENT_PREF"
    private const val KEY_EVENTS = "EVENT_LIST"

    var events = mutableListOf<Event>()

    // 🔹 Save events
    fun saveEvents(context: Context) {
        val prefs = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE)
        val editor = prefs.edit()

        val json = gson.toJson(events)
        editor.putString(KEY_EVENTS, json)

        editor.apply()
    }

    // 🔹 Load events
    fun loadEvents(context: Context) {
        val prefs = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE)

        val json = prefs.getString(KEY_EVENTS, null)

        if (json != null) {
            val type = object : TypeToken<MutableList<Event>>() {}.type
            events = gson.fromJson(json, type)
        }
    }
}