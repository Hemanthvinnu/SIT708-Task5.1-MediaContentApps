package com.heman.sit708eventplanner.ui

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.lifecycle.lifecycleScope
import androidx.navigation.fragment.findNavController
import com.heman.sit708eventplanner.R
import com.heman.sit708eventplanner.data.AppRepository
import com.heman.sit708eventplanner.data.SessionManager
import com.heman.sit708eventplanner.databinding.FragmentLoginBinding
import kotlinx.coroutines.launch

class LoginFragment : Fragment() {

    private var _binding: FragmentLoginBinding? = null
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
        _binding = FragmentLoginBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        binding.loginButton.setOnClickListener {
            val username = binding.usernameInput.text?.toString()?.trim().orEmpty()
            val password = binding.passwordInput.text?.toString()?.trim().orEmpty()

            if (username.isBlank() || password.isBlank()) {
                Toast.makeText(requireContext(), R.string.login_validation, Toast.LENGTH_SHORT).show()
            } else {
                lifecycleScope.launch {
                    val user = repository.login(username, password)

                    if (user == null) {
                        Toast.makeText(requireContext(), R.string.login_failed, Toast.LENGTH_SHORT).show()
                    } else {
                        sessionManager.saveLoggedInUser(user.id, user.fullName)
                        findNavController().navigate(R.id.action_loginFragment_to_iStreamHomeFragment)
                    }
                }
            }
        }

        binding.signUpButton.setOnClickListener {
            findNavController().navigate(R.id.action_loginFragment_to_signupFragment)
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
