package com.xoom.salespersonatracker

import android.content.Context
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class SettingsActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_settings)

        val etName = findViewById<EditText>(R.id.etName)
        val etStyle = findViewById<EditText>(R.id.etStyle)
        val btnSave = findViewById<Button>(R.id.btnSave)

        val sharedPref = getSharedPreferences("SalesPrefs", Context.MODE_PRIVATE)

        etName.setText(sharedPref.getString("name", ""))
        etStyle.setText(sharedPref.getString("style", ""))

        btnSave.setOnClickListener {
            val nameText = etName.text.toString().trim()
            val styleText = etStyle.text.toString().trim()

            if (nameText.isEmpty() || styleText.isEmpty()) {
                Toast.makeText(this, "Please fill out all fields!", Toast.LENGTH_SHORT).show()
            } else {
                with(sharedPref.edit()) {
                    putString("name", nameText)
                    putString("style", styleText)
                    apply()
                }
                Toast.makeText(this, "Preferences Saved!", Toast.LENGTH_SHORT).show()
                finish()
            }
        }
    }
}