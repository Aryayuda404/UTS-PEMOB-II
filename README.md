README StockKu App

Tentang Aplikasi
StockKu adalah aplikasi inventory management sederhana untuk mencatat dan mengelola stok barang. Dibuat untuk tugas mata kuliah Pemrograman Mobile.

Struktur Folder

StockKu/
├── drawable/          # File gambar, background, icon
├── layout/           # File tampilan UI (XML)
├── values/           # Warna, string, tema
└── stock_ku/         # Source code Kotlin

Isi Folder drawable
File-file background dan icon yang dipakai di UI.

Background:
- login_background.xml - background gradien biru untuk halaman login
- menu_background_gradient.xml - background gradien biru ke cyan
- input_background_gradient.xml - background gradien hijau ke abu-abu
- list_background_gradient.xml - background gradien abu-abu gelap

Tombol:
- button_rounded.xml - tombol putih melengkung
- button_outline_rounded.xml - tombol transparan dengan border putih
- button_save_gradient.xml - tombol simpan efek gradien

Input:
- input_rounded.xml - bentuk kotak melengkung untuk EditText

Icon:
- ic_menu_logo.xml - logo gudang
- ic_barcode.xml - icon untuk input kode barang
- ic_product.xml - icon untuk input nama barang
- ic_quantity.xml - icon untuk input jumlah stok
- ic_person.xml - icon username
- ic_lock.xml - icon password

Isi Folder layout
File-file tampilan halaman aplikasi.

File                       Fungsi
activity_main.xml         Halaman login
activity_menu.xml         Halaman menu utama
activity_input.xml        Halaman tambah stock
activity_list.xml         Halaman daftar stock
list_item_stock.xml       Template item untuk ListView

Isi Folder values
File-file konfigurasi.

- colors.xml - daftar warna yang dipakai
- strings.xml - daftar teks yang dipakai
- themes.xml - tema aplikasi
- styles.xml - style untuk tombol dan komponen

Isi Folder stock_ku (Source Code)
File-file Kotlin untuk logika aplikasi.

File                   Fungsi
MainActivity.kt       Login, cek username password
MenuActivity.kt       Halaman menu, navigasi ke input/list
InputActivity.kt      Simpan data barang ke ArrayList
ListActivity.kt       Tampilkan daftar barang
StockAdapter.kt       Adapter untuk ListView
Barang.kt             Data class (kode, nama, qty)
DataBarang.kt         Object ArrayList untuk menyimpan data

Cara Running

1. Buka project di Android Studio
2. Tunggu gradle sync selesai
3. Klik Run (Shift + F10)
4. Login dengan username dan password (sesuai kode di MainActivity)

Catatan

- Data bersifat sementara, hilang jika app ditutup (belum pakai database)
- Minimal SDK: API 21 (Android 5.0)

Pembuat
Ilham - Semester 4
Pemrograman Mobile
