/**
 * Адаптер RecyclerView для карточек фильмов.
 * Используется на главном экране, в каталоге и в Watchlist.
 * DiffUtil обновляет только изменившиеся элементы.
 */

package com.example.film_description

import android.content.res.ColorStateList
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView

import com.example.film_description.databinding.ItemMovieBinding

class MovieAdapter(
    private val itemWidthDp: Int? = null,
    private val onClick: (Movie) -> Unit,

    private val landscapeCards: Float = 5.2f,
    private val onBookmarkClick: (Movie) -> Unit
) : ListAdapter<Movie, MovieAdapter.MovieViewHolder>(MovieDiffCallback) {

    object MovieDiffCallback : DiffUtil.ItemCallback<Movie>() {
        override fun areItemsTheSame(oldItem: Movie, newItem: Movie) =
            oldItem.id == newItem.id

        override fun areContentsTheSame(oldItem: Movie, newItem: Movie) =
            oldItem == newItem
    }

    class MovieViewHolder(
        private val binding: ItemMovieBinding,
        onItemClick: (Int) -> Unit,
        onBookmark: (Int) -> Unit
    ) : RecyclerView.ViewHolder(binding.root) {

        init {
            binding.root.setOnClickListener {
                val position = bindingAdapterPosition
                if (position != RecyclerView.NO_POSITION) onItemClick(position)
            }
            binding.btnBookmark.setOnClickListener {
                val position = bindingAdapterPosition
                if (position != RecyclerView.NO_POSITION) onBookmark(position)
            }
        }

        fun bind(movie: Movie) = with(binding) {
            imgMovie.setImageResource(movie.imageRes)
            textTitle.text = movie.title
            textYear.text = movie.year
            textRating.text = movie.rating
            btnBookmark.imageTintList = ColorStateList.valueOf(
                if (movie.saved) 0xFFE6B800.toInt() else 0xFFFFFFFF.toInt()
            )
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): MovieViewHolder {
        val binding = ItemMovieBinding.inflate(
            LayoutInflater.from(parent.context), parent, false
        )

        val density = parent.context.resources.displayMetrics.density

        if (itemWidthDp != null) {
            val screenDp = parent.context.resources.displayMetrics.widthPixels / density

            val isLandscape =
                parent.context.resources.configuration.orientation == android.content.res.Configuration.ORIENTATION_LANDSCAPE
            val visibleCards = if (isLandscape) landscapeCards else 2.7f
            val widthDp = (screenDp - 40f) / visibleCards

            binding.root.layoutParams = RecyclerView.LayoutParams(
                (widthDp * density).toInt(),
                ViewGroup.LayoutParams.WRAP_CONTENT
            )
        } else {
            val pad = (6 * density).toInt()
            binding.root.setPadding(pad, pad, pad, pad)
        }

        return MovieViewHolder(
            binding,
            onItemClick = { position -> onClick(getItem(position)) },
            onBookmark = { position -> onBookmarkClick(getItem(position)) }
        )
    }

    override fun onBindViewHolder(holder: MovieViewHolder, position: Int) =
        holder.bind(getItem(position))
}