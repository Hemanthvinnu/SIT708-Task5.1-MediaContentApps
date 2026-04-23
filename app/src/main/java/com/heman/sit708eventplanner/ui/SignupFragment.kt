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
import com.heman.sit708eventplanner.databinding.FragmentSignupBinding
import kotlinx.coroutines.launch

class SignupFragment : Fragment() {

    private var _binding: FragmentSignupBinding? = null
    private val binding get() = _binding!!

    private lateinit var repository: AppRepository

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        repository = AppRepository(requireContext())
    }

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentSignupBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        binding.createAccountButton.setOnClickListener {
            val fullName = binding.fullNameInput.text?.toString()?.trim().orEmpty()
            val username = binding.usernameInput.text?.toString()?.trim().orEmpty()
            val password = binding.passwordInput.text?.toString()?.trim().orEmpty()
            val confirmPassword = binding.confirmPasswordInput.text?.toString()?.trim().orEmpty()

            if (fullName.isBlank() || username.isBlank() || password.isBlank()) {
                Toast.makeText(requireContext(), R.string.signup_validation, Toast.LENGTH_SHORT).show()
            } else if (password != confirmPassword) {
                Toast.makeText(requireContext(), R.string.password_mismatch, Toast.LENGTH_SHORT).show()
            } else {
                lifecycleScope.launch {
                    val errorMessage = repository.register(fullName, username, password)
                    if (errorMessage == null) {
                        Toast.makeText(requireContext(), R.string.signup_success, Toast.LENGTH_SHORT).show()
                        findNavController().popBackStack()
                    } else {
                        Toast.makeText(requireContext(), errorMessage, Toast.LENGTH_SHORT).show()
                    }
                }
            }
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
