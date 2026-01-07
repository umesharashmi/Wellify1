package com.example.wellify

import android.content.Context
import androidx.core.content.edit
import androidx.preference.PreferenceManager
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken
import com.example.wellify.models.Mood
import com.example.wellify.models.Habit

object PrefHelper {

    private const val PREFS_NAME = "wellness_prefs"
    private const val KEY_HABITS = "key_habits"
    private const val KEY_MOODS = "key_moods"
    private const val KEY_HYDRATION_INTERVAL = "key_hydration_interval"

    private fun getPrefs(context: Context) =
        context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)

    // Habits
    fun saveHabits(context: Context, habits: List<Habit>) {
        val json = Gson().toJson(habits)
        getPrefs(context).edit { putString(KEY_HABITS, json) }
    }

    fun loadHabits(context: Context): MutableList<Habit> {
        val json = getPrefs(context).getString(KEY_HABITS, null)
        return if (json.isNullOrEmpty()) mutableListOf()
        else Gson().fromJson(json, object : TypeToken<MutableList<Habit>>() {}.type)
    }

    // Moods
    fun saveMoods(context: Context, moods: List<Mood>) {
        val json = Gson().toJson(moods)
        getPrefs(context).edit { putString(KEY_MOODS, json) }
    }

    fun loadMoods(context: Context): MutableList<Mood> {
        val json = getPrefs(context).getString(KEY_MOODS, null)
        return if (json.isNullOrEmpty()) mutableListOf()
        else Gson().fromJson(json, object : TypeToken<MutableList<Mood>>() {}.type)
    }



    // Hydration Interval
    fun saveHydrationInterval(context: Context, minutes: Int) {
        getPrefs(context).edit { putInt(KEY_HYDRATION_INTERVAL, minutes) }
    }

    fun getHydrationInterval(context: Context): Int {
        return getPrefs(context).getInt(KEY_HYDRATION_INTERVAL, 60) // default 60 mins
    }}