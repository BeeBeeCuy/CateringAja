package com.example.catering_boys.database

import android.content.Context
import androidx.room.Room

class DatabaseClient private constructor(context: Context) {

    val appDatabase: AppDatabase = Room.databaseBuilder(
        context,
        AppDatabase::class.java,
        "catering_db"
    )
        .fallbackToDestructiveMigration()
        .build()

    companion object {
        private var mInstance: DatabaseClient? = null

        @Synchronized
        fun getInstance(context: Context): DatabaseClient {
            if (mInstance == null) {
                mInstance = DatabaseClient(context)
            }
            return mInstance!!
        }
    }
}