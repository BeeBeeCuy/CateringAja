package com.example.catering_boys.register

import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModelProvider
import com.example.catering_boys.databinding.ActivityRegisterBinding // Import binding class

class RegisterActivity : AppCompatActivity() {

    // Inisialisasi variabel binding
    private lateinit var binding: ActivityRegisterBinding
    private lateinit var registerViewModel: RegisterViewModel

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Inflate layout menggunakan binding
        binding = ActivityRegisterBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setInitLayout()
        setInputData()
    }

    private fun setInitLayout() {
        // ViewModel tetap diinisialisasi melalui ViewModelProvider
        registerViewModel = ViewModelProvider(this).get(RegisterViewModel::class.java)
    }

    private fun setInputData() {
        binding.btnRegister.setOnClickListener {
            // Mengambil teks langsung dari binding dan melakukan trim agar tidak ada spasi kosong
            val strEmail = binding.inputEmail.text.toString().trim()
            val strUser = binding.inputUser.text.toString().trim()
            val strPassword = binding.inputPassword.text.toString().trim()

            // Validasi input
            if (strEmail.isEmpty() || strUser.isEmpty() || strPassword.isEmpty()) {
                Toast.makeText(this, "Ups, Form harus diisi semua!", Toast.LENGTH_SHORT).show()
            } else {
                // Mengirim data ke ViewModel
                registerViewModel.addDataRegister(strEmail, strUser, strPassword)

                Toast.makeText(this, "Berhasil Register! Silahkan Login.", Toast.LENGTH_SHORT).show()

                // Menutup Activity setelah berhasil
                finish()
            }
        }
    }
}