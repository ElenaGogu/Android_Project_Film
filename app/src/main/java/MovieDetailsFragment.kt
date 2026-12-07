/**
 * Экран с подробной информацией о фильме.
 * Получает movieId через Safe Args и позволяет сохранить фильм.
 * Нажатие на постер открывает следующий фильм.
 */

package com.example.film_description

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import androidx.navigation.fragment.navArgs
import com.example.film_description.databinding.FragmentMovieDetailsBinding

class MovieDetailsFragment : Fragment() {

    private var _binding: FragmentMovieDetailsBinding? = null
    private val binding get() = _binding!!

    private val args: MovieDetailsFragmentArgs by navArgs()
    private val movieId: Int get() = args.movieId

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentMovieDetailsBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        showMovie()

        binding.buttonSave.setOnClickListener {
            val movie = MovieRepository.getById(requireContext(), movieId)
                ?: return@setOnClickListener
            MovieRepository.toggleSaved(requireContext(), movie)
            showBookmark()
        }

        binding.imageMovie.setOnClickListener {
            openNextMovie()
        }
    }

    private fun showMovie() = with(binding) {
        val movie = MovieRepository.getById(requireContext(), movieId) ?: return
        textTitle.text = movie.title
        textYearCountry.text = movie.yearCountry
        textSubtitle.text = movie.subtitle
        textDetails.text = movie.details
        textRating.text = movie.rating
        imageMovie.setImageResource(movie.imageRes)
        textDescription.text = movie.description
        showBookmark()
    }

    private fun showBookmark() {
        val isSaved = MovieRepository.isSaved(requireContext(), movieId)
        val color = if (isSaved) 0xFFE6B800.toInt() else 0xFFFFFFFF.toInt()
        binding.buttonSave.setColorFilter(color)
    }

    private fun openNextMovie() {
        val allMovies = MovieRepository.getAll(requireContext())
        if (allMovies.isEmpty()) return

        val currentIndex = allMovies.indexOfFirst { it.id == movieId }
        val nextIndex = (currentIndex + 1) % allMovies.size
        val nextMovieId = allMovies[nextIndex].id

        findNavController().navigate(
            MovieDetailsFragmentDirections.actionDetailToDetail(nextMovieId)
        )
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}


