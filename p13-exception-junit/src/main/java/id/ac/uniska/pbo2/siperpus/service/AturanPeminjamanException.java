/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package id.ac.uniska.pbo2.siperpus.service;

/**
 * Permintaan yang melanggar aturan perpustakaan, misalnya stok habis.
 * Dibuat checked (turunan Exception) karena pemanggil wajib memikirkan kemungkinan ini
 * dan dapat memperbaikinya, misalnya dengan memberi tahu pengguna.
 */
public class AturanPeminjamanException extends Exception {

    public AturanPeminjamanException(String pesan) {
        super(pesan);
    }
}