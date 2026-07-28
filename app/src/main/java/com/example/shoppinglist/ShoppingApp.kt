package com.example.shoppinglist

import android.app.Application
import com.example.shoppinglist.data.ShoppingDatabase

class ShoppingApp : Application() {
    val database: ShoppingDatabase by lazy { ShoppingDatabase.get(this) }
}