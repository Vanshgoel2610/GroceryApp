package com.example.groceryapp

class GroceryRepository(private var db: GroceryDatabase) {
    suspend fun insert(item: GroceryItems) = db.getGroceryDao().insert(item)

    suspend fun delete(item: GroceryItems) = db.getGroceryDao().delete(item)

    fun getAllItems() = db.getGroceryDao().getAllItems()
}