package com.darkcore.gamespace

import android.content.Context
import android.graphics.Color
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.BaseAdapter
import android.widget.TextView

class ThemeAdapter(
    private val context: Context,
    private val themes: List<GameTheme>
) : BaseAdapter() {

    override fun getCount(): Int = themes.size
    override fun getItem(position: Int): GameTheme = themes[position]
    override fun getItemId(position: Int): Long = position.toLong()

    override fun getView(position: Int, convertView: View?, parent: ViewGroup): View {
        val view = convertView ?: LayoutInflater.from(context)
            .inflate(R.layout.item_theme, parent, false)

        val theme = getItem(position)
        val name = view.findViewById<TextView>(R.id.themeName)
        val swatch = view.findViewById<View>(R.id.themeSwatch)

        name.text = theme.name
        swatch.setBackgroundColor(Color.parseColor(theme.accentColor))
        return view
    }
}
