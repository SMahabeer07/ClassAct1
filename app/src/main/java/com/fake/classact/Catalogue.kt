package com.fake.classact

import android.content.Intent
import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.ListView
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

        val lstProducts = findViewById<ListView>(R.id.lstProducts)
        val btnCalculate = findViewById<Button>(R.id.btnCalculate)
        val txtAverage = findViewById<TextView>(R.id.txtAverage)

        val productNames = intent.getStringArrayExtra("productNames") ?: arrayOf()
        val productPrices = intent.getDoubleArrayExtra("productPrices") ?: doubleArrayOf()

        val adapter = ArrayAdapter(this, android.R.layout.simple_list_item_1, productNames)
        lstProducts.adapter = adapter

        lstProducts.setOnItemClickListener { _, _, position, _ ->
            val name = productNames[position]
            val price = productPrices[position]

            val intent = Intent(this, ProductDetailActivity::class.java)
            intent.putExtra("selectedName", name)
            intent.putExtra("selectedPrice", price)
            startActivity(intent)
        }

        btnCalculate.setOnClickListener {
            val average = if (productPrices.isNotEmpty()) calcAverage(productPrices.size) else 0.0
            txtAverage.text = "Average Price: R${String.format("%.2f", average)}"
        }
    }

    private fun calcTotal(): Double{
        val productPrices = intent.getDoubleArrayExtra("productPrices") ?: doubleArrayOf()

        var sum = 0.0
        for (price in productPrices) {
            sum += price
        }
        return sum
    }

    private fun calcAverage(size: Int): Double{
        return calcTotal() / size
    }
}