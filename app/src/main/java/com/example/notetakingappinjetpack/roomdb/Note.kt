package com.example.notetakingappinjetpack.roomdb

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "notes_table")
data class Note(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val title: String,
    val description: String,
    val color:  Int//Store color as an ARGB Integer Room Doesn't directly support complex types like 'Color'
)
