# SiPerpus - Modul 14: Transaksi dan Laporan

## Identitas

- Nama: Dian Satya Permana
- NPM: 2410010365
- Kelas: 5B
- Mata Kuliah: Pemrograman Berbasis Objek 2 (PBO 2)

## Deskripsi

SiPerpus adalah aplikasi desktop perpustakaan untuk mengelola buku dan anggota, mencatat peminjaman dan pengembalian, serta menampilkan laporan.

Fitur:
- Peminjaman dan pengembalian buku, termasuk denda.
- Daftar peminjaman dengan penyaring tanggal dan status.
- Rekap peminjaman per buku.
- Ekspor laporan ke CSV dan cetak.

## Teknologi

- Java (JDK 21), Swing, FlatLaf
- Apache NetBeans, Maven
- MySQL (`pbo2_perpustakaan`), JDBC
- JUnit

## Struktur Proyek

Package utama: `id.ac.uniska.pbo2.siperpus`

| Bagian | Isi |
|---|---|
| `config` | Koneksi database |
| `model` | Kelas data |
| `dao`, `dao.jdbc`, `dao.memori` | Akses data |
| `service` | Aturan bisnis peminjaman |
| `controller` | Penghubung view dengan service dan DAO |
| `view` | Tampilan Swing |
| `util` | Format, validasi, dan ekspor CSV |

## Cara Menjalankan

1. Nyalakan MySQL di Laragon.
2. Jalankan skrip `database/pbo2_perpustakaan.sql`.
3. Salin `config.example.properties` menjadi `config.properties`, lalu sesuaikan user dan kata sandi MySQL.
4. Buka proyek di Apache NetBeans, lalu pilih Clean and Build.
5. Jalankan `AplikasiSiPerpus`.

## Hasil Pengujian

- Maven `clean install` berhasil.
- 43 unit test berhasil, tanpa kegagalan.
- Peminjaman dan pengembalian berhasil diuji.
- Laporan September 2026 menampilkan 8 transaksi.
- Rekap per buku berhasil ditampilkan.
- Ekspor CSV berhasil dan file tersimpan.
- Tombol Cetak membuka dialog Microsoft Print to PDF.

### Screenshot Hasil Test

![Hasil 43 unit test berhasil](screenshot/test-results-43.png)

## Jawaban Eksperimen

## Praktikum 6

### Eksperimen 1
**Soal:** Apa yang terjadi kalau `IS NULL` diganti `= NULL`?

**Jawaban:** Daftar buku yang belum dikembalikan jadi kosong, walaupun ada buku yang dipinjam. Untuk mencari data kosong di SQL harus memakai `IS NULL`.

### Eksperimen 2
**Soal:** Pinjamkan buku ke anggota yang sama sampai empat kali. Pesan apa yang muncul, dan kelas mana yang menghasilkannya?

**Jawaban:** Pesan yang muncul: "Ahmad Fauzi sudah meminjam 3 buku. Kembalikan salah satu buku terlebih dahulu." Pesan itu dihasilkan oleh kelas `PeminjamanService`.

### Eksperimen 3
**Soal:** Kenapa stok buku langsung berubah setelah buku dikembalikan?

**Jawaban:** Saat buku dikembalikan, `PeminjamanService` menambah stok buku di database. Ketika tab Buku dibuka, aplikasi mengambil ulang data dari database, sehingga stok terbaru langsung tampil tanpa menekan tombol.

## Tugas 2

### Eksperimen 1
**Soal:** Kenapa hasil status Terlambat bisa berbeda di hari lain?

**Jawaban:** Karena aplikasi membandingkan batas pengembalian dengan tanggal hari ini.

### Eksperimen 2
**Soal:** Apakah kolom Denda bisa dijumlahkan di Excel dengan rumus SUM?

**Jawaban:** Bisa. Kolom Denda terbaca sebagai angka sehingga dapat dijumlahkan dengan rumus SUM. Hasil penjumlahannya 91000.

### Eksperimen 3
**Soal:** Apakah PDF hasil cetak memiliki judul dan nomor halaman?

**Jawaban:** Ada. PDF memiliki judul dan nomor halaman "Halaman 1", tetapi judulnya terpotong di bagian "30/09" sehingga tahun akhirnya tidak terlihat.

## Deklarasi Penggunaan AI

Dalam pengerjaan Modul 14 ini, saya menggunakan ChatGPT dan Claude sebagai alat bantu untuk memahami materi dan instruksi tugas, mencari penyebab serta solusi kesalahan program, dan membantu memeriksa kode serta menyusun dokumentasi README. AI digunakan sebagai alat bantu pembelajaran, sedangkan pengujian program dan hasil akhir tetap diperiksa oleh saya sendiri.