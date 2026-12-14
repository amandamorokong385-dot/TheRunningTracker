package com.example.therunningtracker

import android.content.Intent
import android.os.Bundle
import android.os.PersistableBundle
import android.util.Log
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
         setContentView(R.layout.activity_main)

        val txtWelcome =
            findViewById<TextView>(R.id.txtWelcome)
        val btnView =
            findViewById<Button>(R.id.btnView)
        val btnCalculate =
            findViewById<Button>(R.id.btnCalculate)
        val btnExit =
            findViewById<Button>(R.id.btnExit)

        try {
            val total = RunningData.getWeeklyTotal()
            txtWelcome.text = "📅Week 1 - 7 Days Logged/n 🏆 Total Steps: $total"
        } catch (e: Exception) {
            txtWelcome.text = "Welcome to Running Log"
            Toast.makeText(this, "Could not load data", Toast.LENGTH_SHORT).show()
            Log.e(
                "Main", "Error: $" +
                        "{e.message}")
        }

        btnView.setOnClickListener {
            startActivity(Intent(this, ViewActivity::class.java))
        }
        btnCalculate.setOnClickListener {
            startActivity(Intent(this, ViewActivity::class.java))
        }
        btnExit.setOnClickListener { finishAffinity() }
        }
    }
