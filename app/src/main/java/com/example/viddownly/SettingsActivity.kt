package com.example.viddownly

import android.os.Bundle
import android.view.View
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.SwitchCompat
import androidx.appcompat.widget.Toolbar

class SettingsActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_settings)

        setupToolbar()
        setupItems()
    }

    private fun setupToolbar() {
        val toolbar = findViewById<Toolbar>(R.id.toolbar)
        setSupportActionBar(toolbar)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        toolbar.setNavigationOnClickListener { onBackPressed() }
    }

    private fun setupItems() {

        // Upgrade Button
        findViewById<TextView>(R.id.btn_upgrade).setOnClickListener {
            Toast.makeText(this, "Upgrade to Premium!", Toast.LENGTH_SHORT).show()
        }

        // ── GENERAL ──────────────────────────────────────────

        // App Language
        setupArrowItem(
            id = R.id.item_language,
            iconRes = R.drawable.ic_language_svg,
            title = "App Language",
            subtitle = "Customize to your regional languages."
        ) { Toast.makeText(this, "App Language", Toast.LENGTH_SHORT).show() }

        // Share the App
        setupArrowItem(
            id = R.id.item_share,
            iconRes = R.drawable.ic_share_svg,
            title = "Share the App",
            subtitle = "Tell your friends about VidDownly."
        ) { Toast.makeText(this, "Share the App", Toast.LENGTH_SHORT).show() }

        // Privacy Policy
        setupArrowItem(
            id = R.id.item_privacy,
            iconRes = R.drawable.ic_privacy_svg,
            title = "Privacy Policy",
            subtitle = "Read our Privacy Policy Document."
        ) { Toast.makeText(this, "Privacy Policy", Toast.LENGTH_SHORT).show() }

        // Incognito Mode
        setupToggleItem(
            id = R.id.item_incognito,
            iconRes = R.drawable.ic_incognito_svg,
            title = "Incognito Mode"
        ) { isChecked -> Toast.makeText(this, "Incognito: $isChecked", Toast.LENGTH_SHORT).show() }

        // Customized Websites
        setupArrowItem(
            id = R.id.item_custom_websites,
            iconRes = R.drawable.ic_websites_svg,
            title = "Customized Websites",
            subtitle = ""
        ) { Toast.makeText(this, "Customized Websites", Toast.LENGTH_SHORT).show() }

        // ── DOWNLOAD ─────────────────────────────────────────

        // Download Wi-Fi Only
        setupToggleItem(
            id = R.id.item_wifi_download,
            iconRes = R.drawable.ic_download_svg,
            title = "Download with Wi-Fi Only"
        ) { isChecked -> Toast.makeText(this, "Wi-Fi Only: $isChecked", Toast.LENGTH_SHORT).show() }

        // Storage Location
        setupArrowItem(
            id = R.id.item_storage,
            iconRes = R.drawable.ic_storage_svg,
            title = "Storage Location",
            subtitle = "/storage/emulated/Downloads/video"
        ) { Toast.makeText(this, "Storage Location", Toast.LENGTH_SHORT).show() }

        // ── BROWSER ──────────────────────────────────────────

        // Websites
        setupToggleItem(
            id = R.id.item_websites,
            iconRes = R.drawable.ic_websites_svg,
            title = "Websites"
        ) { isChecked -> Toast.makeText(this, "Websites: $isChecked", Toast.LENGTH_SHORT).show() }

        // Search Engine
        setupArrowItem(
            id = R.id.item_search_engine,
            iconRes = R.drawable.ic_search_svg,
            title = "Search Engine",
            subtitle = "Google"
        ) { Toast.makeText(this, "Search Engine", Toast.LENGTH_SHORT).show() }
    }

    // ── Helpers ───────────────────────────────────────────────

    private fun setupArrowItem(
        id: Int,
        iconRes: Int,
        title: String,
        subtitle: String,
        onClick: () -> Unit
    ) {
        val view = findViewById<View>(id)
        view.findViewById<ImageView>(R.id.iv_icon).setImageResource(iconRes)
        view.findViewById<TextView>(R.id.tv_title).text = title
        val tvSub = view.findViewById<TextView>(R.id.tv_subtitle)
        if (subtitle.isNotEmpty()) {
            tvSub.text = subtitle
            tvSub.visibility = View.VISIBLE
        } else {
            tvSub.visibility = View.GONE
        }
        view.setOnClickListener { onClick() }
    }

    private fun setupToggleItem(
        id: Int,
        iconRes: Int,
        title: String,
        onToggle: (Boolean) -> Unit
    ) {
        val view = findViewById<View>(id)
        view.findViewById<ImageView>(R.id.iv_icon).setImageResource(iconRes)
        view.findViewById<TextView>(R.id.tv_title).text = title
        view.findViewById<SwitchCompat>(R.id.switch_toggle)
            .setOnCheckedChangeListener { _, isChecked -> onToggle(isChecked) }
    }
}