package com.example.myapplication

class DataSource {
    public fun ListloadData(): List<Item> {
        return listOf<Item>(
            Item(R.drawable.image1, 1,1),)
    }
}

data class Item(
    val id: Int,
    val imageResourceId: Int,
    val stringResourceId: Int
)