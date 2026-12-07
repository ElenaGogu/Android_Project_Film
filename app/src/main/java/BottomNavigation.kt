/**
 * Логика нижней панели навигации (разметка: res/layout/navbar_bottom.xml).
 * Кнопки Back, Home, Watchlist и Catalog управляют переходами через NavController.
 * Активный раздел подсвечивается жёлтым, в том числе на экране фильма.
 */

package com.example.film_description

import android.content.res.ColorStateList
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.navigation.NavController
import androidx.navigation.navOptions
import com.example.film_description.databinding.NavbarBottomBinding

private const val COLOR_ACTIVE = 0xFFE6B800.toInt()   // galben
private const val COLOR_INACTIVE = 0xFFFFFFFF.toInt() // alb

fun NavController.navigateToTab(destinationId: Int) {
    if (currentDestination?.id == destinationId) return
    navigate(
        destinationId,
        null,
        navOptions {
            popUpTo(R.id.homeFragment) { inclusive = false }
            launchSingleTop = true
        }
    )
}

fun AppCompatActivity.setupBottomNavigation(
    navbar: NavbarBottomBinding,
    navController: NavController
) {
    navbar.navBack.setOnClickListener {
        if (!navController.popBackStack()) finish()
    }
    navbar.navHome.setOnClickListener {
        navController.popBackStack(R.id.homeFragment, false)
    }
    navbar.navWatchlist.setOnClickListener {
        navController.navigateToTab(R.id.watchlistFragment)
    }
    navbar.navCatalog.setOnClickListener {
        navController.navigateToTab(R.id.moreMoviesFragment)
    }

    navController.addOnDestinationChangedListener { _, _, _ ->
        fun isOpen(id: Int) = runCatching { navController.getBackStackEntry(id) }.isSuccess

        val isWatchlist = isOpen(R.id.watchlistFragment)
        val isCatalog = isOpen(R.id.moreMoviesFragment)
        val isHome = !isWatchlist && !isCatalog

        navbar.iconNavHome.tint(isHome)
        navbar.labelNavHome.tint(isHome)
        navbar.iconNavWatchlist.tint(isWatchlist)
        navbar.labelNavWatchlist.tint(isWatchlist)
        navbar.iconNavCatalog.tint(isCatalog)
        navbar.labelNavCatalog.tint(isCatalog)
    }
}

private fun ImageView.tint(active: Boolean) {
    imageTintList = ColorStateList.valueOf(if (active) COLOR_ACTIVE else COLOR_INACTIVE)
}

private fun TextView.tint(active: Boolean) {
    setTextColor(if (active) COLOR_ACTIVE else COLOR_INACTIVE)
}