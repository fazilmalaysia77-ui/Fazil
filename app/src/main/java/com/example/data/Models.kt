package com.example.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "wedding_events")
data class WeddingEvent(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val title: String,
    val description: String,
    val startTime: String,
    val endTime: String,
    val location: String,
    val dateString: String, // e.g. "2024-11-13"
    val category: String,  // "Ceremony", "Food", "Party", "Ritual", "Other"
    val isFavorite: Boolean = false,
    val isNotificationEnabled: Boolean = false,
    val timestamp: Long = System.currentTimeMillis()
)

@Entity(tableName = "guests")
data class Guest(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val name: String,
    val relationship: String, // "Bride's Family", "Groom's Family", "Friend"
    val rsvpStatus: String,   // "Attending", "Pending", "Declined"
    val tableNumber: String = ""
)

@Entity(tableName = "budget_items")
data class BudgetItem(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val category: String, // "Venue", "Catering", "Decor", "Attire", "Music", "Photo", "Other"
    val budgeted: Double,
    val spent: Double
)
