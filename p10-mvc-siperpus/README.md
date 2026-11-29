# p10-mvc-siperpus

Aplikasi data buku **SiPerpus** dengan pola **MVC** dan **DAO di memori**, dibuat untuk Praktikum Pemrograman Berbasis Objek 2 (TIF1508) Pertemuan 10: Class Diagram dan Struktur Proyek MVC.

- **Nama**: Dian Satya Permana
- **NPM**: 2410010365
- **Teknologi**: Java 21, Maven, Swing (GUI Builder Apache NetBeans), FlatLaf 3.5.4

## Fitur

- Menampilkan daftar buku dalam tabel (diurutkan menurut kode).
- Tambah, ubah, dan hapus buku. Klik dua kali pada baris sama dengan menekan tombol Ubah.
- Cari buku berdasarkan kode, judul, atau penulis.
- Validasi form: kode berformat 2 sampai 4 huruf, tanda minus, dan 3 angka (contoh `PBO-001`); judul dan penulis wajib diisi; tahun terbit 1900 sampai tahun berjalan.
- Kode buku tidak boleh ganda. Jika ganda, dialog dibuka kembali dengan isian sebelumnya.
- Data disimpan di memori dan hilang saat aplikasi ditutup. Lima buku contoh dimuat saat aplikasi dibuka.

## Struktur Paket

| Paket | Isi | Peran |
|---|---|---|
| `model` | `Buku` | Data |
| `dao` | `BukuDao` | Kontrak akses data |
| `dao.memori` | `BukuDaoMemori` | Penyimpanan di memori beserta data contoh |
| `view` | `PanelBuku`, `DialogBuku`, `JendelaBuku` (file `.java` dan `.form`), `BukuTableModel` | Tampilan Swing |
| `controller` | `BukuController` | Penghubung view dan DAO |
| (akar) | `AplikasiBuku` | Merakit model, view, dan controller |

Aturan yang dijaga: view tidak memanggil DAO secara langsung, dan DAO tidak mengenal komponen Swing. `BukuController` bergantung pada interface `BukuDao`, bukan pada `BukuDaoMemori`.

## Cara Menjalankan

1. Buka proyek `p10-mvc-siperpus` di Apache NetBeans (JDK 21 atau lebih baru).
2. Klik kanan proyek, pilih **Clean and Build**.
3. Klik kanan `AplikasiBuku.java`, pilih **Run File** (Shift+F6).

## Jawaban Eksperimen Praktikum 6

Setiap eksperimen dikerjakan satu per satu, lalu kode dikembalikan seperti semula.

### Eksperimen 1: mengganti `BukuDaoMemori.denganContoh()` menjadi `new BukuDaoMemori()`

**Hasil:** Aplikasi tetap terbuka, tetapi tabel kosong dan status di bawah tabel menampilkan "Menampilkan 0 buku". Tombol Ubah dan Hapus nonaktif karena tidak ada baris yang bisa dipilih. Lima buku contoh tidak muncul karena data contoh hanya dibuat oleh `denganContoh()`.

**Kelas yang diubah:** Hanya `AplikasiBuku`. `BukuController`, `PanelBuku`, dan kelas lainnya tidak perlu diubah karena semuanya hanya mengenal interface `BukuDao`, bukan cara DAO mengisi datanya. Itu keuntungan memakai interface DAO.

### Eksperimen 2: menambahkan buku berkode `PBO-001`

**Hasil:** Setelah menekan Simpan, muncul pesan kesalahan "Kode PBO-001 sudah dipakai buku lain." Setelah pesan ditutup, dialog Tambah Buku terbuka kembali dan **isiannya masih sama** dengan yang tadi diketik (kode, judul, penulis, tahun, dan stok), sehingga pengguna hanya perlu mengganti kodenya.

**Penjelasan:** Di `BukuController.tambah()`, dialog dibuka di dalam perulangan `while (true)`. Hasil dialog dicek dengan `dao.cariKode(...)`. Jika kode sudah ada, controller meminta view menampilkan pesan, lalu perulangan membuka dialog lagi dengan `isian` sebelumnya sebagai nilai awal. Perulangan berhenti saat kode belum dipakai (data disimpan) atau saat pengguna menekan Batal (dialog mengembalikan `null`).

### Eksperimen 3: memindahkan pemanggilan `dao.hapus` ke dalam `PanelBuku`

**Kelas yang harus diimpor `PanelBuku`:** `BukuDao` dari paket `id.ac.uniska.pbo2.siperpus.dao`. Selain itu `PanelBuku` memerlukan objek DAO, sehingga harus menyimpannya sebagai atribut atau membuatnya sendiri (misalnya dengan `BukuDaoMemori`).

**Mengapa melanggar MVC:**

- Aturan praktis pola MVC menyatakan view tidak memanggil DAO secara langsung. Tanggung jawab view hanya menyusun komponen dan menampilkan data.
- View menjadi bergantung pada lapisan data. Jika penyimpanan diganti dari memori ke database, `PanelBuku` ikut harus diubah.
- Logika aplikasi (konfirmasi, hapus, muat ulang data, pesan status) tersebar di view dan controller sehingga sulit dibaca dan dikerjakan bersama.
- View tidak lagi bisa dipakai ulang dengan sumber data yang berbeda.

### Eksperimen 4: menambahkan `List<Buku> stokHabis();` pada interface `BukuDao`

**Kelas yang langsung gagal dikompilasi:** `BukuDaoMemori`.

**Alasan:** `BukuDaoMemori` menulis `implements BukuDao`. Sebuah kelas yang mengimplementasikan interface wajib mengimplementasikan semua method di interface tersebut. Karena `stokHabis()` belum dibuat di `BukuDaoMemori`, kompiler menolak dengan pesan bahwa kelas itu bukan abstract dan tidak meng-override method abstract `stokHabis()`.

`BukuController`, `PanelBuku`, dan kelas lainnya tetap bisa dikompilasi karena hanya memakai method yang sudah ada. `BukuDaoJdbc` yang direncanakan pada Pertemuan 12 juga akan wajib mengimplementasikan method ini.

### Eksperimen 5: menambahkan tombol Cetak di `PanelBuku` tanpa event

**Hasil:** Tombol muncul di tampilan tetapi tidak melakukan apa-apa saat diklik.

**Kelas yang perlu diubah:** `BukuController`. Controller memasang listener pada tombol dan menjalankan aksinya, sama seperti pada tombol Tambah, Ubah, dan Hapus. `PanelBuku` hanya perlu ditambah getter (misalnya `getCetakButton()`) supaya controller bisa mengakses tombolnya.

**Mengapa bukan `PanelBuku`:** Tugas view hanya menyusun komponen dan menampilkan data. Menanggapi aksi pengguna, memanggil model, lalu memperbarui view adalah tanggung jawab controller. Jika logika cetak ditulis di `PanelBuku`, pemisahan tanggung jawab pada pola MVC hilang.

## Deklarasi Penggunaan AI

Saya menggunakan **Claude (Anthropic)** untuk:

- memandu langkah penyusunan tampilan `PanelBuku`, `DialogBuku`, dan `JendelaBuku` di GUI Builder NetBeans;
- membantu menemukan dan memperbaiki kesalahan kompilasi, seperti kode ganda, import yang kurang, dan letak paket `AplikasiBuku`;
- memeriksa kesesuaian kode proyek dengan modul;
- membantu menyusun dan merapikan draf README ini beserta jawaban eksperimen.

Kode saya jalankan dan uji sendiri di NetBeans, dan jawaban eksperimen saya periksa kembali terhadap hasil menjalankan aplikasi.
