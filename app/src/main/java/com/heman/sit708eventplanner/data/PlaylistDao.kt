package com.heman.sit708eventplanner.data

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query

@Dao
interface PlaylistDao {
    @Insert
    suspend fun insert(video: PlaylistVideoEntity): Long

    @Query("SELECT * FROM playlist_videos WHERE userId = :userId ORDER BY id DESC")
    suspend fun getVideosForUser(userId: Long): List<PlaylistVideoEntity>
}
