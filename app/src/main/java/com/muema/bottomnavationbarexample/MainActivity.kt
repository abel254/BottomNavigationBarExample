package com.muema.bottomnavationbarexample

import android.app.Fragment
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.muema.bottomnavationbarexample.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)


        val homeFragement = HomeFragement()
        val hotelFragment = HotelFragment()
        val ticketFragment = TickeFragment()
        val restaurantFragment = RestaurantFragment()
        val mapFragement = MapFragment()


        setFragment(homeFragement)


        binding.navView.setOnItemSelectedListener {

            when (it.itemId) {
                R.id.home -> {
                    setFragment(homeFragement)
                }

                R.id.hotel -> {
                    setFragment(hotelFragment)
                }

                R.id.ticket -> {
                    setFragment(ticketFragment)
                }

                R.id.restaurants -> {
                    setFragment(restaurantFragment)
                }

                R.id.map -> {
                    setFragment(mapFragement)
                }
            }
            true
        }


        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }

    private fun setFragment(fragement: androidx.fragment.app.Fragment) {

        supportFragmentManager.beginTransaction().apply {
            replace(R.id.fl_wrapper, fragement)
            commit()
        }
    }
}