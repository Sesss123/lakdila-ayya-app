package com.example.printxpress.fragments

import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.printxpress.activities.OrderDetailsActivity
import com.example.printxpress.adapters.OrderAdapter
import com.example.printxpress.database.AppDatabase
import com.example.printxpress.databinding.FragmentMyOrdersBinding
import com.example.printxpress.repositories.OrderRepository
import com.example.printxpress.utils.SessionManager
import kotlinx.coroutines.launch

import com.google.android.material.bottomnavigation.BottomNavigationView

class MyOrdersFragment : Fragment() {
    private var _binding: FragmentMyOrdersBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = FragmentMyOrdersBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        val userId = SessionManager(requireContext()).getLoggedInUserId()
        val repo = OrderRepository(AppDatabase.getInstance(requireContext()).orderDao())

        binding.rvMyOrders.layoutManager = LinearLayoutManager(requireContext())
        
        binding.btnExplore.setOnClickListener {
            // Correct way to navigate to Categories tab
            val nav = requireActivity().findViewById<BottomNavigationView>(R.id.bottomNav)
            nav.selectedItemId = R.id.nav_categories
        }

        viewLifecycleOwner.lifecycleScope.launch {
            val orders = repo.getOrdersByUser(userId)
            if (orders.isEmpty()) {
                binding.rvMyOrders.visibility = View.GONE
                binding.llEmptyState.visibility = View.VISIBLE
            } else {
                binding.rvMyOrders.visibility = View.VISIBLE
                binding.llEmptyState.visibility = View.GONE
                binding.rvMyOrders.adapter = OrderAdapter(orders) { order ->
                    startActivity(Intent(requireContext(), OrderDetailsActivity::class.java).apply {
                        putExtra("order_id", order.id)
                    })
                }
            }
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
