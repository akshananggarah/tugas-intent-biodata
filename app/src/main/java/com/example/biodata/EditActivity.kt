package com.example.biodata

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.biodata.databinding.ActivityEditBinding

class EditActivity : AppCompatActivity() {
    private lateinit var binding: ActivityEditBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityEditBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Isi form dengan data lama (hanya saat pertama dibuka)
        if (savedInstanceState == null) {
            binding.etNama.setText(intent.getStringExtra(EXTRA_NAMA).orEmpty())
            binding.etProdi.setText(intent.getStringExtra(EXTRA_PRODI).orEmpty())
        }

        binding.btnSimpan.setOnClickListener {
            val nama = binding.etNama.text.toString().trim()
            val prodi = binding.etProdi.text.toString().trim()

            if (nama.isBlank() || prodi.isBlank()) {
                Toast.makeText(this, "Lengkapi data", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val result = Intent().apply {
                putExtra(RESULT_NAMA, nama)
                putExtra(RESULT_PRODI, prodi)
            }
            setResult(RESULT_OK, result)
            finish()
        }

        binding.btnBatal.setOnClickListener { finish() }
    }

    companion object {
        const val EXTRA_NAMA = "extra_nama"
        const val EXTRA_PRODI = "extra_prodi"
        const val RESULT_NAMA = "result_nama"
        const val RESULT_PRODI = "result_prodi"
    }
}