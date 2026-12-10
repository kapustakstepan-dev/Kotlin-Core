package com.example.concesionario.activity

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.concesionario.R
import com.example.concesionario.data.DataSet
import com.example.concesionario.databinding.ActivityDetailBinding
import com.example.concesionario.model.Marca
import com.example.concesionario.model.Model
import com.squareup.picasso.Picasso

class DetailActivity : AppCompatActivity() {
    private lateinit var binding: ActivityDetailBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        binding = ActivityDetailBinding.inflate(layoutInflater)
        super.onCreate(savedInstanceState)
        setContentView(binding.root)
        getExtra()
    }


    fun getExtra(){
        if (intent.getSerializableExtra("model")!=null){
            var model = intent.getSerializableExtra("model") as Model

            binding.txtNameMarca.text = "Modelo:" + model.name
            binding.txtPrice.text = "Precio: ${model.price} euros"
            binding.txtCV.text = "Caballos: ${model.cv} cv"
            binding.txtDesription.text = "Description: "+ model.description
            binding.txtType.text = "Type: "+ model.type

            val marca: Marca? = DataSet.listaMarca.find { it.name.equals(model.marca,ignoreCase = true) }
            Picasso.get().load(model.image).placeholder(R.drawable.cars).into(binding.imageModel)
            binding.imageMarca.setImageResource(marca!!.logo)
        }


    }




}