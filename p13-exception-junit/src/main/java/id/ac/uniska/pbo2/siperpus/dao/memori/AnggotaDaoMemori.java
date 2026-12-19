/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package id.ac.uniska.pbo2.siperpus.dao.memori;

import id.ac.uniska.pbo2.siperpus.dao.AnggotaDao;
import id.ac.uniska.pbo2.siperpus.model.Anggota;
import java.util.ArrayList;
import java.util.List;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author ASUS
 */
public class AnggotaDaoMemori implements AnggotaDao {

    private final List<Anggota> data = new ArrayList<>();
    private int idBerikutnya = 1;

    @Override
    public List<Anggota> semua() {
        return new ArrayList<>(data);
    }

    @Override
    public List<Anggota> cari(String kataKunci) {
        String kunci = kataKunci.toLowerCase();

        return data.stream()
                .filter(a -> a.npm().toLowerCase().contains(kunci)
                        || a.nama().toLowerCase().contains(kunci))
                .toList();
    }

    @Override
    public Anggota cariId(int id) {
        return data.stream()
                .filter(a -> a.id() == id)
                .findFirst()
                .orElse(null);
    }

    @Override
    public Anggota cariNpm(String npm) {
        return data.stream()
                .filter(a -> a.npm().equals(npm))
                .findFirst()
                .orElse(null);
    }

    @Override
    public Anggota tambah(Anggota anggota) {
        Anggota baru = anggota.denganId(idBerikutnya++);
        data.add(baru);
        return baru;
    }

    @Override
    public void ubah(Anggota anggota) {
        for (int i = 0; i < data.size(); i++) {
            if (data.get(i).id() == anggota.id()) {
                data.set(i, anggota);
                return;
            }
        }
    }

    @Override
    public void hapus(int id) {
        data.removeIf(a -> a.id() == id);
    }
}