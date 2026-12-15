package com.example.biodata

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.biodata.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.btnLihatDetail.setOnClickListener {
            val nama = binding.etNama.text.toString().trim()
            val nim = binding.etNim.text.toString().trim()
            val prodi = binding.etProdi.text.toString().trim()

            if (nama.isBlank() || nim.isBlank() || prodi.isBlank()) {
                Toast.makeText(this, "Lengkapi biodata", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            // Explicit Intent: tujuan jelas, data dikirim lewat extras
            val intent = Intent(this, DetailActivity::class.java).apply {
                putExtra(DetailActivity.EXTRA_NAMA, nama)
                putExtra(DetailActivity.EXTRA_NIM, nim)
                putExtra(DetailActivity.EXTRA_PRODI, prodi)
            }
            startActivity(intent)
        }
    }
}