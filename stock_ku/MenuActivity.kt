package com.ilham.stock_ku

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity

class MenuActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_menu)

        val btnInput = findViewById<Button>(R.id.btnInput)
        val btnList = findViewById<Button>(R.id.btnList)
        val btnLogout = findViewById<Button>(R.id.btnLogout)

        btnInput.setOnClickListener {
            startActivity(Intent(this, InputActivity::class.java))
        }

        btnList.setOnClickListener {
            startActivity(Intent(this, ListActivity::class.java))
        }

        btnLogout.setOnClickListener {
            startActivity(Intent(this, MainActivity::class.java))
            finish()
        }
    }
}