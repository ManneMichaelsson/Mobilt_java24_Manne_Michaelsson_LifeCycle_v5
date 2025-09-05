package com.example.uppgiftlifecycle

import android.content.Intent
import android.content.SharedPreferences
import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.CheckBox
import android.widget.EditText
import android.widget.RadioGroup
import android.widget.Spinner
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.google.android.material.bottomnavigation.BottomNavigationView

private lateinit var ageEditText: EditText
private lateinit var licenseCheckBox: CheckBox
private lateinit var genderRadioGroup: RadioGroup
private lateinit var emailEditText: EditText
private lateinit var submitButton: Button
private lateinit var colorSpinner: Spinner

private val colors = arrayOf("Röd", "Grön", "Blå")

class CreateAccountActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_create_account)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.nav_create_account)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        //kör menyn längst ner
        navMenu()

        //hämtar sparad data i filen "formData"
        val prefs = getSharedPreferences("formData", MODE_PRIVATE)

        //Hämtar alla views från xml-filen
        ageEditText = findViewById(R.id.inputAge)
        licenseCheckBox = findViewById(R.id.checkboxLicense)
        genderRadioGroup = findViewById(R.id.radioGroupGender)
        emailEditText = findViewById(R.id.inputEmail)
        colorSpinner = findViewById(R.id.spinnerColor)

        //skapar en adapter för spinnern
        colorSpinner.adapter = ArrayAdapter(this, android.R.layout.simple_spinner_dropdown_item, colors)

        //Fyller i tidigare data i fälten
        getOldData(prefs)

        //kollar om knappen klickas, om den klickas körs saveData()
        submitButton = findViewById(R.id.btnSubmit)
        submitButton.setOnClickListener {
            saveData(prefs)
        }
    }

    //Funktion som hämtar tidigare data från filen "formData"
    fun getOldData(prefs: SharedPreferences){
        val age = prefs.getString("age", "")
        val hasLicense = prefs.getBoolean("hasLicense", false)
        val gender = prefs.getString("gender", "")
        val email = prefs.getString("email", "")
        val color = prefs.getString("color", "")

        ageEditText.setText(age)
        licenseCheckBox.isChecked = hasLicense
        if (gender == "Man") {
            genderRadioGroup.check(R.id.radioMale)
        } else if (gender == "Kvinna") {
            genderRadioGroup.check(R.id.radioFemale)
        }
        else{
            genderRadioGroup.clearCheck()
        }
        emailEditText.setText(email)
        val index = colors.indexOf(color)
        if (index >= 0) colorSpinner.setSelection(index)
    }
    //Funktion som sparar data i filen "formData"
    fun saveData(prefs: SharedPreferences){
        //Skapar värden och hämtar informationen från fälten i xml-filen
        val age = ageEditText.text.toString()
        val hasLicense = licenseCheckBox.isChecked
        val selectedGenderId = genderRadioGroup.checkedRadioButtonId
        val gender = if (selectedGenderId == R.id.radioMale) "Man" else "Kvinna"
        val email = emailEditText.text.toString()
        val selectedColor = colorSpinner.selectedItem.toString()

        //Sparar informationen i filen "formData"
        with(prefs.edit()){
            putString("age", age)
            putBoolean("hasLicense", hasLicense)
            putString("gender", gender)
            putString("email", email)
            putString("color", selectedColor)
            apply()
        }
        Toast.makeText(this, "Data sparat", Toast.LENGTH_SHORT).show()
    }

    //funktion för navigering till andra sidor
    fun navMenu(){
        val bottomNavigation = findViewById<BottomNavigationView>(R.id.bottomNavigationView)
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
                    finish() //Gör att man inte kan backa
                    true
                }
                else -> false
            }
        }
    }
}