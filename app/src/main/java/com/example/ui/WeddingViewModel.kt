package com.example.ui

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.*
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch

class WeddingViewModel(application: Application) : AndroidViewModel(application) {
    private val database = AppDatabase.getDatabase(application, viewModelScope)
    private val repository = WeddingRepository(
        database.weddingEventDao(),
        database.guestDao(),
        database.budgetItemDao()
    )

    // SharedPreferences for local settings persistence
    private val sharedPrefs = application.getSharedPreferences("vivah_sync_prefs", android.content.Context.MODE_PRIVATE)

    // Current Navigation Theme Preset: "Royal Crimson", "Saffron Orange", "Mewar Emerald", "Lotus Pink"
    private val _selectedTheme = MutableStateFlow(sharedPrefs.getString("selected_theme", "Royal Crimson") ?: "Royal Crimson")
    val selectedTheme: StateFlow<String> = _selectedTheme.asStateFlow()

    fun selectTheme(theme: String) {
        _selectedTheme.value = theme
        sharedPrefs.edit().putString("selected_theme", theme).apply()
    }

    // Current Font Style Preset: "Serif" (Royal Classical), "SansSerif" (Modern), "Monospace" (Tech Accent), "Cursive" (Traditional)
    private val _selectedFont = MutableStateFlow(sharedPrefs.getString("selected_font", "Serif") ?: "Serif")
    val selectedFont: StateFlow<String> = _selectedFont.asStateFlow()

    fun selectFont(font: String) {
        _selectedFont.value = font
        sharedPrefs.edit().putString("selected_font", font).apply()
    }

    // Custom profile photo URI/URL
    private val _customPhotoUri = MutableStateFlow(sharedPrefs.getString("custom_photo_uri", "") ?: "")
    val customPhotoUri: StateFlow<String> = _customPhotoUri.asStateFlow()

    fun setCustomPhotoUri(uri: String) {
        _customPhotoUri.value = uri
        sharedPrefs.edit().putString("custom_photo_uri", uri).apply()
    }

    // Selected Language: "English", "Hindi", "Spanish", "Urdu", "Arabic", "German"
    private val _selectedLanguage = MutableStateFlow(sharedPrefs.getString("selected_language", "English") ?: "English")
    val selectedLanguage: StateFlow<String> = _selectedLanguage.asStateFlow()

    fun selectLanguage(language: String) {
        _selectedLanguage.value = language
        sharedPrefs.edit().putString("selected_language", language).apply()
    }

    // Selected Currency: "USD", "INR", "EUR", "GBP", "AED", "SAR"
    private val _selectedCurrency = MutableStateFlow(sharedPrefs.getString("selected_currency", "USD") ?: "USD")
    val selectedCurrency: StateFlow<String> = _selectedCurrency.asStateFlow()

    fun selectCurrency(currency: String) {
        _selectedCurrency.value = currency
        sharedPrefs.edit().putString("selected_currency", currency).apply()
    }

    // Current Navigation Tab ("dashboard", "guests", "tasks", "budget")
    private val _currentTab = MutableStateFlow("tasks")
    val currentTab: StateFlow<String> = _currentTab.asStateFlow()

    fun selectTab(tab: String) {
        _currentTab.value = tab
    }

    // Selected Date (YYYY-MM-DD)
    private val _selectedDate = MutableStateFlow("2024-11-13")
    val selectedDate: StateFlow<String> = _selectedDate.asStateFlow()

    fun selectDate(date: String) {
        _selectedDate.value = date
    }

    // Events for selected date
    @OptIn(ExperimentalCoroutinesApi::class)
    val eventsForSelectedDate: StateFlow<List<WeddingEvent>> = _selectedDate
        .flatMapLatest { date ->
            repository.getEventsByDate(date)
        }
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )

    // All events (for stats/countdown)
    val allEvents: StateFlow<List<WeddingEvent>> = repository.allEvents
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )

    // All guests
    val allGuests: StateFlow<List<Guest>> = repository.allGuests
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )

    // All budget items
    val allBudgetItems: StateFlow<List<BudgetItem>> = repository.allBudgetItems
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )

    // Event operations
    fun addEvent(
        title: String,
        description: String,
        startTime: String,
        endTime: String,
        location: String,
        dateString: String,
        category: String
    ) {
        viewModelScope.launch {
            repository.insertEvent(
                WeddingEvent(
                    title = title,
                    description = description,
                    startTime = startTime,
                    endTime = endTime,
                    location = location,
                    dateString = dateString,
                    category = category
                )
            )
        }
    }

    fun updateEvent(event: WeddingEvent) {
        viewModelScope.launch {
            repository.updateEvent(event)
        }
    }

    fun deleteEvent(id: Int) {
        viewModelScope.launch {
            repository.deleteEventById(id)
        }
    }

    // Guest operations
    fun addGuest(name: String, relationship: String, rsvpStatus: String, tableNumber: String) {
        viewModelScope.launch {
            repository.insertGuest(
                Guest(
                    name = name,
                    relationship = relationship,
                    rsvpStatus = rsvpStatus,
                    tableNumber = tableNumber
                )
            )
        }
    }

    fun updateGuest(guest: Guest) {
        viewModelScope.launch {
            repository.updateGuest(guest)
        }
    }

    fun deleteGuest(id: Int) {
        viewModelScope.launch {
            repository.deleteGuestById(id)
        }
    }

    // Budget operations
    fun addBudgetItem(category: String, budgeted: Double, spent: Double) {
        viewModelScope.launch {
            repository.insertBudgetItem(
                BudgetItem(
                    category = category,
                    budgeted = budgeted,
                    spent = spent
                )
            )
        }
    }

    fun updateBudgetItem(item: BudgetItem) {
        viewModelScope.launch {
            repository.updateBudgetItem(item)
        }
    }

    fun deleteBudgetItem(id: Int) {
        viewModelScope.launch {
            repository.deleteBudgetItemById(id)
        }
    }

    fun toggleNotification(event: WeddingEvent) {
        viewModelScope.launch {
            repository.updateEvent(event.copy(isNotificationEnabled = !event.isNotificationEnabled))
        }
    }
}
