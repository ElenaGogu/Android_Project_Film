/**
 * Базовый фрагмент для экранов со списком фильмов.
 * Содержит общий адаптер, обработку закладки и обновление списка при возвращении на экран.
 */

package com.example.film_description

import android.content.res.Configuration
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.RecyclerView

abstract class MovieListFragment : Fragment() {

    protected open val itemWidthDp: Int? = null

    protected val adapter: MovieAdapter by lazy {
        MovieAdapter(
            itemWidthDp = itemWidthDp,
            onClick = ::navigateToDetail,
            onBookmarkClick = ::onBookmarkClicked
        )
    }

    protected abstract fun navigateToDetail(movie: Movie)

    protected abstract fun showMovies()

    override fun onResume() {
        super.onResume()
        showMovies()
    }

    protected fun setupGrid(recyclerView: RecyclerView) {
        val isLandscape = resources.configuration.orientation == Configuration.ORIENTATION_LANDSCAPE
        recyclerView.layoutManager = GridLayoutManager(requireContext(), if (isLandscape) 4 else 2)
        recyclerView.adapter = adapter
    }

    private fun onBookmarkClicked(movie: Movie) {
        MovieRepository.toggleSaved(requireContext(), movie)
        showMovies()
    }
}
