package com.example.labnav41

import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import com.example.labnav41.databinding.FragmentBottomNavBinding

class BottomNavFragment : Fragment() {

    private var _binding: FragmentBottomNavBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentBottomNavBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val host = requireActivity() as BottomNavHost

        // Set item aktif sebelum pasang listener
        binding.bottomNav.selectedItemId = host.selectedNavItem

        // Badge nombor 3 pada ikon Profile di semua halaman
        binding.bottomNav.getOrCreateBadge(R.id.nav_profile).number = 3

        binding.bottomNav.setOnItemSelectedListener { item ->
            if (item.itemId != host.selectedNavItem) {
                val target = when (item.itemId) {
                    R.id.nav_profile -> ProfileActivity::class.java
                    R.id.nav_settings -> SettingsActivity::class.java
                    R.id.nav_about -> AboutActivity::class.java
                    else -> MainActivity::class.java
                }
                startActivity(
                    Intent(requireContext(), target)
                        .addFlags(Intent.FLAG_ACTIVITY_NO_ANIMATION)
                        .addFlags(Intent.FLAG_ACTIVITY_REORDER_TO_FRONT)
                )
            }
            true
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}