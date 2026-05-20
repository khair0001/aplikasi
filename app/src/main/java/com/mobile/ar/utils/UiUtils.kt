package com.mobile.ar.utils

import android.app.Activity
import android.content.Context
import android.view.View
import android.view.ViewGroup
import android.view.inputmethod.InputMethodManager
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

/**
 * Utility class untuk UI operations
 * 
 * Berisi helper functions untuk:
 * - Window insets handling
 * - Keyboard management
 * - View utilities
 */
object UiUtils {

    /**
     * Setup system bar padding untuk device dengan notch/cutout
     */
    fun setupSystemBarPadding(view: View) {
        ViewCompat.setOnApplyWindowInsetsListener(view) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }

    /**
     * Sembunyikan keyboard
     */
    fun hideKeyboard(activity: Activity) {
        val inputMethodManager =
            activity.getSystemService(Context.INPUT_METHOD_SERVICE) as InputMethodManager
        val currentFocusedView = activity.currentFocus
        if (currentFocusedView != null) {
            inputMethodManager.hideSoftInputFromWindow(
                currentFocusedView.windowToken,
                InputMethodManager.HIDE_NOT_ALWAYS
            )
        }
    }

    /**
     * Tampilkan keyboard
     */
    fun showKeyboard(activity: Activity, view: View) {
        view.requestFocus()
        val inputMethodManager =
            activity.getSystemService(Context.INPUT_METHOD_SERVICE) as InputMethodManager
        inputMethodManager.showSoftInput(view, InputMethodManager.SHOW_IMPLICIT)
    }

    /**
     * Set elevasi dengan shadow untuk views
     */
    fun setElevation(view: View, elevation: Float = 8f) {
        ViewCompat.setElevation(view, elevation)
    }
}
