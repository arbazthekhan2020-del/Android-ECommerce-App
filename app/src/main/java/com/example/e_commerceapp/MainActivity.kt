package com.example.e_commerceapp

import android.os.Bundle
import android.widget.ImageButton
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.e_commerceapp.adapter.ecomAdapter
import com.example.e_commerceapp.dataClass.Product

class MainActivity : AppCompatActivity() {
    private lateinit var rv: RecyclerView
    private lateinit var likeButton: ImageButton
    private lateinit var cartButton: ImageButton


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        likeButton = findViewById(R.id.btnAddToLike)
        cartButton = findViewById(R.id.btnAddToCart)

        rv = findViewById(R.id.rv)

        val products = listOf(
            Product("Mouse", 499.0, R.drawable.mouse),
            Product("Keyboard", 999.0, R.drawable.keyboard),
            Product("Monitor", 3999.0, R.drawable.monitor),
            Product("Headphone", 1499.0, R.drawable.headphone),
            Product("Microphone", 799.0, R.drawable.microphone),
            Product("Speaker", 1299.0, R.drawable.speaker),
            Product("USB",299.0, R.drawable.usb),
            Product("Hard Disk",1999.0, R.drawable.harddisk)
        )

        val adapter = ecomAdapter(products)
        rv.adapter = adapter
        rv.layoutManager = LinearLayoutManager(this)
    }
}