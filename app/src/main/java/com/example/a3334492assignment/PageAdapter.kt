package com.example.a3334492assignment

import androidx.fragment.app.Fragment
import androidx.fragment.app.FragmentActivity
import androidx.viewpager2.adapter.FragmentStateAdapter

class PageAdapter (fa: FragmentActivity, private val mNumberOfTabs: Int) : FragmentStateAdapter(fa){
    override fun getItemCount(): Int {
        return mNumberOfTabs
    }

    override fun createFragment(position: Int): Fragment {
        return when (position) {
            0 -> Page1Fragment()
            1 -> Page2Fragment()
            2 -> Page3Fragment()
            else -> Page1Fragment ()
        }
    }
}