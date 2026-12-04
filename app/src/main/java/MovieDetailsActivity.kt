package com.example.film_description

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.film_description.databinding.ActivityMovieDetailsBinding

class MovieDetailsActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMovieDetailsBinding
    private var currentMovieId: Int = 1

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMovieDetailsBinding.inflate(layoutInflater)
        setContentView(binding.root)

        currentMovieId = intent.getIntExtra("MOVIE_ID", 1)
        showMovie(currentMovieId)

        binding.buttonSave.setOnClickListener {
            val movie = MovieRepository.getById(this, currentMovieId) ?: return@setOnClickListener
            MovieRepository.toggleSaved(this, movie)
            showBookmark()
        }

        binding.imageMovie.setOnClickListener {
            openNextMovie()
        }

        setupBottomNavigation(binding.navbarBottom)
    }

    private fun showMovie(movieId: Int) {
        currentMovieId = movieId
        val movie = MovieRepository.getById(this, movieId) ?: return

        binding.textTitle.text = movie.title
        binding.textYearCountry.text = movie.yearCountry
        binding.textSubtitle.text = movie.subtitle
        binding.textDetails.text = movie.details
        binding.textRating.text = movie.rating
        binding.imageMovie.setImageResource(movie.imageRes)
        binding.textDescription.text = movie.description
        showBookmark()
    }

    private fun showBookmark() {
        val isSaved = MovieRepository.isSaved(this, currentMovieId)
        val color = if (isSaved) 0xFFE6B800.toInt() else 0xFFFFFFFF.toInt()
        binding.buttonSave.setColorFilter(color)
    }

    private fun openNextMovie() {
        val allMovies = MovieRepository.getAll(this)
        if (allMovies.isEmpty()) return

        val currentIndex = allMovies.indexOfFirst { it.id == currentMovieId }
        val nextIndex = (currentIndex + 1) % allMovies.size
        val nextMovieId = allMovies[nextIndex].id

        startActivity(
            Intent(this, MovieDetailsActivity::class.java)
                .putExtra("MOVIE_ID", nextMovieId)
        )
    }
}


