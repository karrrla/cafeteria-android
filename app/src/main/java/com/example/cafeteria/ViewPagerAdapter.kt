package com.example.cafeteria

import androidx.appcompat.app.AppCompatActivity
import androidx.fragment.app.Fragment
import androidx.viewpager2.adapter.FragmentStateAdapter

class ViewPagerAdapter(activity: AppCompatActivity) : FragmentStateAdapter(activity) {

    override fun getItemCount(): Int = 5

    override fun createFragment(position: Int): Fragment {
        return when (position) {
            0 -> TextFieldsFragment()
            1 -> BotonesFragment()
            2 -> SeleccionFragment()
            3 -> ListasFragment()
            4 -> InformacionFragment()
            else -> TextFieldsFragment()
        }
    }
}