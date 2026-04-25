package com.ilham.stock_ku

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class InputActivity : AppCompatActivity() {

    private lateinit var etKode: EditText
    private lateinit var etNama: EditText
    private lateinit var etQty: EditText
    private lateinit var btnSave: Button
    private lateinit var btnBack: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_input)

        etKode = findViewById(R.id.etKode)
        etNama = findViewById(R.id.etNama)
        etQty = findViewById(R.id.etQty)
        btnSave = findViewById(R.id.btnSave)
        btnBack = findViewById(R.id.btnBack)

        btnSave.setOnClickListener {
            val kode = etKode.text.toString().trim()
            val nama = etNama.text.toString().trim()
            val qty = etQty.text.toString().trim()

            if (kode.isEmpty() || nama.isEmpty() || qty.isEmpty()) {
                Toast.makeText(this, "Harap isi semua field!", Toast.LENGTH_SHORT).show()
            } else {
                val barang = Barang(kode, nama, qty)
                DataBarang.list.add(barang)
                Toast.makeText(this, "Data berhasil disimpan!", Toast.LENGTH_SHORT).show()
                clearForm()
            }
        }

        btnBack.setOnClickListener {
            finish()
        }
    }

    private fun clearForm() {
        etKode.text.clear()
        etNama.text.clear()
        etQty.text.clear()
        etKode.requestFocus()
    }
}