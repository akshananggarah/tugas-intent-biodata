package com.example.biodata

import android.content.ActivityNotFoundException
import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import com.example.biodata.databinding.ActivityDetailBinding

class DetailActivity : AppCompatActivity() {
    private lateinit var binding: ActivityDetailBinding
    private var nama = ""
    private var nim = ""
    private var prodi = ""

    // Menerima data balik dari EditActivity
    private val editBiodata = registerForActivityResult(
        ActivityResultContracts.StartActivityForResult()
    ) { result ->
        if (result.resultCode == RESULT_OK) {
            val data = result.data ?: return@registerForActivityResult
            nama = data.getStringExtra(EditActivity.RESULT_NAMA).orEmpty()
            prodi = data.getStringExtra(EditActivity.RESULT_PRODI).orEmpty()
            tampilkan()
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityDetailBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Ambil dari state tersimpan (setelah rotasi), kalau tidak ada dari extras
        nama = savedInstanceState?.getString(EXTRA_NAMA)
            ?: intent.getStringExtra(EXTRA_NAMA).orEmpty()
        nim = intent.getStringExtra(EXTRA_NIM).orEmpty()
        prodi = savedInstanceState?.getString(EXTRA_PRODI)
            ?: intent.getStringExtra(EXTRA_PRODI).orEmpty()

        if (nama.isBlank() || nim.isBlank()) {
            Toast.makeText(this, "Biodata tidak valid", Toast.LENGTH_SHORT).show()
            finish()
            return
        }
        tampilkan()

        binding.btnEdit.setOnClickListener {
            val intent = Intent(this, EditActivity::class.java).apply {
                putExtra(EditActivity.EXTRA_NAMA, nama)
                putExtra(EditActivity.EXTRA_PRODI, prodi)
            }
            editBiodata.launch(intent)
        }

        binding.btnBagikan.setOnClickListener { bagikan() }
    }

    override fun onSaveInstanceState(outState: Bundle) {
        super.onSaveInstanceState(outState)
        outState.putString(EXTRA_NAMA, nama)
        outState.putString(EXTRA_PRODI, prodi)
    }

    private fun tampilkan() {
        binding.tvNama.text = "Nama: $nama"
        binding.tvNim.text = "NIM: $nim"
        binding.tvProdi.text = "Prodi: ${prodi.ifBlank { "Belum diisi" }}"
    }

    // Implicit Intent: Android menampilkan aplikasi yang bisa berbagi teks
    private fun bagikan() {
        val shareIntent = Intent(Intent.ACTION_SEND).apply {
            type = "text/plain"
            putExtra(Intent.EXTRA_TEXT, "$nama · $nim · $prodi")
        }
        try {
            startActivity(Intent.createChooser(shareIntent, "Bagikan biodata"))
        } catch (error: ActivityNotFoundException) {
            Toast.makeText(this, "Tidak ada aplikasi untuk berbagi", Toast.LENGTH_SHORT).show()
        }
    }

    companion object {
        const val EXTRA_NAMA = "extra_nama"
        const val EXTRA_NIM = "extra_nim"
        const val EXTRA_PRODI = "extra_prodi"
    }
}