package com.example.printxpress.activities

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.printxpress.adapters.NotificationAdapter
import com.example.printxpress.database.AppDatabase
import com.example.printxpress.databinding.ActivityNotificationsBinding
import com.example.printxpress.utils.SessionManager
import kotlinx.coroutines.launch

class NotificationsActivity : AppCompatActivity() {
    private lateinit var binding: ActivityNotificationsBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityNotificationsBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setSupportActionBar(binding.toolbar)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        binding.toolbar.setNavigationOnClickListener { finish() }

        val userId = SessionManager(this).getLoggedInUserId()
        val dao = AppDatabase.getInstance(this).notificationDao()

        binding.rvNotifications.layoutManager = LinearLayoutManager(this)
        
        lifecycleScope.launch {
            val notifications = dao.getByUser(userId)
            binding.rvNotifications.adapter = NotificationAdapter(notifications)
        }
    }
}
