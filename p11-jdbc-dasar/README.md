# P11 – Akses Database dengan JDBC

## Identitas Mahasiswa

- **Nama:** Dian Satya Permana
- **NPM:** 2410010365
- **Kelas:** 4 B Reg BJM
- **Mata Kuliah:** Pemrograman Berorientasi Objek 2 (PBO2)
- **Proyek:** `p11-jdbc-dasar`

## Deskripsi

Proyek ini merupakan latihan akses database menggunakan Java Database Connectivity (JDBC). Program terhubung ke database MySQL `pbo2_perpustakaan` untuk melakukan operasi CRUD (Create, Read, Update, Delete) pada data anggota perpustakaan.

Koneksi database diatur melalui file konfigurasi `config.properties`, sedangkan akses database dilakukan menggunakan JDBC dan `PreparedStatement`.

## Persiapan Menjalankan Program

1. Jalankan Laragon dan pastikan layanan MySQL aktif.
2. Pastikan database `pbo2_perpustakaan` sudah tersedia.
3. Pastikan file `config.properties` tersedia di folder utama proyek dengan konfigurasi lokal yang sesuai.
4. Buka proyek `p11-jdbc-dasar` melalui NetBeans.
5. Jalankan kelas yang ingin diuji menggunakan **Run File**.

**Catatan:** File `config.properties` berisi konfigurasi lokal dan tidak disertakan ke GitHub. Gunakan `config.example.properties` sebagai contoh konfigurasi. Sesuaikan nama database, username, dan password dengan pengaturan MySQL masing-masing.

## Implementasi CrudAnggotaKonsol

Kelas `CrudAnggotaKonsol` digunakan untuk mengelola data anggota perpustakaan melalui operasi berikut:

- **Create:** menambahkan data anggota baru dan mengambil ID yang dihasilkan database menggunakan `getGeneratedKeys()`.
- **Read:** menampilkan dan mencari data anggota.
- **Update:** mengubah alamat email anggota.
- **Delete:** menghapus data anggota berdasarkan NPM.
- **Pengujian Foreign Key:** mencoba menghapus anggota yang masih memiliki data peminjaman untuk menguji keterkaitan antartabel.

Operasi SQL menggunakan `PreparedStatement` agar nilai masukan diperlakukan sebagai parameter, bukan digabungkan langsung ke dalam perintah SQL.

## Screenshot Hasil CrudAnggotaKonsol

Screenshot berikut menunjukkan hasil pengujian CRUD anggota dan pengujian Foreign Key.

![Hasil CrudAnggotaKonsol](screenshots/crud-anggota.jpg)

## Hasil Pengujian CrudAnggotaKonsol

Berdasarkan pengujian yang telah dilakukan, program menampilkan hasil berikut:

- ID anggota baru berhasil dibuat.
- Data anggota uji berhasil ditemukan.
- Perubahan email berhasil dilakukan dengan jumlah baris berubah sebanyak 1.
- Penghapusan anggota uji berhasil dilakukan dengan jumlah baris terhapus sebanyak 1.
- Penghapusan anggota yang masih memiliki relasi peminjaman ditolak oleh database karena terdapat Foreign Key.

Contoh pesan pengujian Foreign Key:

```text
Gagal menghapus anggota: Cannot delete or update a parent row: a foreign key constraint fails
```

Pesan tersebut menunjukkan bahwa database menjaga integritas referensial. Data anggota yang masih digunakan oleh tabel peminjaman tidak dapat dihapus selama data yang merujuk kepadanya masih ada.

## Jawaban Praktikum 6

### Eksperimen 1 – Menghentikan MySQL melalui Laragon

**Langkah:** Menghentikan layanan MySQL melalui Laragon, kemudian menjalankan `UjiKoneksi.java`.

**Hasil pengujian:**

```text
Koneksi gagal: Communications link failure

The last packet sent successfully to the server was 0 milliseconds ago.
The driver has not received any packets from the server.
```

**Penjelasan:** Koneksi database gagal karena layanan MySQL dihentikan. JDBC membutuhkan server MySQL yang aktif agar aplikasi Java dapat terhubung ke database.

### Eksperimen 2 – Mengubah Nama File Konfigurasi

**Langkah:** Mengubah sementara nama `config.properties` menjadi `config.txt`, kemudian menjalankan `UjiKoneksi.java`.

**Hasil pengujian:**

```text
Exception in thread "main" java.lang.IllegalStateException:
File config.properties tidak ditemukan. Salin config.example.properties menjadi config.properties.
```

**Sumber kesalahan:** Kesalahan berasal dari metode `bacaKonfigurasi()` pada kelas `KoneksiDatabase`.

**Penjelasan:** Program mencari file konfigurasi dengan nama `config.properties`. Ketika nama file diubah, program tidak dapat menemukan konfigurasi koneksi database.

**Setelah percobaan:** Nama file dikembalikan menjadi `config.properties`.

### Eksperimen 3 – Menggunakan Kode Buku yang Sudah Terdaftar

**Langkah:** Pada `CrudBukuKonsol`, mengubah kode buku yang digunakan untuk penambahan data dari `PBO-101` menjadi `PBO-001`, kemudian menjalankan program.

**Hasil pengujian:**

```text
java.sql.SQLIntegrityConstraintViolationException:
Duplicate entry 'PBO-001' for key 'buku.kode'
```

**Constraint yang menyebabkan penolakan:** `UNIQUE` pada kolom `buku.kode`.

**Penjelasan:** Penambahan data ditolak karena kode `PBO-001` sudah digunakan oleh data buku lain. Constraint `UNIQUE` memastikan setiap kode buku berbeda dan tidak boleh digunakan lebih dari satu kali.

**Setelah percobaan:** Kode buku dikembalikan menjadi `PBO-101`.

### Eksperimen 4 – Menghapus Pengisian Parameter PreparedStatement

**Langkah:** Pada metode `cariJudul()`, menghapus sementara baris:

```java
ps.setString(1, "%" + kata + "%");
```

Kemudian menjalankan program.

**Hasil pengujian:**

```text
java.sql.SQLException: No value specified for parameter 1
```

**Penjelasan:** Eksekusi query gagal karena parameter pertama pada perintah SQL belum diberi nilai. Tanda tanya (`?`) pada SQL merupakan parameter yang harus diisi menggunakan metode seperti `setString()`. Jika pengisian parameter dihapus, `PreparedStatement` tidak memiliki nilai untuk parameter tersebut.

**Setelah percobaan:** Baris `ps.setString(1, "%" + kata + "%")` dikembalikan agar fitur pencarian judul dapat berjalan kembali.

## Pernyataan Penggunaan AI

Dalam pengerjaan proyek ini, saya menggunakan **ChatGPT** sebagai alat bantu untuk:

1. Memahami konsep JDBC, koneksi database, `PreparedStatement`, dan operasi CRUD.
2. Membantu menelusuri serta memperbaiki kesalahan program.
3. Mendapatkan panduan langkah demi langkah saat menjalankan dan menguji program.
4. Membantu menyusun dokumentasi proyek pada file README.

Implementasi, proses menjalankan program, dan pengujian dilakukan menggunakan NetBeans, Java, Laragon, dan MySQL.

## Kesimpulan

Melalui proyek ini, saya mempelajari cara menghubungkan aplikasi Java dengan database MySQL menggunakan JDBC. Saya juga mempraktikkan operasi CRUD, penggunaan `PreparedStatement`, pembacaan konfigurasi database, serta pengujian constraint Foreign Key dan integritas data.