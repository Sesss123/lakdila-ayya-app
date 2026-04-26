package com.example.printxpress.fragments

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.printxpress.adapters.PromotionAdapter
import com.example.printxpress.database.AppDatabase
import com.example.printxpress.databinding.FragmentOffersBinding
import com.example.printxpress.repositories.PromotionRepository
import com.example.printxpress.utils.NotificationHelper
import kotlinx.coroutines.launch

class OffersFragment : Fragment() {
    private var _binding: FragmentOffersBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = FragmentOffersBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        val repo = PromotionRepository(AppDatabase.getInstance(requireContext()).promotionDao())

        binding.rvOffers.layoutManager = LinearLayoutManager(requireContext())
        viewLifecycleOwner.lifecycleScope.launch {
            binding.rvOffers.adapter = PromotionAdapter(repo.getAll())
        }

        binding.btnPromoNotification.setOnClickListener {
            NotificationHelper.showNotification(requireContext(), "New Promotion", "Check latest PrintXpress seasonal offers")
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
