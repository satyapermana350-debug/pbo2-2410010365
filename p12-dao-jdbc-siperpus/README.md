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
- `BukuDaoMemori.java`: implementasi DAO yang menyimpan data di memori untuk pembanding/pengujian.
- `DataAksesException.java`: menangani kesalahan akses data.
- `Database.java`: mengatur koneksi aplikasi ke database MySQL.
- `BukuController.java`: menghubungkan tampilan dengan DAO.
- `AplikasiBuku.java`: titik awal untuk menjalankan aplikasi.

Pada konfigurasi aplikasi utama, implementasi DAO yang digunakan adalah `new BukuDaoJdbc()`.

## Pengujian Aplikasi

Pengujian aplikasi yang sudah dilakukan:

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

Berbeda dengan aplikasi Pertemuan 10 yang menggunakan `BukuDaoMemori`, data yang disimpan di memori hanya tersedia selama aplikasi berjalan. Ketika aplikasi ditutup, data yang hanya tersimpan di memori tidak dipertahankan seperti data di MySQL.

**Hasil pengerjaan:** Sudah dicoba. Aplikasi P12 berhasil dijalankan kembali dan data yang tersimpan di MySQL tetap tersedia. Data percobaan `WEB-002` sudah dihapus setelah pengujian CRUD, sehingga aplikasi kembali menampilkan 9 data buku.

### Eksperimen 2 – Menghapus Buku PBO-001

**Langkah:** Pilih buku dengan kode `PBO-001`, kemudian klik tombol Hapus.

**Jawaban:**

Penghapusan buku ditolak apabila buku `PBO-001` masih memiliki riwayat peminjaman yang merujuk ke ID buku tersebut. Hubungan itu dijaga oleh **foreign key** pada tabel peminjaman. MySQL mencegah penghapusan data induk yang masih digunakan oleh data lain agar hubungan antar-data tetap konsisten.

Penolakan berasal dari database MySQL ketika perintah `DELETE` dijalankan melalui JDBC. Kesalahan integritas referensial tersebut diteruskan sebagai kesalahan akses data (`DataAksesException`), kemudian ditangani oleh `BukuController` untuk ditampilkan sebagai pesan kepada pengguna.

**Hasil yang diharapkan berdasarkan struktur database dan implementasi:** Buku tidak terhapus jika masih direferensikan oleh riwayat peminjaman. Pesan yang tampil berasal dari penanganan kesalahan operasi database, bukan pesan validasi yang dibuat oleh tombol Hapus itu sendiri.

### Eksperimen 3 – Mematikan MySQL dan Melakukan Pencarian

**Langkah:** Hentikan server MySQL (sesuai instruksi modul melalui tombol Stop di Laragon), kemudian klik tombol Cari pada aplikasi. Setelah pengamatan, jalankan kembali MySQL.

**Jawaban:**

Ketika MySQL berhenti, `BukuDaoJdbc` tidak dapat memperoleh koneksi untuk menjalankan pencarian. Akibatnya, operasi pencarian mengalami kesalahan koneksi JDBC. Kesalahan tersebut ditangani oleh mekanisme penanganan kesalahan aplikasi melalui `DataAksesException` dan `BukuController`, sehingga pengguna menerima pesan kesalahan dan aplikasi tidak seharusnya berhenti tanpa penanganan.

Isi detail pesan dapat berbeda bergantung pada kondisi server dan driver JDBC, tetapi inti pesannya adalah aplikasi gagal mengakses database karena koneksi MySQL tidak tersedia.

**Hasil yang diharapkan berdasarkan implementasi:** Pencarian gagal selama MySQL mati dan aplikasi menampilkan pesan kesalahan akses database. MySQL perlu dijalankan kembali agar pencarian dapat dilakukan.

### Eksperimen 4 – Mengubah Data Melalui HeidiSQL

**Langkah:** Jalankan perintah berikut melalui HeidiSQL:

```sql
UPDATE buku
SET judul = 'Pro Git Edisi 2'
WHERE kode = 'GIT-001';
```

Kemudian klik tombol Cari pada aplikasi.

**Jawaban:**

Judul buku pada tabel aplikasi dapat berubah menjadi `Pro Git Edisi 2` karena `BukuDaoJdbc` mengambil data langsung dari database MySQL. Ketika pencarian dilakukan, aplikasi menjalankan query ke database dan membaca nilai terbaru. Oleh karena itu, perubahan yang dilakukan melalui HeidiSQL dapat terlihat pada GUI tanpa harus mengubah data melalui form aplikasi.

**Hasil yang diharapkan berdasarkan implementasi:** Jika perintah `UPDATE` berhasil dan pencarian mengambil data `GIT-001`, judul yang ditampilkan adalah `Pro Git Edisi 2`. Setelah pengamatan, kembalikan judul ke nilai semula (`Pro Git`) apabila ingin menjaga data contoh tetap seperti awal.

### Eksperimen 5 – Mengganti DAO JDBC dengan DAO Memori

**Langkah:** Ganti pemilihan DAO pada `AplikasiBuku.java` dari:

```java
BukuDao dao = new BukuDaoJdbc();
```

menjadi:

```java
BukuDao dao = BukuDaoMemori.denganContoh();
```

Pastikan import `BukuDaoMemori` berasal dari package `id.ac.uniska.pbo2.siperpus.dao.memori`. Kemudian jalankan aplikasi saat MySQL mati. Setelah pengamatan, kembalikan kode ke `new BukuDaoJdbc()` seperti semula.

**Jawaban:**

Aplikasi tetap dapat berjalan ketika MySQL mati karena `BukuDaoMemori` menggunakan penyimpanan data di memori dan tidak membutuhkan koneksi ke server MySQL. Dengan demikian, proses menampilkan dan mengelola data contoh dapat dilakukan tanpa mengakses database.

Perbedaannya, data yang dikelola oleh DAO memori hanya berada di memori aplikasi. Data tersebut tidak disimpan secara permanen ke MySQL dan akan kembali ke data contoh ketika aplikasi dimulai ulang.

**Hasil yang diharapkan berdasarkan implementasi:** Aplikasi dapat dijalankan dengan MySQL mati selama `AplikasiBuku` menggunakan `BukuDaoMemori.denganContoh()`. Setelah eksperimen, pemilihan DAO harus dikembalikan ke `new BukuDaoJdbc()` agar aplikasi kembali menggunakan database MySQL.

## Deklarasi Penggunaan AI

Dalam pengerjaan tugas P12 ini, saya menggunakan **ChatGPT dari OpenAI** sebagai alat bantu pembelajaran dan pengerjaan proyek.

Penggunaan AI dilakukan untuk:

1. Memahami konsep DAO dan integrasi GUI dengan database MySQL menggunakan JDBC.
2. Membantu memahami fungsi dan hubungan antar kelas pada proyek.
3. Membantu proses pemeriksaan dan perbaikan kode Java.
4. Membantu memahami proses pengujian koneksi database serta operasi CRUD.
5. Membantu menyusun dokumentasi proyek dan merumuskan jawaban eksperimen Praktikum 6 berdasarkan modul dan implementasi proyek.

Pengerjaan dan pengujian aplikasi dilakukan menggunakan Apache NetBeans, MySQL, Laragon, dan HeidiSQL. Jawaban eksperimen yang diberi keterangan “hasil yang diharapkan berdasarkan implementasi” merupakan analisis dari modul dan kode proyek, bukan klaim bahwa langkah tersebut sudah diamati langsung.

---

**Catatan:** Sebelum pengumpulan akhir, cocokkan hasil yang diharapkan pada Eksperimen 2–5 dengan pengamatan langsung pada aplikasi, khususnya pesan kesalahan yang benar-benar tampil.
