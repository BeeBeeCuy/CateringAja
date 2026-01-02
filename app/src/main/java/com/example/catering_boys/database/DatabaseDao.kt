package com.example.catering_boys.database

import androidx.lifecycle.LiveData
import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query

@Dao
interface DatabaseDao {

    // Mengambil semua data pesanan untuk Riwayat & Dasbor Penjual
    @Query("SELECT * FROM tbl_catering WHERE uid != 1")
    fun getAllOrder(): LiveData<List<DatabaseModel>>

    // Fungsi Login: Mencocokkan username dan password
    @Query("SELECT * FROM tbl_catering WHERE username = :username AND password = :password")
    fun getUserByName(username: String, password: String): LiveData<List<DatabaseModel>>

    // Insert data: Digunakan untuk Register User dan Tambah Pesanan Baru
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    fun insertData(vararg modelDatabases: DatabaseModel)

    // FUNGSI UPDATE PESANAN: Digunakan saat edit pesanan dari Riwayat
    @Query("""
        UPDATE tbl_catering 
        SET nama_menu = :nama_menu, 
            jml_items = :jml_items, 
            total_price = :totalPrice,
            payment_method = :paymentMethod,
            status = :status
        WHERE uid = :uid
    """)
    fun updateData(
        nama_menu: String,
        jml_items: Int,
        totalPrice: Int,
        paymentMethod: String,
        status: String,
        uid: Int
    )

    // FUNGSI UPDATE STATUS: Khusus Penjual untuk mengubah status pesanan
    @Query("UPDATE tbl_catering SET status = :status WHERE uid = :uid")
    fun updateStatusPesanan(status: String, uid: Int)

    // Hapus data berdasarkan UID
    @Query("DELETE FROM tbl_catering WHERE uid = :uid")
    fun deleteSingleData(uid: Int)
}