/**
 * Список сохранённых фильмов.
 * Показываются только фильмы с отметкой saved; если их нет, выводится сообщение.
 * Список обновляется при возвращении на экран (onResume).
 */

package com.example.film_description

import android.content.res.Configuration
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.GridLayoutManager
import com.example.film_description.databinding.FragmentWatchlistBinding

class WatchlistFragment : Fragment() {

    private var _binding: FragmentWatchlistBinding? = null
    private val binding get() = _binding!!

    private lateinit var adapter: MovieAdapter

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

        val isLandscape = resources.configuration.orientation ==
                Configuration.ORIENTATION_LANDSCAPE

        adapter = MovieAdapter(
            onClick = { movie ->
                findNavController().navigate(
                    WatchlistFragmentDirections.actionWatchlistToDetail(movie.id)
                )
            },
            onBookmarkClick = { movie ->
                MovieRepository.toggleSaved(requireContext(), movie)
                showSavedMovies()
            }
        )

        binding.recyclerViewAll.layoutManager =
            GridLayoutManager(requireContext(), if (isLandscape) 4 else 2)
        binding.recyclerViewAll.adapter = adapter
    }

    override fun onResume() {
        super.onResume()
        showSavedMovies()
    }

    private fun showSavedMovies() {
        val savedMovies = MovieRepository.getAll(requireContext()).filter { it.saved }
        adapter.submitList(savedMovies)
        binding.textEmpty.visibility = if (savedMovies.isEmpty()) View.VISIBLE else View.GONE
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}