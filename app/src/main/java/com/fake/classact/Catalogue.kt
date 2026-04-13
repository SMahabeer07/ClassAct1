package com.fake.classact

import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.Spinner
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class Catalogue : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_catalogue)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val spnProducts = findViewById<Spinner>(R.id.spnProducts)
        val btnShowDetails = findViewById<Button>(R.id.btnShowDetails)
        val txtDetails = findViewById<TextView>(R.id.txtDetails)
        val btnCalculate = findViewById<Button>(R.id.btnCalculate)
        val txtAverage = findViewById<TextView>(R.id.txtAverage)

        val productNames = intent.getStringArrayExtra("productNames") ?: arrayOf()
        val productPrices = intent.getDoubleArrayExtra("productPrices") ?: doubleArrayOf()

        // Setting up the Spinner
        val adapter = ArrayAdapter(this, android.R.layout.simple_spinner_item, productNames)
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        spnProducts.adapter = adapter

        // Show individual product details
        btnShowDetails.setOnClickListener {
            val index = spnProducts.selectedItemPosition
            val name = productNames[index]
            val price = productPrices[index]
            txtDetails.text = "Product: $name \nPrice: R$price"
        }

        // Calculate and display average
        btnCalculate.setOnClickListener {
            var sum = 0.0
            for (price in productPrices) {
                sum += price
            }
            val average = sum / productPrices.size
            txtAverage.text = "Average Price: R${String.format("%.2f", average)}"
        }
    }
}