package com.heman.sit708eventplanner.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "bookmarks")
data class BookmarkEntity(
    @PrimaryKey val storyId: Int,
    val title: String,
    val description: String,
    val category: String,
    val imageRes: Int
)
