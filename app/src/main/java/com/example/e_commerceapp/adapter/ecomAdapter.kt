package com.example.e_commerceapp.adapter

import android.content.Intent
import android.view.LayoutInflater
import android.view.ViewGroup
import android.widget.Toast
import androidx.recyclerview.widget.RecyclerView
import com.example.e_commerceapp.ProductDetailsActivity
import com.example.e_commerceapp.R
import com.example.e_commerceapp.dataClass.Product
import com.example.e_commerceapp.viewholder.ProductViewHolder

class ecomAdapter(private val products: List<Product>): RecyclerView.Adapter<ProductViewHolder>(){
    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): ProductViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_layout, parent, false)
        return ProductViewHolder(view)

    }

    override fun onBindViewHolder(
        holder: ProductViewHolder,
        position: Int
    ) {
        holder.name.text = products[position].name
        holder.price.text = "₹"+products[position].price.toString()
        holder.image.setImageResource(products[position].image)
        holder.itemView.setOnClickListener {
            val intent = Intent(holder.itemView.context, ProductDetailsActivity::class.java).also {
                it.putExtra("NAME", products[position].name)
                it.putExtra("PRICE", products[position].price)
                it.putExtra("IMAGE", products[position].image)
                holder.itemView.context.startActivity(it)
            }
        }

        holder.like.setOnClickListener {
            Toast.makeText(holder.itemView.context, "Added to Wishlist", Toast.LENGTH_SHORT).show()
        }

        holder.cart.setOnClickListener {
            Toast.makeText(holder.itemView.context, "Added to Cart", Toast.LENGTH_SHORT).show()
        }
    }

    override fun getItemCount(): Int {
        return products.size
    }
}