package com.example.numberstorage

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    //Array with 10 spaces
     var numbers = IntArray(10)
    //Keeps track of which index to store next
     var counter = 0

    override fun onCreate(savedInstanceState: Bundle?) {

        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        val numberInput = findViewById<EditText>(R.id.numberinputtext)
        val addButton = findViewById<Button>(R.id.Addbutton)
        val numbersOutput = findViewById<TextView>(R.id.arrayTxt)

        addButton.setOnClickListener {
            if (counter < numbers.size) {
            val number =numberInput.text.toString().toInt()
            numbers[counter] = number
            counter++
             numberInput.text.clear()
             numbersOutput.text = "Number saved"

        } else {
            numbersOutput.text = "The array is full!"

        }
        }

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }
}