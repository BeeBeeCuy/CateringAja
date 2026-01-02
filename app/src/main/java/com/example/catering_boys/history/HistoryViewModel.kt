package com.example.catering_boys.history

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import com.example.catering_boys.database.DatabaseClient
import com.example.catering_boys.database.DatabaseModel
import com.example.catering_boys.database.DatabaseDao
import io.reactivex.rxjava3.android.schedulers.AndroidSchedulers
import io.reactivex.rxjava3.core.Completable
import io.reactivex.rxjava3.schedulers.Schedulers

class HistoryViewModel(application: Application) : AndroidViewModel(application) {

    private val databaseDao: DatabaseDao = DatabaseClient.getInstance(application).appDatabase.databaseDao()
    private var modelDatabase: LiveData<List<DatabaseModel>> = databaseDao.getAllOrder()


    fun getDataList(): LiveData<List<DatabaseModel>> {
        return modelDatabase
    }


    fun deleteDataById(uid: Int) {
        Completable.fromAction { databaseDao.deleteSingleData(uid) }
            .subscribeOn(Schedulers.io())
            .observeOn(AndroidSchedulers.mainThread())
            .subscribe()
    }
}