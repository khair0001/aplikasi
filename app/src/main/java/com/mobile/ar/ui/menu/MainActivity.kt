package com.mobile.ar.ui.menu

import android.content.Intent
import android.os.Bundle
import android.view.MotionEvent
import android.view.View
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.mobile.ar.databinding.ActivityMainBinding

/**
 * MainActivity - Halaman Menu Utama SciStep
 */
class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        
        // Setup ViewBinding
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)
        
        // Setup button listeners dan interactions
        setupButtonInteractions()
    }

    /**
     * Setup interaksi tombol START dengan animations dan events
     */
    private fun setupButtonInteractions() {
        val startButton = binding.btnStart
        val glowView = binding.buttonGlow
        val guideButton = binding.btnGuide
        val aboutButton = binding.btnAbout
        
        // Button START click listener
        startButton.setOnClickListener {
            onStartButtonClicked()
        }
        
        // Button PETUNJUK click listener
        guideButton.setOnClickListener {
            onGuideButtonClicked()
        }
        
        // Button ABOUT click listener
        aboutButton.setOnClickListener {
            onAboutButtonClicked()
        }
        
        // Hover effect simulasi dengan animasi untuk START button
        startButton.setOnHoverListener { _, event ->
            when (event.action) {
                MotionEvent.ACTION_HOVER_ENTER -> {
                    animateGlowAppear(glowView)
                }
                MotionEvent.ACTION_HOVER_EXIT -> {
                    animateGlowDisappear(glowView)
                }
            }
            false
        }
        
        // Tambahan: touch feedback dengan scale animation untuk START button
        startButton.setOnTouchListener { v, event ->
            when (event.action) {
                MotionEvent.ACTION_DOWN -> {
                    v.scaleX = 0.95f
                    v.scaleY = 0.95f
                    animateGlowAppear(glowView)
                }
                MotionEvent.ACTION_UP,
                MotionEvent.ACTION_CANCEL -> {
                    v.scaleX = 1.0f
                    v.scaleY = 1.0f
                    animateGlowDisappear(glowView)
                }
            }
            false
        }
    }

    private fun onStartButtonClicked() {
        Toast.makeText(
            this,
            "Fitur AR akan segera hadir!",
            Toast.LENGTH_SHORT
        ).show()
    }

    private fun onGuideButtonClicked() {
        val intent = Intent(this, PetunjukActivity::class.java)
        startActivity(intent)
        overridePendingTransition(android.R.anim.fade_in, android.R.anim.fade_out)
    }

    private fun onAboutButtonClicked() {
        val intent = Intent(this, AboutActivity::class.java)
        startActivity(intent)
        overridePendingTransition(android.R.anim.fade_in, android.R.anim.fade_out)
    }

    private fun animateGlowAppear(glowView: View) {
        glowView.animate()
            .alpha(0.6f)
            .scaleX(1.1f)
            .scaleY(1.1f)
            .setDuration(300)
            .start()
    }

    private fun animateGlowDisappear(glowView: View) {
        glowView.animate()
            .alpha(0f)
            .scaleX(1.0f)
            .scaleY(1.0f)
            .setDuration(300)
            .start()
    }
}
