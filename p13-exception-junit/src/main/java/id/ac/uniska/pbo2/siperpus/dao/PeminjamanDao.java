
package id.ac.uniska.pbo2.siperpus.dao;

import id.ac.uniska.pbo2.siperpus.model.Peminjaman;

/**
 * Kontrak akses data untuk peminjaman buku.
 */
public interface PeminjamanDao {

    /**
     * Menyimpan data peminjaman baru.
     */
    Peminjaman tambah(Peminjaman peminjaman);

    /**
     * Mencari data peminjaman berdasarkan ID.
     */
    Peminjaman cariId(int id);

    /**
     * Memperbarui data peminjaman.
     */
    void ubah(Peminjaman peminjaman);

    /**
     * Menghitung jumlah peminjaman aktif milik anggota.
     */
    int jumlahAktif(int anggotaId);
}
