package com.ilham.stock_ku

import android.os.Bundle
import android.widget.Button
import android.widget.ListView
import androidx.appcompat.app.AppCompatActivity

class ListActivity : AppCompatActivity() {

    private lateinit var listView: ListView
    private lateinit var btnBack: Button
    private lateinit var adapter: StockAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_list)

        listView = findViewById(R.id.listView)
        btnBack = findViewById(R.id.btnBack)

        adapter = StockAdapter(this, DataBarang.list)
        listView.adapter = adapter

        btnBack.setOnClickListener {
            finish()
        }
    }
}