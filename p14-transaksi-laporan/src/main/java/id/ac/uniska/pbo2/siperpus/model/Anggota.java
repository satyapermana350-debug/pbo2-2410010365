/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package id.ac.uniska.pbo2.siperpus.model;

/**
 *
 * @author ASUS
 */
/** Data anggota perpustakaan. Email boleh kosong (null). */
public record Anggota(int id, String npm, String nama, String prodi, String email) {

    public Anggota denganId(int idBaru) {
        return new Anggota(idBaru, npm, nama, prodi, email);
    }
}