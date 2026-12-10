package com.example.productos.activity

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.productos.R
import com.example.productos.databinding.CardViewBinding

class CardView : AppCompatActivity() {
    private lateinit var binding: CardViewBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = CardViewBinding.inflate(layoutInflater)
        setContentView(binding.root)

    }
}