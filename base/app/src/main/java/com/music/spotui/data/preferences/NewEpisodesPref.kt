package com.music.spotui.data.preferences

import android.content.Context
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue

/**
 * Settings > Library: the pinned "New episodes" row of the Library, shown on the main page of
 * "Your Library" when pinned by the user.
 */
object NewEpisodesPref {
    private const val PREF = "library_prefs"
    private const val KEY = "new_episodes_pinned"

    var pinned by mutableStateOf(false)
        private set

    fun init(context: Context) {
        pinned = context.getSharedPreferences(PREF, Context.MODE_PRIVATE).getBoolean(KEY, false)
    }

    fun set(context: Context, value: Boolean) {
        pinned = value
        context.getSharedPreferences(PREF, Context.MODE_PRIVATE).edit().putBoolean(KEY, value).apply()
    }
}
