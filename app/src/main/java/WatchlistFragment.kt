/**
 * Список сохранённых фильмов.
 * Показываются только фильмы с отметкой saved; если их нет, выводится сообщение.
 * Список обновляется при возвращении на экран (onResume).
 */

package com.example.film_description

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.core.view.isGone
import androidx.navigation.fragment.findNavController
import com.example.film_description.databinding.FragmentWatchlistBinding

class WatchlistFragment : MovieListFragment() {

    private var _binding: FragmentWatchlistBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentWatchlistBinding.inflate(inflater, container, false)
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
        val savedMovies = MovieRepository.getAll(requireContext()).filter { it.saved }
        adapter.submitList(savedMovies)
        binding.textEmpty.isGone = savedMovies.isEmpty()
    }

    override fun navigateToDetail(movie: Movie) {
        findNavController().navigate(
            WatchlistFragmentDirections.actionWatchlistToDetail(movie.id)
        )
    }
}
