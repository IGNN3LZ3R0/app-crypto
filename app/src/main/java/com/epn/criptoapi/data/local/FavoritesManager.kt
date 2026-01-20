package com.epn.criptoapi.data.local

import android.content.Context
import android.content.SharedPreferences

class FavoritesManager(context: Context) {
	private val prefs: SharedPreferences = context.getSharedPreferences("favorites_prefs", Context.MODE_PRIVATE)

	fun getFavorites(): Set<String> = prefs.getStringSet("favorites", emptySet()) ?: emptySet()

	fun isFavorite(id: String): Boolean = getFavorites().contains(id)

	fun addFavorite(id: String) {
		val updated = getFavorites().toMutableSet().apply { add(id) }
		prefs.edit().putStringSet("favorites", updated).apply()
	}

	fun removeFavorite(id: String) {
		val updated = getFavorites().toMutableSet().apply { remove(id) }
		prefs.edit().putStringSet("favorites", updated).apply()
	}
}
