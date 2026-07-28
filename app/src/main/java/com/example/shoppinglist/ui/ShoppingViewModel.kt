package com.example.shoppinglist.ui

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.shoppinglist.ShoppingApp
import com.example.shoppinglist.data.ShoppingDao
import com.example.shoppinglist.data.ShoppingItem
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class ShoppingViewModel(app: Application) : AndroidViewModel(app) {

    private val dao: ShoppingDao = (app as ShoppingApp).database.shoppingDao()

    val items: StateFlow<List<ShoppingItem>> =
        dao.getAll().stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), emptyList())

    fun add(name: String, quantity: Int, category: String) {
        if (name.isBlank()) return
        viewModelScope.launch {
            dao.insert(ShoppingItem(name = name.trim(), quantity = quantity, category = category))
        }
    }

    fun toggleBought(item: ShoppingItem) {
        viewModelScope.launch { dao.setBought(item.id, !item.isBought) }
    }

    fun delete(item: ShoppingItem) {
        viewModelScope.launch { dao.delete(item) }
    }

    fun clearBought() {
        viewModelScope.launch { dao.deleteBought() }
    }

    companion object {
        val Factory = object : ViewModelProvider.Factory {
            @Suppress("UNCHECKED_CAST")
            override fun <T : androidx.lifecycle.ViewModel> create(modelClass: Class<T>, extras: androidx.lifecycle.viewmodel.CreationExtras): T {
                val app = extras[ViewModelProvider.AndroidViewModelFactory.APPLICATION_KEY] as Application
                return ShoppingViewModel(app) as T
            }
        }
    }
}