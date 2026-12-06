/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package id.ac.uniska.pbo2.p11;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;


/**
 *
 * @author ASUS
 */
public class CrudAnggotaKonsol {

    public static void tambah(String npm, String nama,
            String prodi, String email) {

        String sql = "INSERT INTO anggota (npm, nama, prodi, email) "
                + "VALUES (?, ?, ?, ?)";

        try (Connection conn = KoneksiDatabase.buka();
             PreparedStatement ps = conn.prepareStatement(
                     sql, PreparedStatement.RETURN_GENERATED_KEYS)) {

            ps.setString(1, npm);
            ps.setString(2, nama);
            ps.setString(3, prodi);
            ps.setString(4, email);

            ps.executeUpdate();

            try (ResultSet rs = ps.getGeneratedKeys()) {
                if (rs.next()) {
                    System.out.println("ID anggota baru: " + rs.getLong(1));
                }
            }

        } catch (SQLException e) {
            System.out.println("Gagal menambah anggota: " + e.getMessage());
        }
    }

    public static void tampilkanSemua() {

        String sql = "SELECT npm, nama, prodi FROM anggota ORDER BY npm";

        try (Connection conn = KoneksiDatabase.buka();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                System.out.println(
                        rs.getString("npm") + " | "
                        + rs.getString("nama") + " | "
                        + rs.getString("prodi"));
            }

        } catch (SQLException e) {
            System.out.println("Gagal menampilkan anggota: " + e.getMessage());
        }
    }

    public static void cariNama(String kata) {

        String sql = "SELECT npm, nama, prodi FROM anggota WHERE nama LIKE ?";

        try (Connection conn = KoneksiDatabase.buka();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, "%" + kata + "%");

            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    System.out.println(
                            rs.getString("npm") + " | "
                            + rs.getString("nama") + " | "
                            + rs.getString("prodi"));
                }
            }

        } catch (SQLException e) {
            System.out.println("Gagal mencari anggota: " + e.getMessage());
        }
    }

    public static void ubahEmail(String npm, String emailBaru) {

        String sql = "UPDATE anggota SET email = ? WHERE npm = ?";

        try (Connection conn = KoneksiDatabase.buka();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, emailBaru);
            ps.setString(2, npm);

            int jumlah = ps.executeUpdate();
            System.out.println("Jumlah baris diubah: " + jumlah);

        } catch (SQLException e) {
            System.out.println("Gagal mengubah email: " + e.getMessage());
        }
    }

    public static void hapusNpm(String npm) {

        String sql = "DELETE FROM anggota WHERE npm = ?";

        try (Connection conn = KoneksiDatabase.buka();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, npm);

            int jumlah = ps.executeUpdate();
            System.out.println("Jumlah baris dihapus: " + jumlah);

        } catch (SQLException e) {
            System.out.println("Gagal menghapus anggota: " + e.getMessage());
        }
    }

    public static void main(String[] args) {

        tambah("2410099999", "Anggota Uji", "Teknik Informatika",
                "anggota.uji@example.com");

        System.out.println("\n=== Cari Anggota ===");
        cariNama("Anggota Uji");

        System.out.println("\n=== Ubah Email ===");
        ubahEmail("2410099999", "anggota.baru@example.com");

        System.out.println("\n=== Hapus Anggota ===");
        hapusNpm("2410099999");

        System.out.println("\n=== Uji Foreign Key ===");
        hapusNpm("2410010001");
    }
}