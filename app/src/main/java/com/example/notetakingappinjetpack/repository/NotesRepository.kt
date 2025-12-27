package com.example.notetakingappinjetpack.repository

import androidx.lifecycle.LiveData
import com.example.notetakingappinjetpack.roomdb.Note
import com.example.notetakingappinjetpack.roomdb.NoteDao

//Repository : Serves as a Single Source of truth for data in your App, Hendling all Data Ops :
//1- Fetching data from the network
//2- Loading Data from a local DB

class NotesRepository(private val noteDao: NoteDao ) {

  //Define methods for various DB Ops

    //suspend: used in coroutines to perform
    //asynchronous ops without blocking the Main Thread

    val allNotes : LiveData<List<Note>> = noteDao.getAllNotes()

    suspend fun insertNote(note: Note){
        return noteDao.insert(note)
    }

}