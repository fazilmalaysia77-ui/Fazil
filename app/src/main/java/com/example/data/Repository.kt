package com.example.data

import kotlinx.coroutines.flow.Flow

class WeddingRepository(
    private val weddingEventDao: WeddingEventDao,
    private val guestDao: GuestDao,
    private val budgetItemDao: BudgetItemDao
) {
    // Events
    val allEvents: Flow<List<WeddingEvent>> = weddingEventDao.getAllEvents()

    fun getEventsByDate(dateString: String): Flow<List<WeddingEvent>> {
        return weddingEventDao.getEventsByDate(dateString)
    }

    suspend fun insertEvent(event: WeddingEvent) {
        weddingEventDao.insertEvent(event)
    }

    suspend fun updateEvent(event: WeddingEvent) {
        weddingEventDao.updateEvent(event)
    }

    suspend fun deleteEventById(id: Int) {
        weddingEventDao.deleteEventById(id)
    }

    // Guests
    val allGuests: Flow<List<Guest>> = guestDao.getAllGuests()

    suspend fun insertGuest(guest: Guest) {
        guestDao.insertGuest(guest)
    }

    suspend fun updateGuest(guest: Guest) {
        guestDao.updateGuest(guest)
    }

    suspend fun deleteGuestById(id: Int) {
        guestDao.deleteGuestById(id)
    }

    // Budget
    val allBudgetItems: Flow<List<BudgetItem>> = budgetItemDao.getAllBudgetItems()

    suspend fun insertBudgetItem(item: BudgetItem) {
        budgetItemDao.insertBudgetItem(item)
    }

    suspend fun updateBudgetItem(item: BudgetItem) {
        budgetItemDao.updateBudgetItem(item)
    }

    suspend fun deleteBudgetItemById(id: Int) {
        budgetItemDao.deleteBudgetItemById(id)
    }
}
