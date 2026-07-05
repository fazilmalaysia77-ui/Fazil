package com.example.data

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.sqlite.db.SupportSQLiteDatabase
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

@Database(entities = [WeddingEvent::class, Guest::class, BudgetItem::class], version = 2, exportSchema = false)
abstract class AppDatabase : RoomDatabase() {
    abstract fun weddingEventDao(): WeddingEventDao
    abstract fun guestDao(): GuestDao
    abstract fun budgetItemDao(): BudgetItemDao

    companion object {
        @Volatile
        private var INSTANCE: AppDatabase? = null

        fun getDatabase(context: Context, scope: CoroutineScope): AppDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "vivah_sync_database"
                )
                .fallbackToDestructiveMigration()
                .addCallback(AppDatabaseCallback(scope))
                .build()
                INSTANCE = instance
                instance
            }
        }
    }

    private class AppDatabaseCallback(
        private val scope: CoroutineScope
    ) : RoomDatabase.Callback() {
        override fun onCreate(db: SupportSQLiteDatabase) {
            super.onCreate(db)
            INSTANCE?.let { database ->
                scope.launch(Dispatchers.IO) {
                    populateDatabase(database.weddingEventDao(), database.guestDao(), database.budgetItemDao())
                }
            }
        }

        suspend fun populateDatabase(
            eventDao: WeddingEventDao,
            guestDao: GuestDao,
            budgetDao: BudgetItemDao
        ) {
            // Initial Wedding Events
            val defaultEvents = listOf(
                WeddingEvent(
                    title = "Haldi Ceremony",
                    description = "Smeared with love and turmeric! Wear bright yellow attire and get ready for a playful, musical morning with family.",
                    startTime = "09:00 AM",
                    endTime = "12:00 PM",
                    location = "Palace Courtyard",
                    dateString = "2024-11-11",
                    category = "Ritual"
                ),
                WeddingEvent(
                    title = "Sajjan Goth (Family Dinner)",
                    description = "A warm, traditional sit-down feast welcoming the groom's side of the family with classic Rajasthani hospitality.",
                    startTime = "07:30 PM",
                    endTime = "10:30 PM",
                    location = "Chandra Mahal Dining Hall",
                    dateString = "2024-11-12",
                    category = "Food"
                ),
                WeddingEvent(
                    title = "Mehendi Ceremony",
                    description = "Join us for a vibrant morning of intricate henna, festive music, and laughter. Traditional folk singers will perform live.",
                    startTime = "10:00 AM",
                    endTime = "02:00 PM",
                    location = "Royal Orchid Garden, Wing A",
                    dateString = "2024-11-13",
                    category = "Ceremony"
                ),
                WeddingEvent(
                    title = "Traditional Rajasthani Lunch",
                    description = "A curated royal feast featuring signature local delicacies from the Mewar region for all resident guests.",
                    startTime = "01:30 PM",
                    endTime = "03:30 PM",
                    location = "The Heritage Mess Hall",
                    dateString = "2024-11-13",
                    category = "Food"
                ),
                WeddingEvent(
                    title = "Sangeet Night",
                    description = "Get ready for the musical battle of the year! High-energy family performances followed by a live DJ set. Dress Code: Glamorous Ethnic.",
                    startTime = "07:00 PM",
                    endTime = "11:59 PM",
                    location = "Grand Ballroom, Level 2",
                    dateString = "2024-11-13",
                    category = "Party"
                ),
                WeddingEvent(
                    title = "Baraat Assembly",
                    description = "The groom's grand procession with a decorated vintage car, live brass band, and dhol beats.",
                    startTime = "04:00 PM",
                    endTime = "06:00 PM",
                    location = "Palace East Gate Grounds",
                    dateString = "2024-11-14",
                    category = "Ceremony"
                ),
                WeddingEvent(
                    title = "Pheras (Wedding Ceremony)",
                    description = "The sacred wedding vows and seven rounds around the holy fire to unite Ananya and Rahul forever.",
                    startTime = "07:00 PM",
                    endTime = "09:00 PM",
                    location = "Lakeside Mandap",
                    dateString = "2024-11-14",
                    category = "Ritual"
                ),
                WeddingEvent(
                    title = "Grand Reception Dinner",
                    description = "A starlit celebratory reception with fine global cuisine, wedding cake cutting, and congratulations from guests.",
                    startTime = "09:30 PM",
                    endTime = "11:59 PM",
                    location = "Sheesh Mahal Lawns",
                    dateString = "2024-11-14",
                    category = "Party"
                )
            )

            for (event in defaultEvents) {
                eventDao.insertEvent(event)
            }

            // Initial Guests
            val defaultGuests = listOf(
                Guest(name = "Ananya Sharma", relationship = "Bride's Family", rsvpStatus = "Attending", tableNumber = "Table 1"),
                Guest(name = "Rahul Verma", relationship = "Groom's Family", rsvpStatus = "Attending", tableNumber = "Table 1"),
                Guest(name = "Suresh Sharma", relationship = "Bride's Family", rsvpStatus = "Attending", tableNumber = "Table 1"),
                Guest(name = "Vijay Verma", relationship = "Groom's Family", rsvpStatus = "Attending", tableNumber = "Table 1"),
                Guest(name = "Meena Sharma", relationship = "Bride's Family", rsvpStatus = "Attending", tableNumber = "Table 1"),
                Guest(name = "Rekha Verma", relationship = "Groom's Family", rsvpStatus = "Attending", tableNumber = "Table 1"),
                Guest(name = "Kabir Mehta", relationship = "Friend", rsvpStatus = "Attending", tableNumber = "Table 2"),
                Guest(name = "Priya Roy", relationship = "Friend", rsvpStatus = "Attending", tableNumber = "Table 2"),
                Guest(name = "Amit Patel", relationship = "Groom's Family", rsvpStatus = "Pending", tableNumber = "Table 3"),
                Guest(name = "Sneha Gupta", relationship = "Bride's Family", rsvpStatus = "Pending", tableNumber = "Table 3"),
                Guest(name = "Kunal Sen", relationship = "Friend", rsvpStatus = "Declined", tableNumber = "N/A"),
                Guest(name = "Riya Saxena", relationship = "Friend", rsvpStatus = "Pending", tableNumber = "Table 4")
            )

            for (guest in defaultGuests) {
                guestDao.insertGuest(guest)
            }

            // Initial Budget Items
            val defaultBudget = listOf(
                BudgetItem(category = "Venue & Accommodations", budgeted = 25000.0, spent = 24000.0),
                BudgetItem(category = "Catering (Food & Drinks)", budgeted = 15000.0, spent = 15500.0),
                BudgetItem(category = "Decor & Mandap Flowers", budgeted = 9000.0, spent = 8500.0),
                BudgetItem(category = "Attire & Royal Jewelry", budgeted = 8000.0, spent = 7800.0),
                BudgetItem(category = "Music, Sound & Live DJ", budgeted = 4500.0, spent = 4500.0),
                BudgetItem(category = "Photography & Cinematic Video", budgeted = 6000.0, spent = 6200.0),
                BudgetItem(category = "Wedding Invitations & Favors", budgeted = 2500.0, spent = 2200.0),
                BudgetItem(category = "Local Luxury Transportation", budgeted = 2000.0, spent = 1900.0)
            )

            for (item in defaultBudget) {
                budgetDao.insertBudgetItem(item)
            }
        }
    }
}
