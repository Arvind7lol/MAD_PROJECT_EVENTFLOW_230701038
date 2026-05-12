package com.example.eventflow

import java.text.SimpleDateFormat
import java.util.*

object EventPlanner {

    fun getActivities(type: String, guests: Int, budget: Int): List<String> {

        val activities = mutableListOf<String>()

        when (type) {

            "Birthday" -> {
                activities.add("🎂 Cake Cutting")
                activities.add("🎮 Musical Chairs")
                activities.add("🎁 Gift Opening")

                if (guests >= 30) {
                    activities.add("🎧 DJ Party")
                    activities.add("🪩 Dance Floor")
                }

                if (budget > 2000) {
                    activities.add("📸 Photo Booth")
                    activities.add("🎈 Themed Decoration")
                }
            }

            "Wedding" -> {
                activities.add("💍 Wedding Ceremony")
                activities.add("🍽 Catering")
                activities.add("📸 Couple Photoshoot")

                if (budget >= 50000) {
                    activities.add("🎶 Live Music Band")
                    activities.add("✨ Grand Entry Show")
                }
            }

            "Party" -> {
                activities.add("🎵 Dance Floor")
                activities.add("🍹 Snacks & Drinks")
                activities.add("🎲 Party Games")

                if (guests >= 40) {
                    activities.add("🎧 DJ Setup")
                    activities.add("🎤 Karaoke")
                }
            }

            "Corporate" -> {
                activities.add("🎤 Presentation")
                activities.add("📊 Team Discussion")
                activities.add("🍽 Lunch")

                if (budget > 30000) {
                    activities.add("🎁 Gift Kits")
                    activities.add("🏆 Awards Session")
                }
            }
        }

        return activities
    }

    fun getChecklist(type: String, guests: Int, budget: Int): Map<String, List<String>> {

        val activities = getActivities(type, guests, budget)

        return when (type) {

            "Birthday" -> mapOf(
                "📅 Before Event" to listOf(
                    "Book venue",
                    "Order cake",
                    "Invite guests",
                    "Arrange decorations"
                ),
                "🎉 Event Day" to (
                        listOf(
                            "Setup venue",
                            "Welcome guests"
                        ) + activities
                        )
            )

            "Wedding" -> mapOf(
                "📅 Before Event" to listOf(
                    "Book hall",
                    "Arrange catering",
                    "Invite guests",
                    "Book photographer"
                ),
                "🎉 Event Day" to (
                        listOf(
                            "Setup stage",
                            "Welcome guests"
                        ) + activities
                        )
            )

            "Party" -> mapOf(
                "📅 Before Event" to listOf(
                    "Select venue",
                    "Arrange music",
                    "Invite friends",
                    "Order snacks"
                ),
                "🎉 Event Day" to (
                        listOf(
                            "Setup sound system",
                            "Welcome guests"
                        ) + activities
                        )
            )

            "Corporate" -> mapOf(
                "📅 Before Event" to listOf(
                    "Book conference hall",
                    "Prepare presentation",
                    "Send invites",
                    "Arrange catering"
                ),
                "🎉 Event Day" to (
                        listOf(
                            "Setup projector",
                            "Welcome attendees"
                        ) + activities
                        )
            )

            else -> mapOf(
                "Tasks" to listOf("Plan event")
            )
        }
    }

    // 🔥 ONLY THIS FUNCTION UPDATED
    fun getTimeline(eventDate: String): List<String> {

        val timeline = mutableListOf<String>()
        val format = SimpleDateFormat("d/M/yyyy", Locale.getDefault())

        try {
            val event = format.parse(eventDate)
            val today = Date()

            val diff = event.time - today.time
            val daysLeft = (diff / (1000 * 60 * 60 * 24)).toInt()

            when {
                daysLeft > 7 -> {
                    timeline.add("📅 7 Days Before - Book venue & finalize plan")
                    timeline.add("📅 3 Days Before - Confirm vendors & guests")
                    timeline.add("📅 1 Day Before - Setup preparations")
                }

                daysLeft in 3..7 -> {
                    timeline.add("📅 3 Days Before - Finalize arrangements")
                    timeline.add("📅 1 Day Before - Setup preparations")
                }

                daysLeft in 1..2 -> {
                    timeline.add("⚡ Urgent: Complete all arrangements today")
                }

                daysLeft == 0 -> {
                    timeline.add("🎉 Today is the event! Execute everything")
                }

                else -> {
                    timeline.add("⚠️ Event date already passed")
                }
            }

            timeline.add("🎉 Event Day - Execute event")

        } catch (e: Exception) {
            timeline.add("⚠️ Invalid date format")
        }

        return timeline
    }
}