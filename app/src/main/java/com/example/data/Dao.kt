package com.example.data

import androidx.room.*
import kotlinx.coroutines.flow.Flow

@Dao
interface WeddingEventDao {
    @Query("SELECT * FROM wedding_events ORDER BY dateString ASC, startTime ASC")
    fun getAllEvents(): Flow<List<WeddingEvent>>

    @Query("SELECT * FROM wedding_events WHERE dateString = :dateString ORDER BY startTime ASC")
    fun getEventsByDate(dateString: String): Flow<List<WeddingEvent>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertEvent(event: WeddingEvent)

    @Update
    suspend fun updateEvent(event: WeddingEvent)

    @Query("DELETE FROM wedding_events WHERE id = :id")
    suspend fun deleteEventById(id: Int)
}

@Dao
interface GuestDao {
    @Query("SELECT * FROM guests ORDER BY name ASC")
    fun getAllGuests(): Flow<List<Guest>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertGuest(guest: Guest)

    @Update
    suspend fun updateGuest(guest: Guest)

    @Query("DELETE FROM guests WHERE id = :id")
    suspend fun deleteGuestById(id: Int)
}

@Dao
interface BudgetItemDao {
    @Query("SELECT * FROM budget_items ORDER BY category ASC")
    fun getAllBudgetItems(): Flow<List<BudgetItem>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertBudgetItem(item: BudgetItem)

    @Update
    suspend fun updateBudgetItem(item: BudgetItem)

    @Query("DELETE FROM budget_items WHERE id = :id")
    suspend fun deleteBudgetItemById(id: Int)
}
