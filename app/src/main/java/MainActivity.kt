/**
 * Единственная Activity приложения: хост для NavHostFragment и нижней панели навигации.
 * Экраны и переходы между ними описаны в res/navigation/nav_graph.xml.
 * Здесь же настраивается положение панели в альбомной ориентации,
 * запрашивается разрешение на уведомления и выводится FCM-токен.
 */

package com.example.film_description

import android.Manifest
import android.content.pm.PackageManager
import android.content.res.Configuration
import android.os.Build
import android.os.Bundle
import android.util.Log
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import androidx.constraintlayout.widget.ConstraintLayout
import androidx.core.content.ContextCompat
import androidx.core.view.doOnLayout
import androidx.core.view.updateLayoutParams
import androidx.navigation.fragment.NavHostFragment
import com.example.film_description.databinding.ActivityMainBinding
import com.google.firebase.messaging.FirebaseMessaging

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    private val requestNotificationPermission =
        registerForActivityResult(ActivityResultContracts.RequestPermission()) { isGranted ->
            Log.d("FCM", "Notification permission granted = $isGranted")
        }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val navHost = supportFragmentManager
            .findFragmentById(R.id.navHostFragment) as NavHostFragment

        setupBottomNavigation(binding.navbarBottom, navHost.navController)
        navHost.navController.addOnDestinationChangedListener { _, destination, _ ->
            adjustNavbar(destination.id == R.id.movieDetailsFragment)
        }

        askNotificationPermission()

        FirebaseMessaging.getInstance().token
            .addOnSuccessListener { token ->
                Log.d("FCM", "MY_APP_TOKEN = $token")
            }
            .addOnFailureListener { e ->
                Log.e("FCM", "Failed to get token", e)
            }
    }

    private fun adjustNavbar(isDetails: Boolean) {
        binding.root.doOnLayout { root ->
            val isLandscape =
                resources.configuration.orientation == Configuration.ORIENTATION_LANDSCAPE
            val special = isDetails && isLandscape
            val density = resources.displayMetrics.density
            fun dp(value: Int) = (value * density).toInt()

            //ABOVE the navbar
//            binding.navHostFragment.updateLayoutParams<ConstraintLayout.LayoutParams> {
//                bottomToTop =
//                    if (special) ConstraintLayout.LayoutParams.UNSET else R.id.navbarBottom
//                bottomToBottom =
//                    if (special) ConstraintLayout.LayoutParams.PARENT_ID
//                    else ConstraintLayout.LayoutParams.UNSET
//            }

            // UNDER
            binding.navHostFragment.updateLayoutParams<ConstraintLayout.LayoutParams> {
                bottomToTop =
                    if (isLandscape) ConstraintLayout.LayoutParams.UNSET else R.id.navbarBottom
                bottomToBottom =
                    if (isLandscape) ConstraintLayout.LayoutParams.PARENT_ID
                    else ConstraintLayout.LayoutParams.UNSET
            }



            val posterWidth = (root.height - dp(48)) * 2 / 3
            val sideMargin = if (isLandscape) root.width / 5 else dp(16)

            binding.navbarBottom.root.updateLayoutParams<ConstraintLayout.LayoutParams> {
                marginStart = if (special) dp(24) + posterWidth + dp(24) else sideMargin
                marginEnd = if (special) dp(64) else sideMargin
            }

        }
    }

    private fun askNotificationPermission() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            if (ContextCompat.checkSelfPermission(this, Manifest.permission.POST_NOTIFICATIONS)
                != PackageManager.PERMISSION_GRANTED
            ) {
                requestNotificationPermission.launch(Manifest.permission.POST_NOTIFICATIONS)
            }
        }
    }
}


