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
import com.heman.sit708eventplanner.adapter.PlaylistAdapter
import com.heman.sit708eventplanner.data.AppRepository
import com.heman.sit708eventplanner.data.SessionManager
import com.heman.sit708eventplanner.databinding.FragmentPlaylistBinding
import kotlinx.coroutines.launch

class PlaylistFragment : Fragment() {

    private var _binding: FragmentPlaylistBinding? = null
    private val binding get() = _binding!!

    private lateinit var repository: AppRepository
    private lateinit var sessionManager: SessionManager
    private val playlistAdapter by lazy { PlaylistAdapter(::openVideo) }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        repository = AppRepository(requireContext())
        sessionManager = SessionManager(requireContext())
    }

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentPlaylistBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        binding.playlistRecyclerView.layoutManager = LinearLayoutManager(requireContext())
        binding.playlistRecyclerView.adapter = playlistAdapter

        binding.backToPlayerButton.setOnClickListener {
            findNavController().popBackStack()
        }

        binding.logoutButton.setOnClickListener {
            sessionManager.clearSession()
            findNavController().navigate(R.id.action_playlistFragment_to_loginFragment)
        }
    }

    override fun onResume() {
        super.onResume()
        lifecycleScope.launch {
            val items = repository.getPlaylist(sessionManager.getLoggedInUserId())
            playlistAdapter.submitList(items)
            binding.emptyState.visibility = if (items.isEmpty()) View.VISIBLE else View.GONE
        }
    }

    private fun openVideo(video: com.heman.sit708eventplanner.data.PlaylistVideoEntity) {
        findNavController().navigate(
            R.id.action_playlistFragment_to_iStreamHomeFragment,
            bundleOf("videoUrl" to video.url)
        )
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
