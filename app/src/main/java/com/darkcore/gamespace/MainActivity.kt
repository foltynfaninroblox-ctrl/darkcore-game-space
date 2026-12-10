package com.darkcore.gamespace

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    private val themes = listOf(
        GameTheme("Crimson", "#DC143C", "#8B0000"),
        GameTheme("Blood Moon", "#B00020", "#4A0010"),
        GameTheme("Cyber Purple", "#9B59FF", "#54258A"),
        GameTheme("Ocean Blue", "#2196F3", "#0D47A1"),
        GameTheme("Emerald Green", "#00C853", "#006B35")
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        findViewById<Button>(R.id.changeThemeButton).setOnClickListener {
            showThemePicker()
        }

        findViewById<Button>(R.id.toolsButton).setOnClickListener {
            Toast.makeText(this, "Gaming tools are coming soon.", Toast.LENGTH_SHORT).show()
        }

        findViewById<Button>(R.id.overlayButton).setOnClickListener {
            Toast.makeText(this, "Overlay service is prepared but not enabled yet.", Toast.LENGTH_LONG).show()
        }
    }

    private fun showThemePicker() {
        val listView = android.widget.ListView(this)
        val adapter = ThemeAdapter(this, themes)
        listView.adapter = adapter

        val dialog = AlertDialog.Builder(this)
            .setTitle("CHANGE THEME")
            .setView(listView)
            .setNegativeButton("CLOSE", null)
            .create()

        listView.setOnItemClickListener { _, _, position, _ ->
            val selected = themes[position]
            val accent = android.graphics.Color.parseColor(selected.accentColor)
            findViewById<TextView>(R.id.statusText).setTextColor(accent)
            findViewById<TextView>(R.id.themeValue).text = selected.name
            Toast.makeText(this, "${selected.name} theme selected", Toast.LENGTH_SHORT).show()
            dialog.dismiss()
        }

        dialog.show()
    }
}
