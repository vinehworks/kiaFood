package com.example.aminfood

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

@Database(entities = [FoodData::class], version = 1, exportSchema = false)
abstract class mydatabase : RoomDatabase() {
    //hatman bayad val bashad na var
    abstract val fooddao:FoodDao
    companion object {
        private var database: mydatabase? = null
        fun getdatabase(context: Context): mydatabase {
            if (database == null) {
                database = Room.databaseBuilder(
                    context.applicationContext,
                    mydatabase::class.java,
                    "mydatabase.db"
                ).allowMainThreadQueries().build()

            }
            return database!!
        }
    }
}