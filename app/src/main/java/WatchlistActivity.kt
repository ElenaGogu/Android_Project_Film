package com.example.film_description

import android.content.Intent
import android.content.res.Configuration
import android.os.Bundle
import android.view.View
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.GridLayoutManager
import com.example.film_description.databinding.ActivityMoreMoviesBinding

class WatchlistActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMoreMoviesBinding
    private lateinit var adapter: MovieAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMoreMoviesBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.textHeader.text = "Watchlist"

        val isLandscape = resources.configuration.orientation ==
                Configuration.ORIENTATION_LANDSCAPE

        adapter = MovieAdapter(
            onClick = { movie -> openMovieDetails(movie.id) },
            onBookmarkClick = { movie ->
                MovieRepository.toggleSaved(this, movie)
                showSavedMovies()
            }
        )

        binding.recyclerViewAll.layoutManager =
            GridLayoutManager(this, if (isLandscape) 4 else 2)
        binding.recyclerViewAll.adapter = adapter

        setupBottomNavigation(binding.navbarBottom)
    }

    override fun onResume() {
        super.onResume()
        showSavedMovies()
    }

    private fun showSavedMovies() {
        val savedMovies = MovieRepository.getAll(this).filter { it.saved }
        adapter.submitList(savedMovies)
        binding.textEmpty.visibility = if (savedMovies.isEmpty()) View.VISIBLE else View.GONE
    }

    private fun openMovieDetails(movieId: Int) {
        startActivity(
            Intent(this, MovieDetailsActivity::class.java)
                .putExtra("MOVIE_ID", movieId)
        )
    }
}