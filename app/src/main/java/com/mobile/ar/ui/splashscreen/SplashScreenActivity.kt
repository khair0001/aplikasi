package com.mobile.ar.ui.splashscreen

import android.content.Intent
import android.os.Build
import android.os.Bundle
import android.view.animation.AnimationUtils
import androidx.appcompat.app.AppCompatActivity
import androidx.core.splashscreen.SplashScreen.Companion.installSplashScreen
import com.mobile.ar.R
import com.mobile.ar.databinding.ActivitySplashScreenBinding
import com.mobile.ar.ui.menu.MainActivity

/**
 * SplashScreenActivity - Layar Splash SciStep
 * 
 * Menampilkan splash screen modern dengan:
 * - Gradient background futuristik (biru ke ungu)
 * - Animasi fade in dan scale untuk logo
 * - Animasi text dengan delay
 * - Transisi otomatis ke Menu Utama setelah 3 detik
 * 
 * Menggunakan:
 * - Android 12+ SplashScreen API
 * - ViewBinding untuk UI
 * - Animation Resources
 */
class SplashScreenActivity : AppCompatActivity() {

    private lateinit var binding: ActivitySplashScreenBinding
    private val SPLASH_DURATION = 3000L // 3 detik

    override fun onCreate(savedInstanceState: Bundle?) {
        // Install Splash Screen API (Android 12+)
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S) {
            val splashScreen = installSplashScreen()
            splashScreen.setKeepOnScreenCondition { false }
        }
        
        super.onCreate(savedInstanceState)
        
        // Setup ViewBinding
        binding = ActivitySplashScreenBinding.inflate(layoutInflater)
        setContentView(binding.root)
        
        // Setup animasi logo
        setupLogoAnimation()
        
        // Setup animasi text
        setupTextAnimation()
        
        // Schedule navigasi ke MainActivity
        scheduleNavigation()
    }

    /**
     * Setup animasi untuk logo dengan scale dan fade in effect
     */
    private fun setupLogoAnimation() {
        val logoAnimation = AnimationUtils.loadAnimation(this, R.anim.logo_animation)
        binding.logoIcon.animation = logoAnimation
        binding.logoIcon.startAnimation(logoAnimation)
    }

    /**
     * Setup animasi untuk text dengan fade in dan delay
     */
    private fun setupTextAnimation() {
        val textAnimation = AnimationUtils.loadAnimation(this, R.anim.text_animation)
        
        // Animate title
        binding.titleText.animation = textAnimation
        binding.titleText.startAnimation(textAnimation)
        
        // Animate subtitle dengan delay
        binding.subtitleText.animation = textAnimation
        binding.subtitleText.startAnimation(textAnimation)
    }

    /**
     * Schedule navigasi otomatis ke MainActivity setelah SPLASH_DURATION
     */
    private fun scheduleNavigation() {
        binding.root.postDelayed({
            navigateToMenu()
        }, SPLASH_DURATION)
    }

    /**
     * Navigasi ke MainActivity dengan smooth transition
     */
    private fun navigateToMenu() {
        val intent = Intent(this, MainActivity::class.java)
        startActivity(intent)
        // Custom transition animation
        overridePendingTransition(android.R.anim.fade_in, android.R.anim.fade_out)
        finish()
    }
}
