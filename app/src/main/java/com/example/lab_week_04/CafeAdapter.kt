package com.example.lab_week_04

import androidx.fragment.app.Fragment
import androidx.viewpager2.adapter.FragmentStateAdapter

class CafeAdapter(private val hostFragment: Fragment) : FragmentStateAdapter(hostFragment) {

    private val cafeTitles = listOf(
        R.string.starbucks_title,
        R.string.janjijiwa_title,
        R.string.kopikenangan_title
    )

    private val cafeDescriptions = listOf(
        R.string.starbucks_desc,
        R.string.janjijiwa_desc,
        R.string.kopikenangan_desc
    )

    override fun getItemCount(): Int = cafeTitles.size

    override fun createFragment(position: Int): Fragment {
        val context = hostFragment.requireContext()
        val desc = context.getString(cafeDescriptions[position])
        return CafeDetailFragment.newInstance(desc)
    }

    fun getPageTitle(position: Int): String {
        return hostFragment.requireContext().getString(cafeTitles[position])
    }
}
