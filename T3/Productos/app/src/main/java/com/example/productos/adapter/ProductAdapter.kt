package com.example.productos.adapter

import android.content.Context
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.productos.R
import com.example.productos.databinding.CardViewBinding

import com.example.productos.model.Product
import com.squareup.picasso.Picasso

class ProductAdapter(
    val context: Context
) : RecyclerView.Adapter<ProductAdapter.MyHolder>() {

    val list: ArrayList<Product> = arrayListOf()

    inner class MyHolder(var binding: CardViewBinding)
        : RecyclerView.ViewHolder(binding.root){
            init {
                binding.toolbar2.inflateMenu(R.menu.product_menu)
            }
        }

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): MyHolder {
        val binding: CardViewBinding = CardViewBinding
            .inflate(LayoutInflater.from(context),parent,false)
        return MyHolder(binding)
    }

    override fun onBindViewHolder(
        holder: MyHolder,
        position: Int
    ) {
        val product: Product  = list[position]
        holder.binding.txtName.text = product.title
        Picasso.get().load(product.thumbnail)
            .into(holder.binding.imageProduct)
        holder.binding.toolbar2.title = product.category
    }

    override fun getItemCount(): Int {
        return list.size;
    }

    fun addProduct(product: Product) {
        list.add(product)
        // notifyDataSetChanged()
        notifyItemInserted(list.size-1)
    }


}