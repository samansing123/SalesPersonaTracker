package com.xoom.salespersonatracker

import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    private lateinit var tvWelcome: TextView
    private lateinit var tvCurrentStyle: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        tvWelcome = findViewById(R.id.tvWelcome)
        tvCurrentStyle = findViewById(R.id.tvCurrentStyle)

        findViewById<Button>(R.id.btnGoToSettings).setOnClickListener {
            val intent = Intent(this, SettingsActivity::class.java)
            startActivity(intent)
        }

        findViewById<Button>(R.id.btnLogDeal).setOnClickListener {
            Toast.makeText(this, "Deal logged to local ledger! 📈", Toast.LENGTH_SHORT).show()
        }
    }

    override fun onResume() {
        super.onResume()
        try {
            val sharedPref = getSharedPreferences("SalesPrefs", Context.MODE_PRIVATE)
            val name = sharedPref.getString("name", "Agent") ?: "Agent"
            val style = sharedPref.getString("style", "Aggressive Closer") ?: "Aggressive Closer"

            tvWelcome.text = "Welcome, $name"
            tvCurrentStyle.text = "Style: $style"
        } catch (e: Exception) {
            e.printStackTrace()
        }
    }
}