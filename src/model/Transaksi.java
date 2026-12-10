/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *
 * @author ASUS
 */

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Transaksi {
    private final String kodeTransaksi;
    private final Menu menu;
    private final BahanBaku bahanBaku;               // bahan utama (pertama di resep)
    private final List<PemakaianBahan> pemakaian;    // semua bahan yang terpakai
    private final int jumlah;
    private final double totalBayar;

    // Konstruktor lama (tetap dipertahankan agar kode lain tidak rusak)
    public Transaksi(String kodeTransaksi, Menu menu, BahanBaku bahanBaku, int jumlah, double totalBayar) {
        this(kodeTransaksi, menu, bahanBaku, jumlah, totalBayar, new ArrayList<>());
    }

    // Konstruktor baru: bahan ditentukan oleh resep
    public Transaksi(String kodeTransaksi, Menu menu, List<PemakaianBahan> pemakaian,
                     int jumlah, double totalBayar) {
        this(kodeTransaksi, menu, ambilBahanUtama(pemakaian), jumlah, totalBayar,
                new ArrayList<>(pemakaian));
    }

    private Transaksi(String kodeTransaksi, Menu menu, BahanBaku bahanBaku, int jumlah,
                      double totalBayar, List<PemakaianBahan> pemakaian) {
        if (kodeTransaksi == null || kodeTransaksi.isBlank()) {
            throw new IllegalArgumentException("Kode transaksi tidak boleh kosong.");
        }
        if (menu == null || bahanBaku == null) {
            throw new IllegalArgumentException("Menu dan bahan baku wajib diisi.");
        }
        if (jumlah < 1) {
            throw new IllegalArgumentException("Jumlah transaksi minimal 1.");
        }
        if (totalBayar < 0) {
            throw new IllegalArgumentException("Total bayar tidak boleh negatif.");
        }
        this.kodeTransaksi = kodeTransaksi.trim();
        this.menu = menu;
        this.bahanBaku = bahanBaku;
        this.pemakaian = pemakaian;
        this.jumlah = jumlah;
        this.totalBayar = totalBayar;
    }

    private static BahanBaku ambilBahanUtama(List<PemakaianBahan> pemakaian) {
        if (pemakaian == null || pemakaian.isEmpty()) {
            throw new IllegalArgumentException("Menu belum memiliki bahan/resep.");
        }
        return pemakaian.get(0).getBahan();
    }

    public String getKodeTransaksi() { return kodeTransaksi; }
    public Menu getMenu() { return menu; }
    public BahanBaku getBahanBaku() { return bahanBaku; }
    public List<PemakaianBahan> getPemakaian() { return Collections.unmodifiableList(pemakaian); }
    public int getJumlah() { return jumlah; }
    public double getTotalBayar() { return totalBayar; }
}