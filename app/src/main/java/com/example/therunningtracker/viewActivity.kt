package com.example.therunningtracker

import android.os.Bundle
import android.os.PersistableBundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import org.w3c.dom.Text

class ViewActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_view)

        val txtList =
            findViewById<TextView>(R.id.txtList)
        val btnBack =
            findViewById<Button>(R.id.btnBack)

        val builder = StringBuilder()
        for (i in RunningData.dates.indices) {
            val total =
                RunningData.getDayTotal(i)
            builder.append("$ {RunningData.dates[i]}\n")
            builder.append("🌅Morning: $ {RunningData.morningSteps[i]} steps 👟\n")
            builder.append("🌃 Evening : $ {RunningData.eveningSteps[i] steps 👟\n")
            builder.append("Total: $ {RunningData.total[i] steps \n\n")
        }
        txtList.text = builder.toString()

        btnBack.setOnClickListener { finish() }
    }
}

