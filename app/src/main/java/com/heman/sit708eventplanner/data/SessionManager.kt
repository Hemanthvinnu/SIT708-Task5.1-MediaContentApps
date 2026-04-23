package com.heman.sit708eventplanner.data

import android.content.Context

class SessionManager(context: Context) {
    private val prefs = context.getSharedPreferences("istream_session", Context.MODE_PRIVATE)

    fun saveLoggedInUser(userId: Long, fullName: String) {
        prefs.edit()
            .putLong(KEY_USER_ID, userId)
            .putString(KEY_FULL_NAME, fullName)
            .apply()
    }

    fun getLoggedInUserId(): Long = prefs.getLong(KEY_USER_ID, NO_USER)

    fun getLoggedInUserName(): String = prefs.getString(KEY_FULL_NAME, "") ?: ""

    fun isLoggedIn(): Boolean = getLoggedInUserId() != NO_USER

    fun clearSession() {
        prefs.edit().clear().apply()
    }

    companion object {
        private const val KEY_USER_ID = "user_id"
        private const val KEY_FULL_NAME = "full_name"
        private const val NO_USER = -1L
    }
}
