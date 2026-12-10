/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *
 * @author ASUS
 */

public class RingkasanPelanggan {
    private final String namaPelanggan;
    private final int jumlahKunjungan;
    private final double totalBelanja;

    public RingkasanPelanggan(String namaPelanggan, int jumlahKunjungan, double totalBelanja) {
        this.namaPelanggan = namaPelanggan;
        this.jumlahKunjungan = jumlahKunjungan;
        this.totalBelanja = totalBelanja;
    }

    public String getNamaPelanggan() { return namaPelanggan; }
    public int getJumlahKunjungan() { return jumlahKunjungan; }
    public double getTotalBelanja() { return totalBelanja; }
}
