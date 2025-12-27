package com.example.notetakingappinjetpack.roomdb

import androidx.lifecycle.LiveData
import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query

@Dao
interface NoteDao {
    //Define methods for various DB Operations

    @Insert
    suspend fun insert(note: Note)

    @Query("SELECT*FROM notes_table")
    fun getAllNotes(): LiveData<List<Note>>


}