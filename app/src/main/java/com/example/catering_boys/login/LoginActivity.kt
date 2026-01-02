package com.example.catering_boys.login

import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModelProvider
import com.example.catering_boys.databinding.ActivityLoginBinding
import com.example.catering_boys.main.MainActivity
import com.example.catering_boys.register.RegisterActivity

class LoginActivity : AppCompatActivity() {


    private lateinit var binding: ActivityLoginBinding
    private lateinit var loginViewModel: LoginViewModel

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)


        binding = ActivityLoginBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setInitLayout()
        setInputData()
    }

    private fun setInitLayout() {

        loginViewModel = ViewModelProvider(this).get(LoginViewModel::class.java)
    }

    private fun setInputData() {

        binding.btnRegister.setOnClickListener {
            val intent = Intent(this, RegisterActivity::class.java)
            startActivity(intent)
        }


        binding.btnLogin.setOnClickListener {

            val strUsername = binding.inputUser.text.toString().trim()
            val strPassword = binding.inputPassword.text.toString().trim()

            if (strUsername.isEmpty() || strPassword.isEmpty()) {
                Toast.makeText(this, "Ups, Form harus diisi semua!", Toast.LENGTH_LONG).show()
                return@setOnClickListener
            }

            loginViewModel.getDataUser(strUsername, strPassword).observe(this) { modelDatabases ->
                if (modelDatabases != null && modelDatabases.isNotEmpty()) {
                    val user = modelDatabases[0]


                    val sharedPref = getSharedPreferences("USER_DATA", Context.MODE_PRIVATE)
                    val editor = sharedPref.edit()
                    editor.putString("USERNAME", user.username)
                    editor.putString("EMAIL", user.email ?: "email@cateringboys.com")
                    editor.apply()

                    Toast.makeText(this, "Login Berhasil!", Toast.LENGTH_SHORT).show()

                    val intent = Intent(this, MainActivity::class.java)
                    startActivity(intent)
                    finish()
                } else {
                    Toast.makeText(this, "Username atau Password salah!", Toast.LENGTH_SHORT).show()
                }
            }
        }
    }
}