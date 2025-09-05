package com.example.uppgiftlifecycle

import android.content.Intent
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import android.widget.Button
import android.widget.EditText
import android.widget.Toast


class LoginActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_login)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        //Kollar om knappen klickas, om den klickas körs loginuser()
        val btnLogin = findViewById<Button>(R.id.btnLogin)
        btnLogin.setOnClickListener {
            printUsername()
            loginUser()
        }
    }
    //Skriver ut användarnamn och lösenord
    fun printUsername(){
        val username = findViewById<EditText>(R.id.inputUsername).text.toString()
        val password = findViewById<EditText>(R.id.inputPassword).text.toString()

        println("Username: $username, Password: $password")
    }
    //kollar om användaren har rätt inloggningsuppgifter, hårdkodat till "admin" och "admin"
    fun loginUser(){
        val username = findViewById<EditText>(R.id.inputUsername).text.toString()
        val password = findViewById<EditText>(R.id.inputPassword).text.toString()

        if (username == "admin" && password == "admin"){
            Toast.makeText(this, "Login successful", Toast.LENGTH_LONG).show()
            //Skickar vidare till nästa aktivitets sida
            val intent = Intent(this, MenuActivity::class.java)
            intent.putExtra("username", username)
            startActivity(intent)
            finish() //gör att man inte kan backa till login-sidan
        } else {
            Toast.makeText(this, "Login failed", Toast.LENGTH_LONG).show()
        }
    }

}