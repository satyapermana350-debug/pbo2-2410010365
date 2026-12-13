# P12 – Integrasi GUI dan Database dengan DAO

## Identitas Mahasiswa

- **Nama:** Dian Satya Permana
- **NPM:** 2410010365
- **Kelas:** 5B Reg BJM Pagi
- **Mata Kuliah:** Pemrograman Berorientasi Objek 2 (PBO2)
- **Proyek:** `p12-dao-jdbc-siperpus`

## Deskripsi Proyek

Proyek ini merupakan pengembangan aplikasi SiPerpus dari Pertemuan 10 dengan menerapkan pola **Data Access Object (DAO)** dan mengintegrasikan aplikasi GUI dengan database MySQL menggunakan JDBC.

Penyimpanan data buku yang sebelumnya menggunakan memori diganti dengan implementasi `BukuDaoJdbc`, sehingga data buku dibaca dan disimpan ke database MySQL.

## Teknologi yang Digunakan

- Java JDK 21
- Apache NetBeans
- Maven
- MySQL 8
- Laragon
- HeidiSQL
- JDBC
- FlatLaf

## Struktur dan Implementasi DAO

Beberapa kelas utama yang digunakan:

- `BukuDao.java`: interface untuk operasi data buku.
- `BukuDaoJdbc.java`: implementasi DAO menggunakan JDBC dan SQL.
- `DataAksesException.java`: menangani kesalahan akses data.
- `Database.java`: mengatur koneksi aplikasi ke database MySQL.
- `BukuController.java`: menghubungkan tampilan dengan DAO.
- `AplikasiBuku.java`: titik awal untuk menjalankan aplikasi.

Pada `AplikasiBuku.java`, implementasi DAO yang digunakan adalah `new BukuDaoJdbc()`.

## Pengujian Aplikasi

Pengujian yang sudah dilakukan:

1. Menjalankan aplikasi dan memastikan data buku tampil dari database MySQL.
2. Melakukan pencarian buku dengan kata kunci `Java`.
3. Menambahkan data buku baru dengan kode `WEB-002`.
4. Mengubah judul buku menjadi `Pemrograman Web Dasar`.
5. Menghapus data buku `WEB-002`.
6. Menutup dan menjalankan kembali aplikasi untuk memastikan data tersimpan di database.

Hasil pengujian menunjukkan bahwa operasi tambah, ubah, hapus, pencarian, dan pembacaan data berjalan. Setelah aplikasi dibuka kembali, jumlah data tetap 9 buku karena data percobaan `WEB-002` sudah dihapus.

## Jawaban Eksperimen Praktikum 6

### Eksperimen 1 – Menambahkan Buku dan Menjalankan Ulang Aplikasi

**Langkah:** Tambahkan satu buku, tutup aplikasi, kemudian jalankan kembali. Bandingkan dengan perilaku aplikasi Pertemuan 10.

**Jawaban:**

Pada aplikasi P12, data buku disimpan ke database MySQL melalui `BukuDaoJdbc`. Setelah buku ditambahkan, data tetap tersimpan meskipun aplikasi ditutup dan dijalankan kembali.

Berbeda dengan aplikasi Pertemuan 10 yang menggunakan `BukuDaoMemori`, data yang disimpan di memori akan hilang ketika aplikasi ditutup karena tidak disimpan secara permanen ke database.

**Hasil pengujian:** Berhasil. Data buku tetap tersimpan setelah aplikasi dijalankan kembali.

### Eksperimen 2 – Menghapus Buku PBO-001

**Langkah:** Pilih buku dengan kode `PBO-001`, kemudian klik tombol Hapus.

**Jawaban:**

Penghapusan buku ditolak apabila buku tersebut masih memiliki riwayat peminjaman yang terhubung melalui foreign key.

Database menjaga hubungan antar tabel agar data buku yang masih digunakan oleh tabel peminjaman tidak dihapus sembarangan.

Pesan kesalahan berasal dari kegagalan operasi database (JDBC), yang ditangani melalui `DataAksesException` dan diteruskan oleh `BukuController` untuk ditampilkan kepada pengguna.

**Hasil pengujian:** Perlu dikonfirmasi melalui percobaan langsung pada aplikasi.

### Eksperimen 3 – Mematikan MySQL dan Melakukan Pencarian

**Langkah:** Klik Stop di Laragon, kemudian klik tombol Cari pada aplikasi.

**Jawaban:**

Ketika server MySQL dihentikan, aplikasi tidak dapat menjalankan pencarian karena koneksi database tidak tersedia.

Operasi JDBC akan mengalami kesalahan koneksi. Kesalahan tersebut ditangani oleh mekanisme penanganan kesalahan pada aplikasi sehingga pengguna mendapatkan pesan kesalahan, bukan aplikasi berhenti tanpa penanganan.

Setelah pengujian, MySQL harus dijalankan kembali agar aplikasi dapat mengakses database.

**Hasil pengujian:** Perlu dikonfirmasi melalui percobaan langsung pada aplikasi.

### Eksperimen 4 – Mengubah Data Melalui HeidiSQL

**Langkah:** Jalankan perintah berikut melalui HeidiSQL:

```sql
UPDATE buku
SET judul = 'Pro Git Edisi 2'
WHERE kode = 'GIT-001';
```

Kemudian klik tombol Cari pada aplikasi.

**Jawaban:**

Data pada tabel aplikasi akan menampilkan judul yang sudah diperbarui karena `BukuDaoJdbc` membaca data langsung dari database MySQL.

Ketika tombol Cari dijalankan, aplikasi mengambil data terbaru dari database. Oleh karena itu, perubahan yang dilakukan melalui HeidiSQL dapat langsung terlihat pada GUI tanpa perlu mengubah data secara manual di aplikasi.

**Hasil pengujian:** Perlu dikonfirmasi melalui percobaan langsung pada aplikasi.

### Eksperimen 5 – Mengganti DAO JDBC dengan DAO Memori

**Langkah:** Ganti:

```java
new BukuDaoJdbc()
```

menjadi:

```java
BukuDaoMemori.denganContoh()
```

Kemudian jalankan aplikasi ketika MySQL mati.

**Jawaban:**

Aplikasi tetap dapat berjalan meskipun MySQL mati karena `BukuDaoMemori` menggunakan penyimpanan data di memori dan tidak membutuhkan koneksi database.

Namun, data yang dikelola hanya berada di memori aplikasi. Data tersebut tidak tersimpan secara permanen ke database dan akan kembali ke data awal ketika aplikasi dijalankan ulang.

**Hasil pengujian:** Perlu dikonfirmasi melalui percobaan langsung pada aplikasi.

## Deklarasi Penggunaan AI

Dalam pengerjaan tugas P12 ini, saya menggunakan **ChatGPT dari OpenAI** sebagai alat bantu pembelajaran dan pengerjaan proyek.

Penggunaan AI dilakukan untuk:

1. Memahami konsep DAO dan integrasi GUI dengan database MySQL menggunakan JDBC.
2. Membantu memahami fungsi dan hubungan antar kelas pada proyek.
3. Membantu proses pemeriksaan dan perbaikan kode Java.
4. Membantu melakukan pengujian koneksi database serta operasi CRUD.
5. Membantu menyusun dokumentasi proyek dan jawaban eksperimen Praktikum 6.

Seluruh proses pengerjaan, pengujian aplikasi, dan pemeriksaan hasil dilakukan kembali oleh saya menggunakan Apache NetBeans, Laragon, MySQL, dan HeidiSQL.

---

**Catatan:** README ini disusun sebagai dokumentasi tugas individu P12. Hasil eksperimen yang belum diuji langsung akan dilengkapi setelah pengamatan dilakukan.
