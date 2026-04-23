package com.heman.sit708eventplanner.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.heman.sit708eventplanner.data.PlaylistVideoEntity
import com.heman.sit708eventplanner.databinding.ItemPlaylistBinding

class PlaylistAdapter(
    private val onItemClick: (PlaylistVideoEntity) -> Unit
) : RecyclerView.Adapter<PlaylistAdapter.PlaylistViewHolder>() {

    private val videos = mutableListOf<PlaylistVideoEntity>()

    fun submitList(items: List<PlaylistVideoEntity>) {
        videos.clear()
        videos.addAll(items)
        notifyDataSetChanged()
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): PlaylistViewHolder {
        val binding = ItemPlaylistBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return PlaylistViewHolder(binding)
    }

    override fun onBindViewHolder(holder: PlaylistViewHolder, position: Int) {
        holder.bind(videos[position])
    }

    override fun getItemCount(): Int = videos.size

    inner class PlaylistViewHolder(
        private val binding: ItemPlaylistBinding
    ) : RecyclerView.ViewHolder(binding.root) {
        fun bind(video: PlaylistVideoEntity) {
            binding.videoTitle.text = video.videoTitle.ifBlank { "Saved YouTube video" }
            binding.videoUrl.text = video.url
            binding.root.setOnClickListener { onItemClick(video) }
        }
    }
}
