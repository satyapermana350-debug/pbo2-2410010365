# P13 – Exception Handling dan Unit Test

## Identitas Mahasiswa

- **Nama:** Dian Satya Permana
- **NPM:** 2410010365
- **Kelas:** 4 B Reg BJM
- **Mata Kuliah:** Pemrograman Berorientasi Objek 2 (PBO2)
- **Pertemuan:** 13
- **Topik:** Exception Handling dan Unit Test

## 1. Deskripsi Proyek

Proyek ini merupakan tugas Praktikum PBO2 Pertemuan 13 dengan topik **Exception Handling dan Unit Test**. Proyek dikembangkan menggunakan Java 21, Maven, dan JUnit 5.

Tujuan pengerjaan proyek ini adalah menerapkan penanganan kesalahan menggunakan exception, membuat custom exception, mencatat aktivitas menggunakan Java Logging, serta menguji aturan bisnis dan validasi program menggunakan unit test.

## 2. Fitur yang Dikerjakan

### 2.1 Custom Exception

- Menggunakan `AturanPeminjamanException` untuk menangani pelanggaran aturan peminjaman.
- Menampilkan pesan kesalahan yang jelas ketika terjadi pelanggaran aturan.

### 2.2 Peminjaman Buku

- Memeriksa keberadaan anggota dan buku.
- Memeriksa ketersediaan stok buku.
- Membatasi jumlah peminjaman aktif.
- Menentukan tanggal jatuh tempo peminjaman.

### 2.3 Pengembalian Buku

- Memeriksa status pengembalian buku.
- Menghitung denda keterlambatan.
- Mengembalikan stok buku setelah transaksi pengembalian berhasil.

### 2.4 Perpanjangan Peminjaman

- Menambah masa peminjaman selama 7 hari.
- Perpanjangan hanya dapat dilakukan satu kali.
- Peminjaman yang terlambat atau sudah dikembalikan tidak dapat diperpanjang.

### 2.5 Validasi Input

- Validasi NPM.
- Validasi email.
- Validasi tahun terbit.
- Validasi kode buku.

### 2.6 Unit Test

- Menggunakan JUnit 5.
- Menggunakan DAO memori untuk pengujian service.
- Menguji aturan peminjaman, pengembalian, perpanjangan, dan validasi input.

## 3. Hasil Pengujian

Pengujian dilakukan menggunakan Maven melalui perintah:

```bash
mvn clean install
```

Hasil pengujian berdasarkan eksekusi terakhir:

| File Pengujian | Jumlah Test | Hasil |
|---|---:|---|
| `PeminjamanServiceTest.java` | 12 | Lulus |
| `PerpanjanganTest.java` | 4 | Lulus |
| `ValidatorTest.java` | 17 | Lulus |
| **Total** | **33** | **Semua lulus** |

Ringkasan hasil pengujian:

```text
Tests run: 33
Failures: 0
Errors: 0
Skipped: 0

BUILD SUCCESS
```

Seluruh 33 unit test berhasil dijalankan tanpa kegagalan berdasarkan hasil pengujian terakhir.

### Screenshot Test Results

Screenshot berikut merupakan bukti hasil pengujian seluruh unit test menggunakan Apache NetBeans.

![Hasil Unit Test NetBeans](screenshots/test-results.png)

## 4. Hasil Demo Peminjaman

Program `DemoPeminjaman` berhasil dijalankan untuk memperlihatkan proses peminjaman dan pengembalian buku.

Hasil demonstrasi:

1. Siti berhasil meminjam buku.
2. Budi ditolak meminjam buku yang sama karena stok habis.
3. Siti berhasil mengembalikan buku dengan denda Rp3.000 karena terlambat.
4. Pengembalian kedua oleh Siti ditolak karena buku sudah dikembalikan.

Ringkasan hasil eksekusi:

```text
Siti meminjam buku: berhasil, jatuh tempo 2026-12-08
Budi meminjam buku yang sama: ditolak, Stok buku "Don't Make Me Think" sedang habis.
Siti mengembalikan pada 11 Desember: berhasil, denda Rp3000
Siti mengembalikan sekali lagi: ditolak, Buku pada peminjaman ini sudah dikembalikan.

BUILD SUCCESS
```

## 5. Catatan Eksperimen Praktikum 6

Eksperimen Praktikum 6 membahas pengaruh perubahan kode terhadap aturan bisnis dan hasil unit test. Setiap perubahan dilakukan sementara untuk melihat apakah pengujian dapat mendeteksi perubahan tersebut. Setelah setiap eksperimen, kode dikembalikan ke kondisi semula.

### Eksperimen 1 – Mengubah `DENDA_PER_HARI`

**Perubahan:**

Mengubah nilai konstanta `DENDA_PER_HARI` dari `1000` menjadi `2000`.

**Hasil pengujian:**

- Tests run: 12
- Failures: 3
- Errors: 0
- Skipped: 0
- BUILD FAILURE

Tiga pengujian gagal karena nilai denda aktual menjadi dua kali lipat dari nilai yang diharapkan oleh unit test. Contohnya, denda yang diharapkan Rp1.000 menjadi Rp2.000, sedangkan denda Rp3.000 menjadi Rp6.000.

**Kesimpulan:**

Perubahan nilai konstanta memengaruhi hasil perhitungan denda. Unit test dapat mendeteksi perubahan perilaku program yang tidak sesuai dengan nilai yang diharapkan.

### Eksperimen 2 – Menghapus `Math.max()` pada `hitungDenda`

**Perubahan:**

Mengubah perhitungan:

```java
Math.max(0, hariTerlambat) * DENDA_PER_HARI
```

Menjadi:

```java
hariTerlambat * DENDA_PER_HARI
```

**Hasil pengujian:**

- Tests run: 12
- Failures: 1
- Errors: 0
- Skipped: 0
- BUILD FAILURE

Satu pengujian gagal karena denda yang seharusnya Rp0 justru menghasilkan -Rp2.000 ketika jumlah hari keterlambatan bernilai negatif.

**Kesimpulan:**

Penggunaan `Math.max(0, hariTerlambat)` diperlukan untuk mencegah nilai denda menjadi negatif.

### Eksperimen 3 – Menonaktifkan Pemeriksaan `sudahKembali()`

**Perubahan:**

Menghapus sementara pemeriksaan apakah peminjaman sudah dikembalikan pada proses pengembalian buku.

**Hasil pengujian:**

- Tests run: 12
- Failures: 1
- Errors: 0
- Skipped: 0
- BUILD FAILURE

Satu pengujian gagal, yaitu `kembalikanDuaKaliDitolak`. Sistem tidak lagi melempar `AturanPeminjamanException` ketika buku dikembalikan untuk kedua kalinya.

**Kesimpulan:**

Pemeriksaan status pengembalian diperlukan untuk mencegah transaksi pengembalian ganda.

### Eksperimen 4 – Menghapus Anotasi `@BeforeEach`

**Perubahan:**

Menghapus sementara anotasi `@BeforeEach` pada method `siapkanData()` di `PeminjamanServiceTest`.

**Hasil pengujian:**

- Tests run: 12
- Failures: 1
- Errors: 7
- Skipped: 0
- BUILD FAILURE

Satu pengujian gagal dan tujuh pengujian mengalami error. Error terjadi karena data awal seperti buku, anggota, dan DAO tidak diinisialisasi sebelum pengujian dijalankan. Akibatnya, beberapa pengujian mengalami `NullPointerException`.

**Kesimpulan:**

Anotasi `@BeforeEach` diperlukan agar method `siapkanData()` dijalankan sebelum setiap pengujian, sehingga setiap test mendapatkan kondisi awal yang sesuai.

### Ringkasan Eksperimen

| Eksperimen | Failures | Errors | Hasil |
|---|---:|---:|---|
| Mengubah `DENDA_PER_HARI` | 3 | 0 | BUILD FAILURE |
| Menghapus `Math.max()` | 1 | 0 | BUILD FAILURE |
| Menonaktifkan `sudahKembali()` | 1 | 0 | BUILD FAILURE |
| Menghapus `@BeforeEach` | 1 | 7 | BUILD FAILURE |

Setelah seluruh eksperimen selesai, kode dikembalikan ke kondisi semula. Pengujian akhir menggunakan `mvn clean install` berhasil menjalankan seluruh 33 unit test tanpa kegagalan.

## 6. Deklarasi Penggunaan AI

Dalam pengerjaan tugas Modul 13 ini, saya menggunakan ChatGPT sebagai alat bantu untuk:

1. Memahami konsep Exception Handling dan Unit Test.
2. Membantu memeriksa dan memperbaiki kode program.
3. Memahami penggunaan JUnit 5 dan pengujian menggunakan Maven.
4. Membantu menganalisis hasil pengujian dan pesan kesalahan.
5. Membantu menyusun dokumentasi proyek dalam README.md.

Kode program tetap diperiksa dan dijalankan menggunakan Apache NetBeans dan Maven.

## 7. Kesimpulan

Praktikum PBO2 Pertemuan 13 telah dikerjakan dengan menerapkan Exception Handling, custom exception, Java Logging, validasi input, serta unit test menggunakan JUnit 5.

Fitur peminjaman, pengembalian, dan perpanjangan peminjaman telah diterapkan sesuai aturan yang dikerjakan dalam proyek.

Berdasarkan hasil pengujian Maven terakhir, sebanyak 33 unit test berhasil dijalankan dengan rincian:

- 33 test berhasil.
- 0 failures.
- 0 errors.
- 0 skipped.
- Status build: `BUILD SUCCESS`.

Dengan demikian, proyek berhasil dibangun dan seluruh pengujian unit test yang telah dijalankan menunjukkan hasil lulus.