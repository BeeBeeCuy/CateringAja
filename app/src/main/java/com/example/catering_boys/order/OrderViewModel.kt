package com.example.catering_boys.order

import android.annotation.SuppressLint
import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import com.example.catering_boys.database.DatabaseClient
import com.example.catering_boys.database.DatabaseModel
import com.example.catering_boys.database.DatabaseDao
import io.reactivex.rxjava3.android.schedulers.AndroidSchedulers
import io.reactivex.rxjava3.core.Completable
import io.reactivex.rxjava3.schedulers.Schedulers

class OrderViewModel(application: Application) : AndroidViewModel(application) {

    private val databaseDao: DatabaseDao = DatabaseClient.getInstance(application).appDatabase.databaseDao()
    private lateinit var modelDatabase: LiveData<List<DatabaseModel>>

    // Untuk mengambil semua data riwayat pesanan
    fun getDataIdUser(): LiveData<List<DatabaseModel>> {
        modelDatabase = databaseDao.getAllOrder()
        return modelDatabase
    }

    // FUNGSI SIMPAN: Untuk simpan data order baru
    fun addDataOrder(strMenu: String, strJmlItems: Int, strHarga: Int, strPayment: String) {
        Completable.fromAction {
            val databaseModel = DatabaseModel().apply {
                nama_menu = strMenu
                items = strJmlItems
                totalPrice = strHarga // Menggunakan totalPrice sesuai model terbaru
                paymentMethod = strPayment
                status = "Pending"
            }
            databaseDao.insertData(databaseModel)
        }
            .subscribeOn(Schedulers.io())
            .observeOn(AndroidSchedulers.mainThread())
            .subscribe()
    }

    // FUNGSI UPDATE: Untuk memperbarui pesanan yang sudah ada berdasarkan UID
    @SuppressLint("CheckResult")
    fun updateDataOrder(uid: Int, strMenu: String, strJmlItems: Int, strHarga: Int, strPayment: String) {
        Completable.fromAction {
            // Memanggil query update di DAO berdasarkan uid unik pesanan
            databaseDao.updateData(
                strMenu,
                strJmlItems,
                strHarga,
                strPayment,
                "Pending", // Status tetap pending saat di-update
                uid
            )
        }
            .subscribeOn(Schedulers.io())
            .observeOn(AndroidSchedulers.mainThread())
            .subscribe({
                // Logika tambahan jika update berhasil (opsional)
            }, {
                // Logika jika update gagal
            })
    }
}