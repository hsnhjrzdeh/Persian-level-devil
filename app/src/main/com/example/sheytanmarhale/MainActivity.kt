package com.example.sheytanmarhale

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.view.Gravity
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView

class MainActivity : Activity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        var level = 1
        val layout = LinearLayout(this)
        layout.orientation = LinearLayout.VERTICAL
        layout.gravity = Gravity.CENTER
        layout.setBackgroundColor(Color.BLACK)

        val title = TextView(this)
        title.text = "😈 شیطان مرحله 😈"
        title.textSize = 30f
        title.setTextColor(Color.RED)
        title.gravity = Gravity.CENTER

        val info = TextView(this)
        info.text = "به بازی خوش آمدی!\nمرحله ۱"
        info.textSize = 24f
        info.setTextColor(Color.WHITE)
        info.gravity = Gravity.CENTER

        val button = Button(this)
        button.text = "شروع بازی"

        button.setOnClickListener {
            level++
            info.text = "مرحله $level\nآماده‌ای؟"
            button.text = "مرحله بعد"
        }

        layout.addView(title)
        layout.addView(info)
        layout.addView(button)

        setContentView(layout)
    }
}
