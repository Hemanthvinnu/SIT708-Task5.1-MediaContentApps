package com.heman.sit708eventplanner.ui

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.core.os.bundleOf
import androidx.fragment.app.Fragment
import androidx.lifecycle.lifecycleScope
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import com.heman.sit708eventplanner.R
import com.heman.sit708eventplanner.adapter.StoryAdapter
import com.heman.sit708eventplanner.data.AppRepository
import com.heman.sit708eventplanner.databinding.FragmentBookmarksBinding
import com.heman.sit708eventplanner.model.SportsStory
import kotlinx.coroutines.launch

class BookmarksFragment : Fragment() {

    private var _binding: FragmentBookmarksBinding? = null
    private val binding get() = _binding!!

    private lateinit var repository: AppRepository
    private lateinit var bookmarksAdapter: StoryAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        repository = AppRepository(requireContext())
    }

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentBookmarksBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        bookmarksAdapter = StoryAdapter(false) { story ->
            openStory(story)
        }

        binding.bookmarksRecyclerView.layoutManager = LinearLayoutManager(requireContext())
        binding.bookmarksRecyclerView.adapter = bookmarksAdapter
    }

    override fun onResume() {
        super.onResume()
        lifecycleScope.launch {
            val items = repository.getBookmarks().map {
                SportsStory(
                    id = it.storyId,
                    title = it.title,
                    description = it.description,
                    category = it.category,
                    isFeatured = false,
                    imageRes = it.imageRes
                )
            }

            bookmarksAdapter.submitList(items)
            binding.emptyState.visibility = if (items.isEmpty()) View.VISIBLE else View.GONE
        }
    }

    private fun openStory(story: SportsStory) {
        findNavController().navigate(
            R.id.action_bookmarksFragment_to_storyDetailFragment,
            bundleOf("storyId" to story.id)
        )
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
