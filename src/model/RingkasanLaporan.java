/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *
 * @author ASUS
 */
public class RingkasanLaporan {
    private final int jumlahTransaksi;
    private final int totalItemTerjual;
    private final double totalPendapatan;

    public RingkasanLaporan(int jumlahTransaksi, int totalItemTerjual, double totalPendapatan) {
        this.jumlahTransaksi = jumlahTransaksi;
        this.totalItemTerjual = totalItemTerjual;
        this.totalPendapatan = totalPendapatan;
    }

    public int getJumlahTransaksi() { return jumlahTransaksi; }
    public int getTotalItemTerjual() { return totalItemTerjual; }
    public double getTotalPendapatan() { return totalPendapatan; }
}
