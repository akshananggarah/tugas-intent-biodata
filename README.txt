LAPORAN TUGAS PEMROGRAMAN MOBILE
Aplikasi Biodata (Android Intent)

Nama          : Akshan
NIM           : 2409020217
Program Studi : Teknologi Informasi


1. APLIKASINYA TENTANG APA
--------------------------
Ini aplikasi biodata sederhana. Kita isi nama, NIM, dan prodi, lalu datanya
ditampilkan di layar lain. Datanya juga bisa diedit dan dibagikan.

Dibuat dengan Kotlin, tampilannya pakai XML dan View Binding.
Minimal bisa jalan di Android API 24.


2. ADA LAYAR APA SAJA
---------------------
MainActivity   : tempat isi biodata. Semua kolom harus diisi.
DetailActivity : menampilkan biodata. Ada tombol Edit dan Bagikan.
EditActivity   : untuk ubah nama dan prodi. Ada tombol Simpan dan Batal.


3. CARA INTENT DIPAKAI
----------------------
a. Pindah layar sambil bawa data (explicit Intent)

   val intent = Intent(this, DetailActivity::class.java).apply {
       putExtra(DetailActivity.EXTRA_NAMA, nama)
       putExtra(DetailActivity.EXTRA_NIM, nim)
       putExtra(DetailActivity.EXTRA_PRODI, prodi)
   }
   startActivity(intent)

   Disebut explicit karena layar tujuannya sudah ditentukan.

b. Ambil datanya di layar detail

   nim = intent.getStringExtra(EXTRA_NIM).orEmpty()

c. Kirim balik hasil edit (Activity Result API)
   Setelah klik Simpan, EditActivity mengirim data baru pakai setResult()
   lalu menutup layarnya dengan finish(). DetailActivity menerima datanya
   lewat registerForActivityResult.

d. Bagikan biodata (implicit Intent)
   Pakai ACTION_SEND dan createChooser, jadi muncul pilihan aplikasi.
   Kalau tidak ada aplikasi yang bisa, muncul pesan dan aplikasi tidak
   tertutup.


4. CARA MENJALANKAN
-------------------
1. Buka folder Biodata di Android Studio.
2. Tunggu Gradle Sync selesai.
3. Pilih emulator atau HP, lalu klik Run.


5. HASIL UJI COBA
-----------------
Isi tanda [ ] dengan [v] setelah dicoba.

[ ] Ada kolom kosong: muncul "Lengkapi biodata"
[ ] Data lengkap: tampil di layar detail
[ ] Edit lalu Simpan: datanya berubah
[ ] Edit lalu Batal: datanya tetap
[ ] Layar diputar setelah edit: perubahan tidak hilang
[ ] Klik Bagikan: muncul pilihan aplikasi


6. KESIMPULAN
-------------
Dari tugas ini, Intent bisa dipakai untuk pindah layar sekaligus membawa
data. Explicit Intent untuk layar di aplikasi sendiri, sedangkan implicit
Intent untuk minta bantuan aplikasi lain, misalnya saat berbagi teks.
