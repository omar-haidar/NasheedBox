package io.github.omar.nasheedbox.ui.main

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.viewpager2.widget.ViewPager2
import io.github.omar.nasheedbox.MainActivity
import io.github.omar.nasheedbox.R
import io.github.omar.nasheedbox.databinding.FragmentMainBinding
import io.github.omar.nasheedbox.ui.base.BaseFragment
import io.github.omar.nasheedbox.ui.home.HomeFragment
import io.github.omar.nasheedbox.ui.liked.LikedFragment
import io.github.omar.nasheedbox.ui.playlists.PlaylistsFragment
import io.github.omar.nasheedbox.ui.settings.SettingsFragment

class MainFragment : BaseFragment() {
    private var _binding: FragmentMainBinding? = null
    private val binding get() = _binding!!
    private lateinit var adapter: PagesAdapter
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

    }
    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentMainBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        binding.imgMenuSettings.setOnClickListener { view ->
            (activity as MainActivity).loadFragment(SettingsFragment(),"Settings",true)
        }

        adapter = PagesAdapter(this).apply {
            addPage(PagesAdapter.PageModel("Home", HomeFragment()))
            addPage(PagesAdapter.PageModel("Playlists", PlaylistsFragment()))
            addPage(PagesAdapter.PageModel("Liked", LikedFragment()))
        }

        binding.viewpager.adapter = adapter
        binding.viewpager.isUserInputEnabled = false
        binding.viewpager.offscreenPageLimit = 3

        binding.viewpager.registerOnPageChangeCallback(object : ViewPager2.OnPageChangeCallback() {
            override fun onPageSelected(position: Int) {
                super.onPageSelected(position)
                val itemId = when (position) {
                    0 -> R.id.home
                    1 -> R.id.playlists
                    2 -> R.id.liked
                    else -> R.id.home
                }
                binding.bottomNav.selectedItemId = itemId
            }
        })

        binding.bottomNav.setOnItemSelectedListener { item ->
            val targetPosition = when (item.itemId) {
                R.id.home -> 0
                R.id.playlists -> 1
                R.id.liked -> 2
                else -> return@setOnItemSelectedListener false
            }
            if (binding.viewpager.currentItem != targetPosition) {
                binding.viewpager.setCurrentItem(targetPosition, true)
            }
            true
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
