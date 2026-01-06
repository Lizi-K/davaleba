package com.example.davaleba

import adapter.RecyclerViewAdapter
import android.os.Bundle
import android.util.Log
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.davaleba.databinding.ActivityMainBinding
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.database.DataSnapshot
import com.google.firebase.database.DatabaseError
import com.google.firebase.database.DatabaseReference
import com.google.firebase.database.FirebaseDatabase
import com.google.firebase.database.ValueEventListener
import model.Product

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private lateinit var auth: FirebaseAuth
    private lateinit var database: DatabaseReference
    private lateinit var productAdapter: RecyclerViewAdapter
    private val productList = mutableListOf<Product>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Firebase Authentication ინიციალიზაცია
        auth = FirebaseAuth.getInstance()

       

    }

    private fun setupRecyclerViewAndFirebase() {
        // RecyclerView სეტაპი
        productAdapter = RecyclerViewAdapter(productList)
        binding.recyclerView.layoutManager = LinearLayoutManager(this)
        binding.recyclerView.adapter = productAdapter

        // Click Listener
        productAdapter.setOnItemClickListener(object : RecyclerViewAdapter.OnItemClickListener {
            override fun onItemClick(position: Int) {
                val product = productList[position]
                Toast.makeText(
                    this@MainActivity,
                    "${product.name}: $${product.price}",
                    Toast.LENGTH_SHORT
                ).show()
            }
        })

        // Firebase Realtime Database reference
        database = FirebaseDatabase.getInstance().getReference("products")

        // მონაცემების წამოღება
        database.addValueEventListener(object : ValueEventListener {
            override fun onDataChange(snapshot: DataSnapshot) {
                productList.clear()
                for (dataSnap in snapshot.children) {
                    val product = dataSnap.getValue(Product::class.java)
                    product?.let { productList.add(it) }
                }
                productAdapter.submitList(productList.toList())
            }

            override fun onCancelled(error: DatabaseError) {
                Toast.makeText(this@MainActivity, "Failed to load data.", Toast.LENGTH_SHORT).show()
            }
        })
    }
}
