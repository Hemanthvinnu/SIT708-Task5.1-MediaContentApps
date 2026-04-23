package com.heman.sit708eventplanner.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.heman.sit708eventplanner.databinding.ItemStoryFeaturedBinding
import com.heman.sit708eventplanner.databinding.ItemStoryLatestBinding
import com.heman.sit708eventplanner.model.SportsStory

class StoryAdapter(
    private val featured: Boolean,
    private val onStoryClick: (SportsStory) -> Unit
) : RecyclerView.Adapter<RecyclerView.ViewHolder>() {

    private val stories = ArrayList<SportsStory>()

    fun submitList(items: List<SportsStory>) {
        stories.clear()
        stories.addAll(items)
        notifyDataSetChanged()
    }

    override fun getItemCount(): Int {
        return stories.size
    }

    override fun getItemViewType(position: Int): Int {
        return if (featured) {
            1
        } else {
            2
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): RecyclerView.ViewHolder {
        val inflater = LayoutInflater.from(parent.context)

        return if (viewType == 1) {
            val binding = ItemStoryFeaturedBinding.inflate(inflater, parent, false)
            FeaturedViewHolder(binding)
        } else {
            val binding = ItemStoryLatestBinding.inflate(inflater, parent, false)
            LatestViewHolder(binding)
        }
    }

    override fun onBindViewHolder(holder: RecyclerView.ViewHolder, position: Int) {
        val story = stories[position]

        if (holder is FeaturedViewHolder) {
            holder.bind(story)
        }

        if (holder is LatestViewHolder) {
            holder.bind(story)
        }
    }

    inner class FeaturedViewHolder(
        private val binding: ItemStoryFeaturedBinding
    ) : RecyclerView.ViewHolder(binding.root) {

        fun bind(story: SportsStory) {
            binding.storyImage.setImageResource(story.imageRes)
            binding.storyCategory.text = story.category
            binding.storyTitle.text = story.title

            binding.root.setOnClickListener {
                onStoryClick(story)
            }
        }
    }

    inner class LatestViewHolder(
        private val binding: ItemStoryLatestBinding
    ) : RecyclerView.ViewHolder(binding.root) {

        fun bind(story: SportsStory) {
            binding.storyImage.setImageResource(story.imageRes)
            binding.storyCategory.text = story.category
            binding.storyTitle.text = story.title
            binding.storyDescription.text = story.description

            binding.root.setOnClickListener {
                onStoryClick(story)
            }
        }
    }
}
