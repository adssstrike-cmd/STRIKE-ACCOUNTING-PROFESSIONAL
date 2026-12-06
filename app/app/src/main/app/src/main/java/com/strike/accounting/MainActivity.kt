package com.strike.accounting

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.view.Gravity
import android.widget.LinearLayout
import android.widget.TextView

class MainActivity : Activity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER
            setPadding(24, 30, 24, 30)
            setBackgroundColor(Color.rgb(15, 15, 15))
            layoutDirection = LinearLayout.LAYOUT_DIRECTION_RTL
        }

        val title = TextView(this).apply {
            text = "STRIKE"
            textSize = 36f
            setTextColor(Color.rgb(212, 175, 55))
            gravity = Gravity.CENTER
        }

        val subtitle = TextView(this).apply {
            text = "ACCOUNTING PROFESSIONAL"
            textSize = 17f
            setTextColor(Color.WHITE)
            gravity = Gravity.CENTER
        }

        val welcome = TextView(this).apply {
            text = "نظام الإدارة والمحاسبة المتكامل"
            textSize = 20f
            setTextColor(Color.rgb(212, 175, 55))
            gravity = Gravity.CENTER
            setPadding(0, 40, 0, 30)
        }

        root.addView(title)
        root.addView(subtitle)
        root.addView(welcome)

        setContentView(root)
    }
}
