package com.example.e_commerceapp.viewholder

import android.view.View
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.e_commerceapp.R

class ProductViewHolder(view: View): RecyclerView.ViewHolder(view) {
    val name = view.findViewById<TextView>(R.id.tvItem)
    val price = view.findViewById<TextView>(R.id.tvPrice)
    val image = view.findViewById<ImageView>(R.id.imgItem)
    val like = view.findViewById<ImageView>(R.id.btnAddToLike)
    val cart = view.findViewById<ImageView>(R.id.btnAddToCart)
}