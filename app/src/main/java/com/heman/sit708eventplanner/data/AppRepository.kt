package com.heman.sit708eventplanner.data

import android.content.Context

class AppRepository(context: Context) {
    private val database = AppDatabase.getInstance(context)

    suspend fun register(fullName: String, username: String, password: String): String? {
        val existingUser = database.userDao().findByUsername(username)
        if (existingUser != null) {
            return "Username already exists."
        }

        database.userDao().insert(
            UserEntity(
                fullName = fullName,
                username = username,
                password = password
            )
        )

        return null
    }

    suspend fun login(username: String, password: String): UserEntity? {
        return database.userDao().login(username, password)
    }

    suspend fun addVideo(userId: Long, url: String, videoTitle: String) {
        database.playlistDao().insert(
            PlaylistVideoEntity(
                userId = userId,
                url = url,
                videoTitle = videoTitle
            )
        )
    }

    suspend fun getPlaylist(userId: Long): List<PlaylistVideoEntity> {
        return database.playlistDao().getVideosForUser(userId)
    }

    suspend fun addBookmark(bookmark: BookmarkEntity) {
        database.bookmarkDao().insert(bookmark)
    }

    suspend fun removeBookmark(storyId: Int) {
        database.bookmarkDao().deleteByStoryId(storyId)
    }

    suspend fun getBookmarks(): List<BookmarkEntity> {
        return database.bookmarkDao().getAllBookmarks()
    }

    suspend fun isBookmarked(storyId: Int): Boolean {
        return database.bookmarkDao().isBookmarked(storyId)
    }
}
