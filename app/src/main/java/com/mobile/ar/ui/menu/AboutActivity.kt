package com.mobile.ar.ui.menu

import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.mobile.ar.R
import com.mobile.ar.databinding.ActivityAboutBinding

/**
 * AboutActivity - Halaman Informasi Aplikasi
 * 
 * Menampilkan informasi lengkap tentang aplikasi SciStep:
 * - Nama aplikasi
 * - Deskripsi aplikasi
 * - Versi aplikasi
 * - Nama developer/tim
 * - Teknologi yang digunakan
 * - Informasi build (Min/Target SDK)
 * 
 * Menggunakan:
 * - ViewBinding untuk UI management
 * - ScrollView untuk konten yang panjang
 * - Material Design 3 Components
 */
class AboutActivity : AppCompatActivity() {

    private lateinit var binding: ActivityAboutBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        
        // Setup ViewBinding
        binding = ActivityAboutBinding.inflate(layoutInflater)
        setContentView(binding.root)
        
        // Setup action bar
        setupActionBar()
        
        // Setup about content
        setupAboutContent()
    }

    /**
     * Setup action bar dengan back button
     */
    private fun setupActionBar() {
        supportActionBar?.apply {
            title = getString(R.string.about_title)
            setDisplayHomeAsUpEnabled(true)
            setDisplayShowHomeEnabled(true)
        }
    }

    /**
     * Setup konten about sections
     */
    private fun setupAboutContent() {
        // App Name
        setupAboutItem(
            binding.aboutAppNameLabel,
            binding.aboutAppNameValue,
            R.string.about_app_name,
            R.string.about_app_name_value
        )
        
        // Description
        setupAboutItem(
            binding.aboutDescriptionLabel,
            binding.aboutDescriptionValue,
            R.string.about_description,
            R.string.about_description_value
        )
        
        // Version
        setupAboutItem(
            binding.aboutVersionLabel,
            binding.aboutVersionValue,
            R.string.about_version,
            R.string.about_version_value
        )
        
        // Developer
        setupAboutItem(
            binding.aboutDeveloperLabel,
            binding.aboutDeveloperValue,
            R.string.about_developer,
            R.string.about_developer_value
        )
        
        // Technology
        setupAboutItem(
            binding.aboutTechnologyLabel,
            binding.aboutTechnologyValue,
            R.string.about_technology,
            R.string.about_technology_value
        )
        
        // Build Info
        binding.aboutMinSdk.text = getString(R.string.about_min_sdk)
        binding.aboutTargetSdk.text = getString(R.string.about_target_sdk)
    }

    /**
     * Setup individual about item dengan label dan value
     */
    private fun setupAboutItem(
        labelView: TextView,
        valueView: TextView,
        labelRes: Int,
        valueRes: Int
    ) {
        labelView.text = getString(labelRes)
        valueView.text = getString(valueRes)
    }

    /**
     * Handle back button click
     */
    override fun onSupportNavigateUp(): Boolean {
        finish()
        overridePendingTransition(android.R.anim.fade_in, android.R.anim.fade_out)
        return true
    }
}
