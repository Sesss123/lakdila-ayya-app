package com.example.printxpress.fragments

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.printxpress.adapters.ProductAdapter
import com.example.printxpress.database.AppDatabase
import com.example.printxpress.databinding.FragmentProductListBinding
import com.example.printxpress.repositories.ProductRepository
import kotlinx.coroutines.launch

class ProductListFragment : Fragment() {
    private var _binding: FragmentProductListBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = FragmentProductListBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        val repo = ProductRepository(AppDatabase.getInstance(requireContext()).productDao())
        binding.rvProducts.layoutManager = LinearLayoutManager(requireContext())
        viewLifecycleOwner.lifecycleScope.launch {
            binding.rvProducts.adapter = ProductAdapter(repo.getAll())
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
