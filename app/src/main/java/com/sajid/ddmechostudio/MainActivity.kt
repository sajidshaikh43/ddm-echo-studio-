package com.sajid.ddmechostudio

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.view.Gravity
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.SeekBar

class MainActivity : Activity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val root = LinearLayout(this)
        root.orientation = LinearLayout.VERTICAL
        root.setPadding(24, 35, 24, 24)
        root.setBackgroundColor(Color.rgb(238, 244, 250))

        val title = TextView(this)
        title.text = "DDM ECHO STUDIO"
        title.textSize = 27f
        title.setTextColor(Color.rgb(20, 55, 100))
        title.gravity = Gravity.CENTER
        root.addView(title)

        val subtitle = TextView(this)
        subtitle.text = "Professional Audio Effects"
        subtitle.textSize = 15f
        subtitle.gravity = Gravity.CENTER
        subtitle.setTextColor(Color.DKGRAY)
        root.addView(subtitle)

        addControl(root, "ECHO", 50)
        addControl(root, "FEEDBACK", 35)
        addControl(root, "DELAY", 40)

        val info = TextView(this)
        info.text = "DDM Echo Studio"
        info.textSize = 16f
        info.gravity = Gravity.CENTER
        info.setTextColor(Color.rgb(20, 55, 100))
        root.addView(info)

        setContentView(root)
    }

    private fun addControl(
        root: LinearLayout,
        name: String,
        value: Int
    ) {
        val label = TextView(this)
        label.text = name
        label.textSize = 18f
        label.setTextColor(Color.rgb(20, 55, 100))
        label.setPadding(0, 28, 0, 5)
        root.addView(label)

        val slider = SeekBar(this)
        slider.max = 100
        slider.progress = value
        root.addView(slider)
    }
}
