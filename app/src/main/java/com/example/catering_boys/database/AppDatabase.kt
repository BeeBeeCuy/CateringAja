package com.example.catering_boys.database

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.example.catering_boys.database.DatabaseModel
import com.example.catering_boys.database.DatabaseDao

// Menaikkan versi ke 2 wajib dilakukan karena kita mengubah DatabaseModel
@Database(entities = [DatabaseModel::class], version = 2, exportSchema = false)
abstract class
AppDatabase : RoomDatabase() {

    abstract fun databaseDao(): DatabaseDao

    companion object {
        @Volatile
        private var INSTANCE: AppDatabase? = null

        fun getInstance(context: Context): AppDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "catering_db"
                )
                    // Menghapus database lama dan membuat baru jika versi berubah
                    .fallbackToDestructiveMigration()
                    .build()
                INSTANCE = instance
                instance
            }
        }
    }
}