/**
 * Каталог: все фильмы в виде сетки
 * (2 колонки в портретной ориентации, 4 в альбомной).
 * Фильм можно открыть или добавить в Watchlist.
 */

package com.example.film_description

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.navigation.fragment.findNavController
import com.example.film_description.databinding.FragmentMoreMoviesBinding

class MoreMoviesFragment : MovieListFragment() {

    private var _binding: FragmentMoreMoviesBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentMoreMoviesBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        setupGrid(binding.recyclerViewAll)
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }

    override fun showMovies() {
        adapter.submitList(MovieRepository.getAll(requireContext()))
    }

    override fun navigateToDetail(movie: Movie) {
        findNavController().navigate(
            MoreMoviesFragmentDirections.actionMoreMoviesToDetail(movie.id)
        )
    }
}
