package com.mobile.ar.ui.menu

import android.os.Bundle
import android.view.View
import android.widget.ScrollView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.mobile.ar.R
import com.mobile.ar.databinding.ActivityPetunjukBinding

/**
 * PetunjukActivity - Halaman Panduan Penggunaan
 * 
 * Menampilkan panduan lengkap cara penggunaan aplikasi:
 * - Cara memulai game
 * - Cara scan marker AR
 * - Cara bermain ular tangga
 * - Cara menggunakan dadu
 * - Penjelasan reward dan punishment
 * 
 * Menggunakan:
 * - ViewBinding untuk UI management
 * - ScrollView untuk konten yang panjang
 * - Material Design 3 Components
 */
class PetunjukActivity : AppCompatActivity() {

    private lateinit var binding: ActivityPetunjukBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        
        // Setup ViewBinding
        binding = ActivityPetunjukBinding.inflate(layoutInflater)
        setContentView(binding.root)
        
        // Setup action bar dan back button
        setupActionBar()
        
        // Setup guide content sections
        setupGuideContent()
    }

    /**
     * Setup action bar dengan back button
     */
    private fun setupActionBar() {
        supportActionBar?.apply {
            title = getString(R.string.guide_title)
            setDisplayHomeAsUpEnabled(true)
            setDisplayShowHomeEnabled(true)
        }
    }

    /**
     * Setup konten guide sections
     */
    private fun setupGuideContent() {
        // Cara Memulai Game
        setupSection(
            binding.guideSectionTitle1,
            binding.guideSectionContent1,
            R.string.guide_section_start,
            R.string.guide_content_start
        )
        
        // Cara Scan Marker
        setupSection(
            binding.guideSectionTitle2,
            binding.guideSectionContent2,
            R.string.guide_section_scan,
            R.string.guide_content_scan
        )
        
        // Cara Bermain Ular Tangga
        setupSection(
            binding.guideSectionTitle3,
            binding.guideSectionContent3,
            R.string.guide_section_play,
            R.string.guide_content_play
        )
        
        // Cara Menggunakan Dadu
        setupSection(
            binding.guideSectionTitle4,
            binding.guideSectionContent4,
            R.string.guide_section_dice,
            R.string.guide_content_dice
        )
        
        // Reward dan Punishment
        setupSection(
            binding.guideSectionTitle5,
            binding.guideSectionContent5,
            R.string.guide_section_reward,
            R.string.guide_content_reward
        )
    }

    /**
     * Setup individual section dengan title dan content
     */
    private fun setupSection(
        titleView: TextView,
        contentView: TextView,
        titleRes: Int,
        contentRes: Int
    ) {
        titleView.text = getString(titleRes)
        contentView.text = getString(contentRes)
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
