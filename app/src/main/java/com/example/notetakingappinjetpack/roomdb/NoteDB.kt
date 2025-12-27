package com.example.notetakingappinjetpack.roomdb

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

@Database(entities = [Note::class], version = 1)
abstract class NoteDB : RoomDatabase() {

    abstract fun noteDao(): NoteDao

    //Singleton Design Pattern
    //Only one instance of the database exists , avoiding Unnecessary overhead associated with repeated DB Creation

    //Companion object: define a static singleton instance of this DB class
    //@Volatile: prevents any possible race conditions in Multithreading
    companion object {
        @Volatile
        private var INSTANCE: NoteDB? = null

        fun getInstance(context: Context): NoteDB {
            //ensure that only one thread can execute the block of code inside the synchronized
            //block at any given time
            return INSTANCE ?: synchronized(this) {

                //Creating the Database Object
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    NoteDB::class.java,
                    "note_database"
                ).build()
                INSTANCE = instance
                instance
            }
        }
    }
}