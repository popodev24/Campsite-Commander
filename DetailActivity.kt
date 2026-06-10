package com.example.campsitecommander

import android.os.Bundle
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat

class DetailActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_detail)

        // Receive arrays from MainActivity via Intent
        val itemNames = intent.getStringArrayListExtra("itemNames") ?: arrayListOf()
        val categories = intent.getStringArrayListExtra("categories") ?: arrayListOf()
        val quantities = intent.getIntegerArrayListExtra("quantities") ?: arrayListOf()
        val comments = intent.getStringArrayListExtra("comments") ?: arrayListOf()

        val container = findViewById<LinearLayout>(R.id.itemsContainer)

        // Loop through arrays and create a card view for each item
        for (i in itemNames.indices) {
            val card = layoutInflater.inflate(R.layout.item_card, container, false)

            card.findViewById<TextView>(R.id.tvItemName).text = "Tent${itemNames[i]}"
            card.findViewById<TextView>(R.id.tvCategory).text = "Category: ${categories[i]}"
            card.findViewById<TextView>(R.id.tvQuantity).text = "Quantity: ${quantities[i]}"
            card.findViewById<TextView>(R.id.tvComments).text = "Notes: ${comments[i]}"

            container.addView(card)
        }

        // "Back to Base" button
        val btnBack = findViewById<Button>(R.id.btnBackToBase)
        btnBack.setOnClickListener {
            finish() // Goes back to MainActivity
        }
    }
}
