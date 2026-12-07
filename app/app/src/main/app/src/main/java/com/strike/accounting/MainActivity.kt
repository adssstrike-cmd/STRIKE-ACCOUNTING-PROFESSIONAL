package com.strike.accounting

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.view.Gravity
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Toast
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

class MainActivity : Activity() {

    private lateinit var database: StrikeDatabase

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        database = DatabaseProvider.getDatabase(this)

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

        val status = TextView(this).apply {
            text = "جاري تهيئة قاعدة البيانات..."
            textSize = 15f
            setTextColor(Color.WHITE)
            gravity = Gravity.CENTER
            setPadding(0, 20, 0, 0)
        }

        root.addView(title)
        root.addView(subtitle)
        root.addView(welcome)
        root.addView(status)

        setContentView(root)

        CoroutineScope(Dispatchers.IO).launch {
            try {
                database.customerDao().getAll().collect { customers ->
                    runOnUiThread {
                        status.text = "قاعدة البيانات جاهزة\nعدد العملاء: ${customers.size}"
                    }
                }
            } catch (e: Exception) {
                runOnUiThread {
                    status.text = "تعذر الاتصال بقاعدة البيانات"
                    Toast.makeText(
                        this@MainActivity,
                        e.message ?: "حدث خطأ",
                        Toast.LENGTH_LONG
                    ).show()
                }
            }
        }
    }
}
