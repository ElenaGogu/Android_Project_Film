/**
 * Главный экран: горизонтальный список из первых 8 фильмов.
 * Нажатие на карточку открывает экран фильма (movieId передаётся через Safe Args).
 * Кнопка More ведёт в каталог.
 */

package com.example.film_description

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.film_description.databinding.FragmentHomeBinding

class HomeFragment : MovieListFragment() {

    private var _binding: FragmentHomeBinding? = null
    private val binding get() = _binding!!

    override val itemWidthDp = 130

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentHomeBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        binding.recyclerViewMovies.layoutManager =
            LinearLayoutManager(requireContext(), LinearLayoutManager.HORIZONTAL, false)
        binding.recyclerViewMovies.adapter = adapter

        binding.btnMore.setOnClickListener {
            findNavController().navigateToTab(R.id.moreMoviesFragment)
        }
    }

    override fun onResume() {
        super.onResume()
        binding.scrollView.post { _binding?.scrollView?.scrollTo(0, 0) }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }

    override fun showMovies() {
        adapter.submitList(MovieRepository.getAll(requireContext()).take(8))
    }

    override fun navigateToDetail(movie: Movie) {
        findNavController().navigate(
            HomeFragmentDirections.actionHomeToDetail(movie.id)
        )
    }
}
