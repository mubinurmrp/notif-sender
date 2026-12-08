package com.mubin.notifsender

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import android.provider.Settings
import android.widget.Button
import android.widget.EditText
import android.widget.LinearLayout
import android.widget.Toast

class MainActivity : Activity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val prefs = getSharedPreferences("cfg", MODE_PRIVATE)

        val layout = LinearLayout(this)
        layout.orientation = LinearLayout.VERTICAL
        layout.setPadding(48, 96, 48, 48)

        val topic = EditText(this)
        topic.hint = "ntfy টপিকের নাম"
        topic.setText(prefs.getString("topic", ""))

        val save = Button(this)
        save.text = "টপিক সেভ করুন"
        save.setOnClickListener {
            prefs.edit().putString("topic", topic.text.toString().trim()).apply()
            Toast.makeText(this, "সেভ হয়েছে", Toast.LENGTH_SHORT).show()
        }

        val access = Button(this)
        access.text = "নোটিফিকেশন অ্যাক্সেস চালু করুন"
        access.setOnClickListener {
            startActivity(Intent(Settings.ACTION_NOTIFICATION_LISTENER_SETTINGS))
        }

        layout.addView(topic)
        layout.addView(save)
        layout.addView(access)
        setContentView(layout)
    }
}
