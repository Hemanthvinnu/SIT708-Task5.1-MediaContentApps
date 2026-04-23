package com.heman.sit708eventplanner.ui

import android.net.Uri
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.webkit.WebChromeClient
import android.webkit.WebView
import android.webkit.WebViewClient
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.lifecycle.lifecycleScope
import androidx.navigation.fragment.findNavController
import com.heman.sit708eventplanner.R
import com.heman.sit708eventplanner.data.AppRepository
import com.heman.sit708eventplanner.data.SessionManager
import com.heman.sit708eventplanner.databinding.FragmentIstreamHomeBinding
import kotlinx.coroutines.launch

class IStreamHomeFragment : Fragment() {

    private var _binding: FragmentIstreamHomeBinding? = null
    private val binding get() = _binding!!

    private lateinit var repository: AppRepository
    private lateinit var sessionManager: SessionManager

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
        _binding = FragmentIstreamHomeBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        if (!sessionManager.isLoggedIn()) {
            findNavController().navigate(R.id.loginFragment)
            return
        }

        binding.welcomeText.text = getString(R.string.welcome_user, sessionManager.getLoggedInUserName())
        setupWebView(binding.youtubeWebView)

        val prefilledUrl = arguments?.getString("videoUrl").orEmpty()
        if (prefilledUrl.isNotBlank()) {
            binding.urlInput.setText(prefilledUrl)
            playVideo(prefilledUrl)
        }

        binding.playButton.setOnClickListener {
            val url = binding.urlInput.text?.toString()?.trim().orEmpty()
            if (!playVideo(url)) {
                binding.urlLayout.error = getString(R.string.invalid_url)
            }
        }

        binding.addToPlaylistButton.setOnClickListener {
            val url = binding.urlInput.text?.toString()?.trim().orEmpty()
            val videoId = extractYoutubeId(url)

            if (videoId == null) {
                binding.urlLayout.error = getString(R.string.invalid_url)
                return@setOnClickListener
            }

            lifecycleScope.launch {
                repository.addVideo(
                    userId = sessionManager.getLoggedInUserId(),
                    url = url,
                    videoTitle = "YouTube video: $videoId"
                )
                Toast.makeText(requireContext(), R.string.video_saved, Toast.LENGTH_SHORT).show()
            }
        }

        binding.myPlaylistButton.setOnClickListener {
            findNavController().navigate(R.id.action_iStreamHomeFragment_to_playlistFragment)
        }

        binding.logoutButton.setOnClickListener {
            sessionManager.clearSession()
            findNavController().navigate(R.id.action_iStreamHomeFragment_to_loginFragment)
        }
    }

    private fun setupWebView(webView: WebView) {
        webView.settings.javaScriptEnabled = true
        webView.settings.domStorageEnabled = true
        webView.webViewClient = WebViewClient()
        webView.webChromeClient = WebChromeClient()
    }

    private fun playVideo(url: String): Boolean {
        binding.urlLayout.error = null
        val videoId = extractYoutubeId(url) ?: return false

        val html = """
            <html>
            <body style="margin:0;background:#0E1726;">
              <iframe width="100%" height="100%"
                src="https://www.youtube.com/embed/$videoId"
                title="YouTube video player"
                frameborder="0"
                allow="accelerometer; autoplay; clipboard-write; encrypted-media; gyroscope; picture-in-picture"
                allowfullscreen>
              </iframe>
            </body>
            </html>
        """.trimIndent()

        binding.youtubeWebView.loadDataWithBaseURL(
            "https://www.youtube.com",
            html,
            "text/html",
            "utf-8",
            null
        )

        return true
    }

    private fun extractYoutubeId(url: String): String? {
        if (url.isBlank()) {
            return null
        }

        val uri = Uri.parse(url)
        var videoId: String? = null

        if (uri.host?.contains("youtu.be", ignoreCase = true) == true) {
            videoId = uri.lastPathSegment
        } else if (uri.getQueryParameter("v") != null) {
            videoId = uri.getQueryParameter("v")
        } else if (uri.pathSegments.contains("embed")) {
            videoId = uri.pathSegments.lastOrNull()
        } else if (uri.pathSegments.contains("shorts")) {
            videoId = uri.pathSegments.lastOrNull()
        }

        if (videoId != null && videoId.length >= 6) {
            return videoId
        }

        return null
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding?.youtubeWebView?.destroy()
        _binding = null
    }
}
