package com.heman.sit708eventplanner.ui

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.core.os.bundleOf
import androidx.fragment.app.Fragment
import androidx.lifecycle.lifecycleScope
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import com.heman.sit708eventplanner.R
import com.heman.sit708eventplanner.adapter.StoryAdapter
import com.heman.sit708eventplanner.content.SportsContent
import com.heman.sit708eventplanner.data.AppRepository
import com.heman.sit708eventplanner.data.BookmarkEntity
import com.heman.sit708eventplanner.databinding.FragmentStoryDetailBinding
import com.heman.sit708eventplanner.model.SportsStory
import kotlinx.coroutines.launch

class StoryDetailFragment : Fragment() {

    private var _binding: FragmentStoryDetailBinding? = null
    private val binding get() = _binding!!

    private lateinit var repository: AppRepository
    private lateinit var relatedAdapter: StoryAdapter
    private var storyId: Int = -1

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        repository = AppRepository(requireContext())
        storyId = arguments?.getInt("storyId") ?: -1
    }

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentStoryDetailBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        relatedAdapter = StoryAdapter(false) { story ->
            openRelatedStory(story)
        }

        val story = SportsContent.findStory(storyId)
        if (story == null) {
            Toast.makeText(requireContext(), R.string.story_not_found, Toast.LENGTH_SHORT).show()
            findNavController().popBackStack()
            return
        }

        binding.storyImage.setImageResource(story.imageRes)
        binding.storyCategory.text = story.category
        binding.storyTitle.text = story.title
        binding.storyDescription.text = story.description

        binding.relatedRecyclerView.layoutManager = LinearLayoutManager(requireContext())
        binding.relatedRecyclerView.adapter = relatedAdapter
        relatedAdapter.submitList(SportsContent.relatedStories(story.id, story.category))

        binding.backButton.setOnClickListener {
            findNavController().popBackStack()
        }

        lifecycleScope.launch {
            renderBookmarkButton(story.id)
        }

        binding.bookmarkButton.setOnClickListener {
            lifecycleScope.launch {
                val currentlyBookmarked = repository.isBookmarked(story.id)

                if (currentlyBookmarked) {
                    repository.removeBookmark(story.id)
                    Toast.makeText(requireContext(), R.string.bookmark_removed, Toast.LENGTH_SHORT).show()
                } else {
                    repository.addBookmark(
                        BookmarkEntity(
                            storyId = story.id,
                            title = story.title,
                            description = story.description,
                            category = story.category,
                            imageRes = story.imageRes
                        )
                    )
                    Toast.makeText(requireContext(), R.string.bookmark_saved, Toast.LENGTH_SHORT).show()
                }

                renderBookmarkButton(story.id)
            }
        }
    }

    private suspend fun renderBookmarkButton(storyId: Int) {
        val isBookmarked = repository.isBookmarked(storyId)
        binding.bookmarkButton.text = getString(
            if (isBookmarked) R.string.remove_bookmark else R.string.add_bookmark
        )
    }

    private fun openRelatedStory(story: SportsStory) {
        findNavController().navigate(
            R.id.action_storyDetailFragment_self,
            bundleOf("storyId" to story.id)
        )
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
