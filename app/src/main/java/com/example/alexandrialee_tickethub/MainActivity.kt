package com.example.alexandrialee_tickethub

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Spinner
import android.widget.TextView
import android.widget.Toast
import java.text.NumberFormat
//Alexandria Lee
//PA Ticket Event
//02/14/2026
class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        //add the icon to the Action Bar
        val actionBar = supportActionBar
        actionBar!!.setIcon(R.mipmap.ic_launcher_foreground)
        actionBar.setDisplayUseLogoEnabled(true)
        actionBar.setDisplayShowHomeEnabled(true)

        //get the UI controls
        val spinner = findViewById<Spinner>(R.id.event_array)
        val numOfTickets = findViewById<EditText>(R.id.numOfTickets)
        val btnCalculate = findViewById<Button>(R.id.btnCalculate)
        val txtTotal = findViewById<TextView>(R.id.txtTotal)

        btnCalculate.setOnClickListener{
            val ticketInput = numOfTickets.text.toString()

            if(ticketInput.isEmpty()){
                Toast.makeText(this,
                    "Please enter number of tickets", Toast.LENGTH_LONG).show()
                return@setOnClickListener
            }

            val ticketCount = ticketInput.toInt()

            val pricePerTicket = when (spinner.selectedItemPosition) {
                0 -> 49.99
                1 -> 45.99
                2 -> 42.99
                else -> 0.0
            }

            val totalCost = ticketCount * pricePerTicket

            val currencyFormat = NumberFormat.getCurrencyInstance()
            txtTotal.text = "Total Cost: ${currencyFormat.format(totalCost)}"
        }
    }
}
