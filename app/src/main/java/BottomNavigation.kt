package com.example.film_description

import android.app.Activity
import android.content.Intent
import com.example.film_description.databinding.ActivityNavbarBottomBinding

fun Activity.setupBottomNavigation(navbar: ActivityNavbarBottomBinding) {

    navbar.navBack.setOnClickListener {
        finish()
    }

    navbar.navHome.setOnClickListener {
        startActivity(
            Intent(this, MainActivity::class.java).apply {
                flags = Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_SINGLE_TOP
            }
        )
    }

    navbar.navWatchlist.setOnClickListener {
        startActivity(Intent(this, WatchlistActivity::class.java))
    }

    navbar.navCatalog.setOnClickListener {
        startActivity(Intent(this, MoreMoviesActivity::class.java))
    }
}