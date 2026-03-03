package com.example.pemmobsatu

import android.content.Intent // Wajib diimport untuk pindah halaman
import android.os.Bundle
import android.widget.Button // Import komponen Button
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        // Mengatur padding agar UI tidak terpotong notch/status bar
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        // --- LOGIKA PINDAH HALAMAN INNOBRIDGE ---

        // 1. Deklarasi tombol berdasarkan ID yang ada di XML tadi
        val btnExplore = findViewById<Button>(R.id.btnGetStarted)

        // 2. Memberi instruksi ketika tombol diklik
        btnExplore.setOnClickListener {
            // Analogi: Barista (Kotlin) membuat surat jalan (Intent)
            // Dari halaman ini (this) menuju halaman kedua (SecondActivity)
            val intent = Intent(this, SecondActivity::class.java)

            // Jalankan instruksi pindah halaman
            startActivity(intent)
        }
    }
}