package com.fake.classact

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class ProductDetailActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_product_detail)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val txtDetailName = findViewById<TextView>(R.id.txtDetailName)
        val txtDetailPrice = findViewById<TextView>(R.id.txtDetailPrice)
        val btnBack = findViewById<Button>(R.id.btnBack)

        val name = intent.getStringExtra("selectedName") ?: "Unknown"
        val price = intent.getDoubleExtra("selectedPrice", 0.0)

        txtDetailName.text = "Product: $name"
        txtDetailPrice.text = "Price: R${String.format("%.2f", price)}"

        btnBack.setOnClickListener {
            finish()
        }
    }
}