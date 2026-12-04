package com.example.film_description

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.film_description.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private lateinit var adapter: MovieAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        adapter = MovieAdapter(
            itemWidthDp = 130,
            onClick = { movie -> openMovieDetails(movie.id) },
            onBookmarkClick = { movie ->
                MovieRepository.toggleSaved(this, movie)
                showMovies()
            })

        binding.recyclerViewMovies.layoutManager =
            LinearLayoutManager(this, LinearLayoutManager.HORIZONTAL, false)
        binding.recyclerViewMovies.adapter = adapter

        binding.btnMore.setOnClickListener {
            startActivity(Intent(this, MoreMoviesActivity::class.java))
        }

        setupBottomNavigation(binding.navbarBottom)
    }

    override fun onResume() {
        super.onResume()
        showMovies()
    }

    private fun showMovies() {
        adapter.submitList(MovieRepository.getAll(this).take(8))
    }

    private fun openMovieDetails(movieId: Int) {
        startActivity(
            Intent(this, MovieDetailsActivity::class.java).putExtra("MOVIE_ID", movieId)
        )
    }
}



