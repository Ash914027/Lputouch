package com.example.lputouch2



import android.os.Bundle
import android.view.View
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.PopupMenu

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Setup Notification Badge Icon
        val notificationBadge = findViewById<TextView>(R.id.notification_badge)
        val notificationIcon = findViewById<ImageView>(R.id.notification_icon)
        val menuImageView = findViewById<ImageView>(R.id.menuIcon)

        notificationIcon.setOnClickListener {
            Toast.makeText(this, "Notifications clicked!", Toast.LENGTH_SHORT).show()
            // Optionally clear notification count
            notificationBadge.visibility = View.GONE
        }

        menuImageView.setOnClickListener { view ->
            val popupMenu = PopupMenu(this, view)
            popupMenu.menuInflater.inflate(R.menu.menu_main, popupMenu.menu) // Inflate menu

            popupMenu.setOnMenuItemClickListener { item ->
                when (item.itemId) {
                    R.id.navigation_home -> {
                        Toast.makeText(this, "Home Clicked", Toast.LENGTH_SHORT).show()
                        true
                    }
                    R.id.navigation_dashboard -> {
                        Toast.makeText(this, "Dashboard Clicked", Toast.LENGTH_SHORT).show()
                        true
                    }
                    else -> false
                }
            }
            popupMenu.show()
        }
    }
}
