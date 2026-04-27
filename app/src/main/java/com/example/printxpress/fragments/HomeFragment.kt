package com.example.printxpress.fragments

import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.printxpress.R
import com.example.printxpress.activities.GuidelinesActivity
import com.example.printxpress.activities.SupportActivity
import com.example.printxpress.adapters.ProductAdapter
import com.example.printxpress.database.AppDatabase
import com.example.printxpress.databinding.FragmentHomeBinding
import com.example.printxpress.repositories.ProductRepository
import com.google.android.material.bottomnavigation.BottomNavigationView
import kotlinx.coroutines.launch

class HomeFragment : Fragment() {
    private var _binding: FragmentHomeBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = FragmentHomeBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        binding.rvPopular.layoutManager = LinearLayoutManager(requireContext(), LinearLayoutManager.HORIZONTAL, false)

        val repo = ProductRepository(AppDatabase.getInstance(requireContext()).productDao())
        viewLifecycleOwner.lifecycleScope.launch {
            val products = repo.getAll().take(5)
            binding.rvPopular.adapter = ProductAdapter(products)
        }

        binding.btnOrdersCard.setOnClickListener {
            val nav = requireActivity().findViewById<BottomNavigationView>(R.id.bottomNav)
            nav.selectedItemId = R.id.nav_orders
        }

        binding.btnGuidelinesCard.setOnClickListener { startActivity(Intent(requireContext(), GuidelinesActivity::class.java)) }
        binding.btnSupportCard.setOnClickListener { startActivity(Intent(requireContext(), SupportActivity::class.java)) }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
