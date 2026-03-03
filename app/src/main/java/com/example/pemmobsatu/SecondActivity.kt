package com.example.pemmobsatu

import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class SecondActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_second)

        // Contoh interaksi sederhana
        val btnApply = findViewById<android.widget.Button>(R.id.btnApply)
        btnApply.setOnClickListener {
            // Memberi feedback singkat saat mahasiswa ingin submit ide
            Toast.makeText(this, "Membuka form pengajuan abstrak...", Toast.LENGTH_SHORT).show()
        }
    }
}