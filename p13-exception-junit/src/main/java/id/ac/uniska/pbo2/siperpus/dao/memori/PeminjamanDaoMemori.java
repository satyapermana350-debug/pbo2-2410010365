
package id.ac.uniska.pbo2.siperpus.dao.memori;

import id.ac.uniska.pbo2.siperpus.dao.PeminjamanDao;
import id.ac.uniska.pbo2.siperpus.model.Peminjaman;
import java.util.ArrayList;
import java.util.List;

public class PeminjamanDaoMemori implements PeminjamanDao {

    private final List<Peminjaman> data = new ArrayList<>();
    private int idBerikutnya = 1;

    @Override
    public Peminjaman tambah(Peminjaman peminjaman) {
        Peminjaman baru = new Peminjaman(
                idBerikutnya++,
                peminjaman.anggotaId(),
                peminjaman.bukuId(),
                peminjaman.tanggalPinjam(),
                peminjaman.jatuhTempo(),
                peminjaman.tanggalKembali(),
                peminjaman.denda()
        );

        data.add(baru);
        return baru;
    }

    @Override
    public Peminjaman cariId(int id) {
        return data.stream()
                .filter(p -> p.id() == id)
                .findFirst()
                .orElse(null);
    }

    @Override
    public void ubah(Peminjaman peminjaman) {
        for (int i = 0; i < data.size(); i++) {
            if (data.get(i).id() == peminjaman.id()) {
                data.set(i, peminjaman);
                return;
            }
        }
    }

    @Override
    public int jumlahAktif(int anggotaId) {
        return (int) data.stream()
                .filter(p -> p.anggotaId() == anggotaId)
                .filter(p -> !p.sudahKembali())
                .count();
    }
}
