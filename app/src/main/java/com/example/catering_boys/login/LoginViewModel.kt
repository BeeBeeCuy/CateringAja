package com.example.catering_boys.login

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import com.example.catering_boys.database.DatabaseClient
import com.example.catering_boys.database.DatabaseModel
import com.example.catering_boys.database.DatabaseDao

class LoginViewModel(application: Application) : AndroidViewModel(application) {

    private val databaseDao: DatabaseDao = DatabaseClient.getInstance(application).appDatabase.databaseDao()
    private lateinit var modelDatabase: LiveData<List<DatabaseModel>>


    fun getDataUser(username: String, password: String): LiveData<List<DatabaseModel>> {
        modelDatabase = databaseDao.getUserByName(username, password)
        return modelDatabase
    }
}