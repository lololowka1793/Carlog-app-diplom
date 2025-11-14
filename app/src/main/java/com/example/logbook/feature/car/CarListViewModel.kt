package com.example.logbook.feature.car

import android.content.Context
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.logbook.repo.LogbookRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class CarListViewModel(
    private val repo: LogbookRepository
) : ViewModel() {

    private val _cars = MutableStateFlow<List<CarProfileUi>>(emptyList())
    val cars: StateFlow<List<CarProfileUi>> = _cars.asStateFlow()

    init {
        // Подписываемся на Flow из Room и преобразуем в UI-модели
        viewModelScope.launch {
            repo.observeCars().collect { entities ->
                _cars.value = entities.map { it.toUi() }
            }
        }
    }

    companion object {
        fun factory(context: Context): ViewModelProvider.Factory =
            object : ViewModelProvider.Factory {
                @Suppress("UNCHECKED_CAST")
                override fun <T : ViewModel> create(modelClass: Class<T>): T {
                    val appContext = context.applicationContext
                    val repo = LogbookRepository(appContext)
                    return CarListViewModel(repo) as T
                }
            }
    }
}
