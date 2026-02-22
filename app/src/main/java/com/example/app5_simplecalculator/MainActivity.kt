package com.example.app5_simplecalculator

import android.os.Bundle
import android.widget.EditText
import android.widget.TextView
import android.widget.Button
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        val num1 : EditText = findViewById(R.id.textN1)
        val num2 : EditText = findViewById(R.id.textN2)
        val result : TextView = findViewById(R.id.textResult)

        val add : Button = findViewById(R.id.btnplus)
        val sub : Button = findViewById(R.id.btnminus)
        val mul : Button = findViewById(R.id.btnmul)
        val div : Button = findViewById(R.id.btndiv)


        add.setOnClickListener {
            val n1 : Double?= num1.text.toString().toDoubleOrNull()
            val n2 : Double?= num2.text.toString().toDoubleOrNull()

            if(n1==null || n2==null){
                result.text = ""
                Toast.makeText(this, "Enter Numbers", Toast.LENGTH_SHORT).show()
            }
            else{
                result.text = (n1+n2).toString()
                Toast.makeText(this, "added successfully!", Toast.LENGTH_SHORT).show()
            }

        }
        sub.setOnClickListener {
            val n1 : Double?= num1.text.toString().toDoubleOrNull()
            val n2 : Double?= num2.text.toString().toDoubleOrNull()

            if(n1==null || n2==null){
                result.text = ""
                Toast.makeText(this, "Enter Numbers", Toast.LENGTH_SHORT).show()
            }
            else{
                result.text = (n1-n2).toString()
                Toast.makeText(this, "subtracted successfully!", Toast.LENGTH_SHORT).show()
            }

        }
        mul.setOnClickListener {
            val n1 : Double?= num1.text.toString().toDoubleOrNull()
            val n2 : Double?= num2.text.toString().toDoubleOrNull()

            if(n1==null || n2==null){
                result.text = ""
                Toast.makeText(this, "Enter Numbers", Toast.LENGTH_SHORT).show()
            }
            else{
                result.text = (n1*n2).toString()
                Toast.makeText(this, "multiplied successfully!", Toast.LENGTH_SHORT).show()
            }

        }
        div.setOnClickListener {
            val n1 : Double?= num1.text.toString().toDoubleOrNull()
            val n2 : Double?= num2.text.toString().toDoubleOrNull()

            if(n1==null || n2==null){
                result.text = ""
                Toast.makeText(this, "Enter Numbers", Toast.LENGTH_SHORT).show()
            }
            else{
                if(n2==0.0) {
                    result.text = "error"
                    Toast.makeText(this, "Cannot divide by zero", Toast.LENGTH_SHORT).show()
                }
                else {
                    result.text = (n1 / n2).toString()
                    Toast.makeText(this, "divided successfully!", Toast.LENGTH_SHORT).show()
                }
            }

        }


    }
}