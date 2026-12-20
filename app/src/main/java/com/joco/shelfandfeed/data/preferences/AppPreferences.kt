package com.joco.shelfandfeed.data.preferences

import android.content.Context
import dagger.hilt.android.qualifiers.ApplicationContext
import javax.inject.Inject

class AppPreferences @Inject constructor(
    @ApplicationContext context: Context
) {
    private val preferences =
        context.getSharedPreferences("app_preferences", Context.MODE_PRIVATE)

    fun isFirstLaunch(): Boolean {
        return preferences.getBoolean("is_first_launch", true)
    }

    fun markFirstLaunchCompleted() {
        preferences.edit()
            .putBoolean("is_first_launch", false)
            .apply()
    }
}