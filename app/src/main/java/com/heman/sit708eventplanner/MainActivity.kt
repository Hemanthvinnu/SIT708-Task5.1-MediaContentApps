package com.heman.sit708eventplanner

import android.os.Bundle
import androidx.core.view.isVisible
import androidx.appcompat.app.AppCompatActivity
import androidx.navigation.fragment.NavHostFragment
import androidx.navigation.ui.AppBarConfiguration
import androidx.navigation.ui.setupWithNavController
import com.heman.sit708eventplanner.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val navHostFragment =
            supportFragmentManager.findFragmentById(R.id.nav_host_fragment) as NavHostFragment
        val navController = navHostFragment.navController
        binding.bottomNavigation.setupWithNavController(navController)

        val topLevelDestinations = setOf(
            R.id.dashboardFragment,
            R.id.sportsHomeFragment,
            R.id.bookmarksFragment,
            R.id.iStreamEntryFragment
        )
        AppBarConfiguration(topLevelDestinations)

        navController.addOnDestinationChangedListener { _, destination, _ ->
            binding.bottomNavigation.isVisible = destination.id !in setOf(
                R.id.loginFragment,
                R.id.signupFragment,
                R.id.storyDetailFragment,
                R.id.iStreamHomeFragment,
                R.id.playlistFragment
            )
        }
    }
}
