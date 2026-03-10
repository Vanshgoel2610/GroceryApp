package com.example.groceryapp

import android.app.Dialog
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.Observer
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.floatingactionbutton.FloatingActionButton

class MainActivity : AppCompatActivity(), GroceryRVAdapter.GroceryItemClickInterface {
    lateinit var recyclerView: RecyclerView
    lateinit var adapter: GroceryRVAdapter
    lateinit var list: List<GroceryItems>
    lateinit var repository: GroceryRepository
    lateinit var factory: GroceryViewModelFactory
    lateinit var viewModel: GroceryViewModel

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        list = ArrayList()
        recyclerView = findViewById(R.id.idRVItems)
        recyclerView.layoutManager = LinearLayoutManager(this)
        adapter = GroceryRVAdapter(list, this)
        recyclerView.adapter = adapter
        repository = GroceryRepository(GroceryDatabase(this))
        factory = GroceryViewModelFactory(repository)
        viewModel = ViewModelProvider(this, factory).get(GroceryViewModel::class.java)
        viewModel.getAllGroceryItems().observe(this, Observer {
            adapter.list = it
            adapter.notifyDataSetChanged()
        })

        val fab = findViewById<FloatingActionButton>(R.id.idFABAdd)
        fab.setOnClickListener {
            openDialog()
        }
    }

    private fun openDialog() {
        val dialog = Dialog(this)
        dialog.setContentView(R.layout.add_dialog)

        val cancelBtn = dialog.findViewById<Button>(R.id.idBtnCancel)
        val addBtn = dialog.findViewById<Button>(R.id.idBtnAdd)
        val itemEdt = dialog.findViewById<EditText>(R.id.idEdtItemName)
        val itemPriceEdt = dialog.findViewById<EditText>(R.id.idEdtItemPrice)
        val itemQuantityEdt = dialog.findViewById<EditText>(R.id.idEdtItemQuantity)
        cancelBtn.setOnClickListener {
            dialog.dismiss()
        }

        addBtn.setOnClickListener {
            val itemName: String = itemEdt.text.toString()
            val itemPrice: String = itemPriceEdt.text.toString()
            val itemQuantity: String = itemQuantityEdt.text.toString()
            val qty: Int = itemQuantity.toInt()
            val pr: Int = itemPrice.toInt()
            if (itemName.isNotEmpty() && itemPrice.isNotEmpty() && itemQuantity.isNotEmpty()) {
                val items = GroceryItems(itemName, qty, pr)
                viewModel.insert(items)
                adapter.notifyDataSetChanged()
                Toast.makeText(this, "Item Added", Toast.LENGTH_SHORT).show()
            } else Toast.makeText(this, "Enter valid details", Toast.LENGTH_SHORT).show()
            dialog.dismiss()
        }
        dialog.show()
    }

    override fun onItemClick(groceryItems: GroceryItems) {
        viewModel.delete(groceryItems)
        adapter.notifyDataSetChanged()
        Toast.makeText(this, "Deleted", Toast.LENGTH_SHORT).show()
    }
}