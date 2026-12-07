/**
 * Каталог: все фильмы в виде сетки
 * (2 колонки в портретной ориентации, 4 в альбомной).
 * Фильм можно открыть или добавить в Watchlist.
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
import com.example.film_description.databinding.FragmentMoreMoviesBinding

class MoreMoviesFragment : Fragment() {

    private var _binding: FragmentMoreMoviesBinding? = null
    private val binding get() = _binding!!

    private lateinit var adapter: MovieAdapter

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

        val isLandscape = resources.configuration.orientation ==
                Configuration.ORIENTATION_LANDSCAPE

        adapter = MovieAdapter(
            onClick = { movie ->
                findNavController().navigate(
                    MoreMoviesFragmentDirections.actionMoreMoviesToDetail(movie.id)
                )
            },
            onBookmarkClick = { movie ->
                MovieRepository.toggleSaved(requireContext(), movie)
                showMovies()
            }
        )

        binding.recyclerViewAll.layoutManager =
            GridLayoutManager(requireContext(), if (isLandscape) 4 else 2)
        binding.recyclerViewAll.adapter = adapter
    }

    override fun onResume() {
        super.onResume()
        showMovies()
    }

    private fun showMovies() {
        adapter.submitList(MovieRepository.getAll(requireContext()))
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
