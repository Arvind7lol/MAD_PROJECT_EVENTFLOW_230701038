package com.example.eventflow


data class Event(
    val name: String = "",
    val date: String = "",
    val guests: String = "",
    val type: String = "",
    val budget: String = "",
    val checklist: Map<String, List<String>> = HashMap() // 🔥 FIXED
)