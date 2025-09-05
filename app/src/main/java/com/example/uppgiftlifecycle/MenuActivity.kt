package com.example.uppgiftlifecycle

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import android.widget.TextView
import com.google.android.material.bottomnavigation.BottomNavigationView

class MenuActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_menu)

        val bottomNavigation = findViewById<BottomNavigationView>(R.id.bottomNavigationView)

        //navigering till andra sidor
        bottomNavigation.setOnItemSelectedListener { item ->
            when (item.itemId) {
                R.id.nav_database -> {
                    startActivity(Intent(this, MenuActivity::class.java))
                    true
                }
                R.id.nav_create_account -> {
                    startActivity(Intent(this, CreateAccountActivity::class.java))
                    true
                }
                R.id.nav_logout -> {
                    startActivity(Intent(this, LoginActivity::class.java))
                    finish()
                    true
                }
                else -> false
            }
        }
        //Hämtar användaren från loginsidan, och sparar det i filen "SavedUsername". Om inte det finns något från loginsidan så hämtar den username från filen.
        val prefs = getSharedPreferences("SavedUsername", MODE_PRIVATE)
        val username = intent.getStringExtra("username")
        val welcomeText = findViewById<TextView>(R.id.welcomeText)

        if (username == null)
        {
            val savedUsername = prefs.getString("username", "")
            welcomeText.setText("Welcome " + savedUsername + "!")
        }
        else{
            prefs.edit().putString("username", username).apply()
            welcomeText.setText("Welcome " + username + "!")
        }
    }
}