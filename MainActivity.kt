package com.example.campsitecommander

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    // ─── Parallel Arrays (pre-loaded sample data) ───────────────────────────
    val itemNames = mutableListOf("Tent", "Marshmallows", "Flashlight")
    val categories = mutableListOf("Shelter", "Food", "Safety")
    val quantities = mutableListOf(1, 3, 2)
    val comments = mutableListOf(
        "4-person waterproof",
        "For S'mores (mega size)",
        "Check batteries (AA)"
    )
    // ────────────────────────────────────────────────────────────────────────

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        updateTotalItems()

        // Add Gear button → AddItemActivity
        val btnAddGear = findViewById<Button>(R.id.btnAddGear)
        btnAddGear.setOnClickListener {
            val intent = Intent(this, AddItemActivity::class.java)
            startActivityForResult(intent, REQUEST_ADD_ITEM)
        }

        // View Checklist button → DetailActivity
        val btnViewChecklist = findViewById<Button>(R.id.btnViewChecklist)
        btnViewChecklist.setOnClickListener {
            val intent = Intent(this, DetailActivity::class.java)
            // Pass arrays as ArrayLists via Intent
            intent.putStringArrayListExtra("itemNames", ArrayList(itemNames))
            intent.putStringArrayListExtra("categories", ArrayList(categories))
            intent.putIntegerArrayListExtra("quantities", ArrayList(quantities))
            intent.putStringArrayListExtra("comments", ArrayList(comments))
            startActivity(intent)
        }
    }

    // Calculate total packed items using a loop
    private fun updateTotalItems() {
        var total = 0
        for (qty in quantities) {
            total += qty
        }
        val tvTotalItems = findViewById<TextView>(R.id.tvTotalItems)
        tvTotalItems.text = "Total Items Packed: $total"
    }

    // Handle result from AddItemActivity
    @Deprecated("Deprecated but still works fine for this level")
    override fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?) {
        super.onActivityResult(requestCode, resultCode, data)
        if (requestCode == REQUEST_ADD_ITEM && resultCode == RESULT_OK && data != null) {
            val newName = data.getStringExtra("newName") ?: return
            val newCategory = data.getStringExtra("newCategory") ?: return
            val newQty = data.getIntExtra("newQty", 1)
            val newComment = data.getStringExtra("newComment") ?: ""

            itemNames.add(newName)
            categories.add(newCategory)
            quantities.add(newQty)
            comments.add(newComment)

            updateTotalItems()
        }
    }

    companion object {
        const val REQUEST_ADD_ITEM = 1001
    }
}
