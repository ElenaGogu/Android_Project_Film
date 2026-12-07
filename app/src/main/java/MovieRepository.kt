/**
 * Модель фильма и репозиторий данных.
 * Фильмы читаются из assets/movies.json,
 * отметки о сохранении хранятся в SharedPreferences.
 */

package com.example.film_description

import android.content.Context
import org.json.JSONArray

data class Movie(
    val id: Int,
    val title: String,
    val year: String,
    val rating: String,
    val imageRes: Int,
    val yearCountry: String,
    val subtitle: String,
    val details: String,
    val description: String,
    val saved: Boolean = false
)

object MovieRepository {

    private const val PREFS_NAME = "film_prefs"

    fun getAll(context: Context): List<Movie> {
        val prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
        val json = context.assets.open("movies.json").bufferedReader().use { it.readText() }
        val array = JSONArray(json)

        return List(array.length()) { index ->
            val obj = array.getJSONObject(index)
            val id = obj.getInt("id")
            val imageRes = context.resources.getIdentifier(
                obj.getString("image"), "drawable", context.packageName
            )
            Movie(
                id = id,
                title = obj.getString("title"),
                year = obj.getString("year"),
                rating = obj.getString("rating"),
                imageRes = if (imageRes != 0) imageRes else R.drawable.img_hoppers,
                yearCountry = obj.getString("yearCountry"),
                subtitle = obj.getString("subtitle"),
                details = obj.getString("details"),
                description = obj.getString("description"),
                saved = prefs.getBoolean("film_$id", false)
            )
        }
    }

    fun getById(context: Context, id: Int): Movie? =
        getAll(context).firstOrNull { it.id == id }

    fun isSaved(context: Context, id: Int): Boolean =
        context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
            .getBoolean("film_$id", false)

    fun toggleSaved(context: Context, movie: Movie) {
        val prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
        val newValue = !isSaved(context, movie.id)
        prefs.edit().putBoolean("film_${movie.id}", newValue).apply()
    }
}