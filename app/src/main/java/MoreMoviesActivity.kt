//package com.example.film_description
//
//import android.content.Intent
//import android.os.Bundle
//import androidx.appcompat.app.AppCompatActivity
//import androidx.recyclerview.widget.GridLayoutManager
//import com.example.film_description.databinding.ActivityMoreMoviesBinding
//
//class MoreMoviesActivity : AppCompatActivity() {
//
//    private lateinit var binding: ActivityMoreMoviesBinding
//    private lateinit var adapter: MovieAdapter
//
//    override fun onCreate(savedInstanceState: Bundle?) {
//        super.onCreate(savedInstanceState)
//        binding = ActivityMoreMoviesBinding.inflate(layoutInflater)
//        setContentView(binding.root)
//
//        adapter = MovieAdapter(
//            onClick = { movie -> openMovieDetails(movie.id) },
//            onBookmarkClick = { movie ->
//                MovieRepository.toggleSaved(this, movie)
//                showMovies()
//            }
//        )
//
//        binding.recyclerViewAll.layoutManager = GridLayoutManager(this, 2)
//        binding.recyclerViewAll.adapter = adapter
//
//        setupBottomNavigation(binding.navbarBottom)
//    }
//
//    override fun onResume() {
//        super.onResume()
//        showMovies()
//    }
//
//    private fun showMovies() {
//        adapter.submitList(MovieRepository.getAll(this))
//    }
//
//    private fun openMovieDetails(movieId: Int) {
//        startActivity(
//            Intent(this, MovieDetailsActivity::class.java)
//                .putExtra("MOVIE_ID", movieId)
//        )
//    }
//}



package com.example.film_description

import android.content.Intent
import android.content.res.Configuration
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.film_description.databinding.ActivityMoreMoviesBinding

class MoreMoviesActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMoreMoviesBinding
    private lateinit var adapter: MovieAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMoreMoviesBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val isLandscape = resources.configuration.orientation ==
                android.content.res.Configuration.ORIENTATION_LANDSCAPE

        adapter = MovieAdapter(
            onClick = { movie -> openMovieDetails(movie.id) },
            onBookmarkClick = { movie ->
                MovieRepository.toggleSaved(this, movie)
                showMovies()          // în Watchlist: showSavedMovies()
            }
        )

        binding.recyclerViewAll.layoutManager =
            GridLayoutManager(this, if (isLandscape) 4 else 2)
        binding.recyclerViewAll.adapter = adapter

        setupBottomNavigation(binding.navbarBottom)
    }


    override fun onResume() {
        super.onResume()
        showMovies()
    }

    private fun showMovies() {
        adapter.submitList(MovieRepository.getAll(this))
    }

    private fun openMovieDetails(movieId: Int) {
        startActivity(
            Intent(this, MovieDetailsActivity::class.java)
                .putExtra("MOVIE_ID", movieId)
        )
    }
}