package com.example.catering_boys.main

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.Observer
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.catering_boys.R
import com.example.catering_boys.databinding.ActivitySellerDashboardBinding // Import binding class
import com.example.catering_boys.database.DatabaseClient
import com.example.catering_boys.utils.FunctionHelper

class SellerDashboardActivity : AppCompatActivity() {

    // Inisialisasi variabel binding
    private lateinit var binding: ActivitySellerDashboardBinding
    private lateinit var adapter: StatusPesananAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Inflate layout menggunakan binding
        binding = ActivitySellerDashboardBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setInitLayout()
        loadDataPesanan()
        setupBottomNavigation()
    }

    private fun setInitLayout() {
        // Setup RecyclerView melalui binding
        binding.rvStatusPesanan.apply {
            layoutManager = LinearLayoutManager(this@SellerDashboardActivity)
            setHasFixedSize(true)
        }

        // Klik Tombol Tambah Menu
        binding.btnTambahMenu.setOnClickListener {
            startActivity(Intent(this, AddMenuActivity::class.java))
        }
    }

    private fun loadDataPesanan() {
        val databaseDao = DatabaseClient.getInstance(this).appDatabase.databaseDao()

        databaseDao.getAllOrder().observe(this, Observer { listOrder ->
            if (listOrder != null) {
                // Update Statistik Ringkas menggunakan binding
                binding.tvOrderCount.text = listOrder.size.toString()

                var totalHarga = 0
                for (order in listOrder) {
                    totalHarga += order.totalPrice
                }
                binding.tvTotalRevenue.text = FunctionHelper.rupiahFormat(totalHarga)

                // Pasang data ke RecyclerView
                adapter = StatusPesananAdapter(listOrder)
                binding.rvStatusPesanan.adapter = adapter
            }
        })
    }

    private fun setupBottomNavigation() {
        binding.bottomNavigation.selectedItemId = R.id.nav_dashboard
        binding.bottomNavigation.setOnItemSelectedListener { item ->
            when (item.itemId) {
                R.id.nav_home -> {
                    startActivity(Intent(this, MainActivity::class.java))
                    finish()
                    true
                }
                R.id.nav_dashboard -> true
                R.id.nav_account -> {
                    startActivity(Intent(this, AccountActivity::class.java))
                    finish()
                    true
                }
                else -> false
            }
        }
    }
}