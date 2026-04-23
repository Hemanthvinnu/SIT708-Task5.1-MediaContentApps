package com.heman.sit708eventplanner.ui

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import com.heman.sit708eventplanner.R
import com.heman.sit708eventplanner.data.SessionManager
import com.heman.sit708eventplanner.databinding.FragmentIstreamEntryBinding

class IStreamEntryFragment : Fragment() {

    private var _binding: FragmentIstreamEntryBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentIstreamEntryBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        val sessionManager = SessionManager(requireContext())
        binding.continueButton.setOnClickListener {
            val destination = if (sessionManager.isLoggedIn()) {
                R.id.action_iStreamEntryFragment_to_iStreamHomeFragment
            } else {
                R.id.action_iStreamEntryFragment_to_loginFragment
            }
            findNavController().navigate(destination)
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
