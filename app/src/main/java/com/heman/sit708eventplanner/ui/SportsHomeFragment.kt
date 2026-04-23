package com.heman.sit708eventplanner.ui

import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.core.os.bundleOf
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import com.heman.sit708eventplanner.R
import com.heman.sit708eventplanner.adapter.StoryAdapter
import com.heman.sit708eventplanner.content.SportsContent
import com.heman.sit708eventplanner.databinding.FragmentSportsHomeBinding
import com.heman.sit708eventplanner.model.SportsStory

class SportsHomeFragment : Fragment() {

    private var _binding: FragmentSportsHomeBinding? = null
    private val binding get() = _binding!!

    private lateinit var featuredAdapter: StoryAdapter
    private lateinit var latestAdapter: StoryAdapter

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentSportsHomeBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        featuredAdapter = StoryAdapter(true) { story ->
            openStory(story)
        }

        latestAdapter = StoryAdapter(false) { story ->
            openStory(story)
        }

        binding.featuredRecyclerView.layoutManager =
            LinearLayoutManager(requireContext(), LinearLayoutManager.HORIZONTAL, false)
        binding.featuredRecyclerView.adapter = featuredAdapter

        binding.latestRecyclerView.layoutManager = LinearLayoutManager(requireContext())
        binding.latestRecyclerView.adapter = latestAdapter

        featuredAdapter.submitList(SportsContent.featuredStories())
        latestAdapter.submitList(SportsContent.stories)

        binding.searchInput.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {
            }

            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {
            }

            override fun afterTextChanged(s: Editable?) {
                latestAdapter.submitList(SportsContent.latestStories(s.toString()))
            }
        })

        binding.filterAll.setOnClickListener { applyFilter("") }
        binding.filterFootball.setOnClickListener { applyFilter("Football") }
        binding.filterBasketball.setOnClickListener { applyFilter("Basketball") }
        binding.filterCricket.setOnClickListener { applyFilter("Cricket") }
    }

    private fun applyFilter(filter: String) {
        binding.searchInput.setText(filter)
        latestAdapter.submitList(SportsContent.latestStories(filter))
    }

    private fun openStory(story: SportsStory) {
        findNavController().navigate(
            R.id.action_sportsHomeFragment_to_storyDetailFragment,
            bundleOf("storyId" to story.id)
        )
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
