package org.schabi.newpipe.local.profile

import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import org.schabi.newpipe.BaseFragment
import org.schabi.newpipe.R
import org.schabi.newpipe.databinding.FragmentProfileBinding
import org.schabi.newpipe.local.bookmark.BookmarkFragment
import org.schabi.newpipe.local.subscription.SubscriptionFragment
import org.schabi.newpipe.util.NavigationHelper
import us.shandian.giga.service.DownloadManagerService
import us.shandian.giga.ui.fragment.MissionsFragment

class ProfileFragment : BaseFragment() {

    private enum class ProfileTab {
        PLAYLISTS,
        DOWNLOADS,
        SUBSCRIPTIONS
    }

    private var binding: FragmentProfileBinding? = null
    private var currentTab = ProfileTab.PLAYLISTS

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        val viewBinding = FragmentProfileBinding.inflate(inflater, container, false)
        binding = viewBinding
        return viewBinding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        val b = binding ?: return

        b.profileBtnHistory.setOnClickListener {
            NavigationHelper.openStatisticFragment(requireActivity().supportFragmentManager)
        }
        b.profileBtnSettings.setOnClickListener {
            NavigationHelper.openSettings(requireContext())
        }
        b.profileChipPlaylists.setOnClickListener {
            selectTab(ProfileTab.PLAYLISTS)
        }
        b.profileChipDownloads.setOnClickListener {
            selectTab(ProfileTab.DOWNLOADS)
        }
        b.profileChipSubscriptions.setOnClickListener {
            selectTab(ProfileTab.SUBSCRIPTIONS)
        }

        if (childFragmentManager.findFragmentById(R.id.profile_content_container) == null) {
            showTab(BookmarkFragment())
        }
        updateChipStyles()
    }

    private fun selectTab(tab: ProfileTab) {
        if (currentTab == tab) {
            return
        }
        currentTab = tab
        val fragment: Fragment = when (tab) {
            ProfileTab.PLAYLISTS -> BookmarkFragment()

            ProfileTab.DOWNLOADS -> {
                val intent = Intent(requireContext(), DownloadManagerService::class.java)
                requireContext().startService(intent)
                MissionsFragment()
            }

            ProfileTab.SUBSCRIPTIONS -> SubscriptionFragment()
        }
        showTab(fragment)
        updateChipStyles()
    }

    private fun showTab(fragment: Fragment) {
        childFragmentManager.beginTransaction()
            .replace(R.id.profile_content_container, fragment)
            .commit()
    }

    private fun updateChipStyles() {
        val b = binding ?: return
        val chips = listOf(
            b.profileChipPlaylists to ProfileTab.PLAYLISTS,
            b.profileChipDownloads to ProfileTab.DOWNLOADS,
            b.profileChipSubscriptions to ProfileTab.SUBSCRIPTIONS
        )
        for ((chip, tab) in chips) {
            chip.setBackgroundResource(
                if (currentTab == tab) {
                    R.drawable.yt_bottom_nav_item_active
                } else {
                    R.drawable.yt_action_pill_bg
                }
            )
        }
    }

    override fun onDestroyView() {
        binding = null
        super.onDestroyView()
    }
}
