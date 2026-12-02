package com.guimei.esports

import android.app.Activity
import android.graphics.Color
import android.os.Bundle
import android.view.View

/**
 * Minimal first-launch shell for 鬼魅电竞.
 * No extra screens, permissions, network access, or business features yet.
 */
class MainActivity : Activity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        window.statusBarColor = Color.rgb(12, 7, 24)
        window.navigationBarColor = Color.rgb(12, 7, 24)
        window.decorView.systemUiVisibility = 0
        setContentView(View(this).apply {
            setBackgroundColor(Color.rgb(12, 7, 24))
            contentDescription = getString(R.string.app_name)
        })
    }
}
