package id.ac.uniska.pbo2.siperpus.dao;



import id.ac.uniska.pbo2.siperpus.model.Anggota;
import java.util.List;

public interface AnggotaDao {
    List<Anggota> semua();

    List<Anggota> cari(String kataKunci);

    Anggota cariId(int id);

    Anggota cariNpm(String npm);

    Anggota tambah(Anggota anggota);

    void ubah(Anggota anggota);

    void hapus(int id);
}