package com.example.catering_boys.database

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey
import java.io.Serializable

@Entity(tableName = "tbl_catering")
data class DatabaseModel(
    @PrimaryKey(autoGenerate = true)
    var uid: Int = 0,

    @ColumnInfo(name = "nama_menu")
    var nama_menu: String? = null,

    @ColumnInfo(name = "jml_items")
    var items: Int = 0,

    // Ganti 'harga' menjadi 'totalPrice' agar sesuai dengan Activity
    @ColumnInfo(name = "total_price")
    var totalPrice: Int = 0,

    // Tambahkan field untuk Metode Pembayaran (PENTING!)
    @ColumnInfo(name = "payment_method")
    var paymentMethod: String? = "COD",

    // Tambahkan field untuk Status Pesanan (PENTING untuk Penjual)
    @ColumnInfo(name = "status")
    var status: String? = "Pending",

    @ColumnInfo(name = "email")
    var email: String? = null,

    @ColumnInfo(name = "username")
    var username: String? = null,

    @ColumnInfo(name = "password")
    var password: String? = null
) : Serializable