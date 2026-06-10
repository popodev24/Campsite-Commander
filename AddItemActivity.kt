package com.example.campsitecommander

import android.content.Intent
import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity

class AddItemActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_add_item)

        val etItemName = findViewById<EditText>(R.id.etItemName)
        val spinnerCategory = findViewById<Spinner>(R.id.spinnerCategory)
        val etQuantity = findViewById<EditText>(R.id.etQuantity)
        val etComments = findViewById<EditText>(R.id.etComments)
        val btnAdd = findViewById<Button>(R.id.btnAddItem)
        val btnCancel = findViewById<Button>(R.id.btnCancel)

        // Populate category spinner
        val categories = listOf("Shelter", "Food", "Safety", "Cooking", "First Aid", "Navigation", "Other")
        val adapter = ArrayAdapter(this, android.R.layout.simple_spinner_item, categories)
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        spinnerCategory.adapter = adapter

        // Add Item button with validation
        btnAdd.setOnClickListener {
            val name = etItemName.text.toString().trim()
            val qtyStr = etQuantity.text.toString().trim()
            val comment = etComments.text.toString().trim()
            val category = spinnerCategory.selectedItem.toString()

            if (name.isEmpty()) {
                etItemName.error = "Item name is required"
                etItemName.requestFocus()
                return@setOnClickListener
            }
            if (qtyStr.isEmpty()) {
                etQuantity.error = "Quantity is required"
                etQuantity.requestFocus()
                return@setOnClickListener
            }
            val qty = qtyStr.toIntOrNull()
            if (qty == null || qty <= 0) {
                etQuantity.error = "Enter a valid quantity (1 or more)"
                etQuantity.requestFocus()
                return@setOnClickListener
            }

            val resultIntent = Intent()
            resultIntent.putExtra("newName", name)
            resultIntent.putExtra("newCategory", category)
            resultIntent.putExtra("newQty", qty)
            resultIntent.putExtra("newComment", comment)
            setResult(RESULT_OK, resultIntent)
            Toast.makeText(this, "$name added to pack!", Toast.LENGTH_SHORT).show()
            finish()
        }

        btnCancel.setOnClickListener {
            setResult(RESULT_CANCELED)
            finish()
        }
    }
}