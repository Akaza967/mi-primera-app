package com.example.myfirstapp.ui.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.myfirstapp.data.database.GameDatabase
import com.example.myfirstapp.data.model.Category
import com.example.myfirstapp.data.model.Game
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

@OptIn(ExperimentalCoroutinesApi::class)
class GameViewModel(application: Application) : AndroidViewModel(application) {
    private val database = GameDatabase.getDatabase(application)
    private val categoryDao = database.categoryDao()
    private val gameDao = database.gameDao()

    val categories: StateFlow<List<Category>> = categoryDao.getAllCategories()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    private val _selectedCategoryId = MutableStateFlow<Int?>(null)
    
    val games: StateFlow<List<Game>> = _selectedCategoryId.flatMapLatest { id ->
        if (id == null) gameDao.getAllGames()
        else gameDao.getGamesByCategory(id)
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    fun selectCategory(categoryId: Int?) {
        _selectedCategoryId.value = categoryId
    }

    // Category CRUD
    suspend fun getCategory(id: Int): Category? = categoryDao.getCategoryById(id)

    fun saveCategory(name: String, id: Int = 0) = viewModelScope.launch {
        if (id == 0) {
            categoryDao.insertCategory(Category(name = name))
        } else {
            categoryDao.updateCategory(Category(id = id, name = name))
        }
    }

    fun deleteCategory(category: Category) = viewModelScope.launch {
        categoryDao.deleteCategory(category)
    }

    // Game CRUD
    suspend fun getGame(id: Int): Game? = gameDao.getGameById(id)

    fun saveGame(title: String, description: String, categoryId: Int, id: Int = 0) = viewModelScope.launch {
        if (id == 0) {
            gameDao.insertGame(Game(title = title, description = description, categoryId = categoryId))
        } else {
            gameDao.updateGame(Game(id = id, title = title, description = description, categoryId = categoryId))
        }
    }

    fun deleteGame(game: Game) = viewModelScope.launch {
        gameDao.deleteGame(game)
    }
}
