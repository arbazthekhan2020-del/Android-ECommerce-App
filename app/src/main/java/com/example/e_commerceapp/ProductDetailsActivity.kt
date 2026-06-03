package com.example.e_commerceapp

import android.os.Bundle
import android.widget.ImageButton
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class ProductDetailsActivity : AppCompatActivity() {

    private lateinit var tvname: TextView
    private lateinit var tvprice: TextView
    private lateinit var tvimage: ImageView
    private lateinit var likebtn: ImageButton
    private lateinit var cartbtn: ImageButton


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_product_details)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        tvname = findViewById(R.id.tvProductName)
        tvprice = findViewById(R.id.tvProductPrice)
        tvimage = findViewById(R.id.imgProduct)
        likebtn = findViewById(R.id.imgbtnLike)
        cartbtn = findViewById(R.id.imgbtnCart)

        val name = intent.getStringExtra("NAME")
        val price = intent.getDoubleExtra("PRICE",0.0)
        val image = intent.getIntExtra("IMAGE",0)

        tvname.text = name
        tvprice.text = "₹"+price.toString()
        tvimage.setImageResource(image)

        likebtn.setOnClickListener {
            Toast.makeText(this, "Added to Wishlist", Toast.LENGTH_SHORT).show()
        }

        cartbtn.setOnClickListener {
            Toast.makeText(this, "Added to Cart", Toast.LENGTH_SHORT).show()
        }


    }
}