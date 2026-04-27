package com.example.printxpress.fragments

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.GridLayoutManager
import com.example.printxpress.R
import com.example.printxpress.adapters.Category
import com.example.printxpress.adapters.CategoryAdapter
import com.example.printxpress.databinding.FragmentCategoriesBinding

class CategoriesFragment : Fragment() {
    private var _binding: FragmentCategoriesBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = FragmentCategoriesBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val categories = listOf(
            Category("Business Cards", android.R.drawable.ic_menu_agenda),
            Category("Flyers & Posters", android.R.drawable.ic_menu_gallery),
            Category("Stationery", android.R.drawable.ic_menu_edit),
            Category("Invitations", android.R.drawable.ic_menu_myplaces),
            Category("Labels & Stickers", android.R.drawable.ic_menu_send),
            Category("Custom Apparel", android.R.drawable.ic_menu_slideshow)
        )

        binding.rvCategories.layoutManager = GridLayoutManager(requireContext(), 2)
        binding.rvCategories.adapter = CategoryAdapter(categories) { category ->
            Toast.makeText(requireContext(), "Clicked: ${category.name}", Toast.LENGTH_SHORT).show()
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
