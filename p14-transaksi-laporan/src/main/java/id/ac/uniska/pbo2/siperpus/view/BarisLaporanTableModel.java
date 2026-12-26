package id.ac.uniska.pbo2.siperpus.view;

import id.ac.uniska.pbo2.siperpus.model.BarisLaporan;
import java.time.LocalDate;
import java.util.List;
import javax.swing.table.AbstractTableModel;

/** Tabel daftar peminjaman. */
public class BarisLaporanTableModel extends AbstractTableModel {

    private static final String[] KOLOM = {
        "ID", "NPM", "Nama Anggota", "Kode Buku",
        "Judul Buku", "Tanggal Pinjam", "Jatuh Tempo",
        "Tanggal Kembali", "Denda", "Status"
    };

    private List<BarisLaporan> data = List.of();
    private LocalDate acuan = LocalDate.now();

    public void setData(List<BarisLaporan> dataBaru, LocalDate acuan) {
        this.data = List.copyOf(dataBaru);
        this.acuan = acuan;
        fireTableDataChanged();
    }

    public void setData(List<BarisLaporan> dataBaru) {
        setData(dataBaru, LocalDate.now());
    }

    public BarisLaporan get(int baris) {
        return data.get(baris);
    }

    @Override
    public int getRowCount() {
        return data.size();
    }

    @Override
    public int getColumnCount() {
        return KOLOM.length;
    }

    @Override
    public String getColumnName(int kolom) {
        return KOLOM[kolom];
    }

    @Override
    public Object getValueAt(int baris, int kolom) {
        BarisLaporan r = data.get(baris);

        return switch (kolom) {
            case 0 -> r.idPeminjaman();
            case 1 -> r.npm();
            case 2 -> r.namaAnggota();
            case 3 -> r.kodeBuku();
            case 4 -> r.judulBuku();
            case 5 -> r.tanggalPinjam();
            case 6 -> r.jatuhTempo();
            case 7 -> r.tanggalKembali();
            case 8 -> r.denda();
            case 9 -> r.status(acuan);
            default -> "";
        };
    }
}