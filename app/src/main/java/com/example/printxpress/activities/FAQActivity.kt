package com.example.printxpress.activities

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.printxpress.R

import android.content.Intent
import com.example.printxpress.databinding.ActivityFaqBinding

class FAQActivity : AppCompatActivity() {
    private lateinit var binding: ActivityFaqBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityFaqBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.btnContactSupport.setOnClickListener {
            startActivity(Intent(this, SupportActivity::class.java))
        }
    }
}
