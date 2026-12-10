/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *
 * @author ASUS
 */

import util.Format;

public class Menu {
    private String kode;
    private String nama;
    private double harga;

    public Menu(String kode, String nama, double harga) {
        if (kode == null || kode.isBlank()) {
            throw new IllegalArgumentException("Kode menu tidak boleh kosong.");
        }
        if (nama == null || nama.isBlank()) {
            throw new IllegalArgumentException("Nama menu tidak boleh kosong.");
        }
        if (harga < 0) {
            throw new IllegalArgumentException("Harga menu tidak boleh negatif.");
        }
        this.kode = kode.trim();
        this.nama = nama.trim();
        this.harga = harga;
    }

    public String getKode() {
        return kode;
    }

    public String getNama() {
        return nama;
    }

    public double getHarga() {
        return harga;
    }

    public void setHarga(double harga) {
        if (harga < 0) {
            throw new IllegalArgumentException("Harga menu tidak boleh negatif.");
        }
        this.harga = harga;
    }

    public double hitungSubtotal(int jumlah) {
        if (jumlah < 1) {
            throw new IllegalArgumentException("Jumlah item minimal 1.");
        }
        return harga * jumlah;
    }

    @Override
    public String toString() {
        return nama + " - " + Format.rupiah(harga);
    }
}