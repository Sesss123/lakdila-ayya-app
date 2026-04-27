package com.example.printxpress.activities

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.fragment.app.Fragment
import com.example.printxpress.R
import com.example.printxpress.databinding.ActivityMainBinding
import com.example.printxpress.fragments.CategoriesFragment
import com.example.printxpress.fragments.HomeFragment
import com.example.printxpress.fragments.OffersFragment
import com.example.printxpress.fragments.OrdersFragment
import com.example.printxpress.fragments.ProfileFragment

import android.content.Intent

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.btnCart.setOnClickListener {
            startActivity(Intent(this, CartActivity::class.java))
        }

        replaceFragment(HomeFragment())

        binding.bottomNav.setOnItemSelectedListener {
            when (it.itemId) {
                R.id.nav_home -> replaceFragment(HomeFragment())
                R.id.nav_categories -> replaceFragment(CategoriesFragment())
                R.id.nav_orders -> replaceFragment(OrdersFragment())
                R.id.nav_offers -> replaceFragment(OffersFragment())
                R.id.nav_profile -> replaceFragment(ProfileFragment())
            }
            true
        }
    }

    private fun replaceFragment(fragment: Fragment) {
        supportFragmentManager.beginTransaction()
            .replace(R.id.fragmentContainer, fragment)
            .commit()
    }
}
