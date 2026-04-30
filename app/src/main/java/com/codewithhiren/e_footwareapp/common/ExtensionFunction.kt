package com.codewithhiren.e_footwareapp.common

import android.view.View
import android.widget.Toast
import androidx.core.view.isVisible
import androidx.fragment.app.Fragment
import com.codewithhiren.e_footwareapp.R
import com.codewithhiren.e_footwareapp.presentation.activity.DashboardActivity
import com.google.android.material.bottomnavigation.BottomNavigationView

fun Fragment.showToast(message: String,duration: Int = Toast.LENGTH_LONG){
    Toast.makeText(requireContext(),message,duration).show()
}

fun View.show(){ isVisible = true }
fun View.hide(){ isVisible = false }


fun Fragment.showBottomNav(){
    (activity as DashboardActivity).findViewById<BottomNavigationView>(R.id.bn).isVisible = true
}
fun Fragment.hideBottomNav(){
    (activity as DashboardActivity).findViewById<BottomNavigationView>(R.id.bn).isVisible = false
}