/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author ASUS
 */

import java.sql.Connection;
import koneksi.KoneksiDB;
import model.BahanBaku;
import model.Kopi;
import model.Menu;
import model.NonKopi;
import model.Transaksi;

public class Main {
    public static void main(String[] args) {
        System.out.println("=== SIPKOPSA - KEDAI KOPI SANUBARI ===");

        Connection conn = KoneksiDB.getInstance().getConnection();
        System.out.println("Status DB    : " + (conn != null ? "Terhubung" : "Simulasi lokal (belum terkoneksi DB)"));

        BahanBaku bijiKopi = new BahanBaku("BHN-01", "Biji Kopi House Blend", 500, "gram");
        BahanBaku susuSegar = new BahanBaku("BHN-02", "Susu UHT Segar", 2000, "ml");

        System.out.println("\n--- Stok Awal ---");
        System.out.println(bijiKopi.getInfoStok());
        System.out.println(susuSegar.getInfoStok());

        Menu kopiSusu = new Kopi("MN-01", "Kopi Susu Sanubari", 18000, "Large", true);
        Menu matchaLatte = new NonKopi("MN-02", "Matcha Latte", 20000, "Gula Aren");

        Transaksi trx001 = new Transaksi("TRX-20261126-001");
        trx001.tambahItemPesanan(kopiSusu, 2);
        trx001.tambahItemPesanan(matchaLatte, 1);

        boolean sukses = trx001.prosesTransaksi(bijiKopi, 15);
        System.out.println("\n--- Hasil Transaksi ---");
        if (sukses) {
            System.out.println("ID Transaksi : " + trx001.getIdTransaksi());
            System.out.println("Tanggal      : " + trx001.getTanggal());
            for (Transaksi.ItemPesanan item : trx001.getDaftarItem()) {
                System.out.println("- " + item.getMenu().getNama() + " x" + item.getQty() + " = Rp" + item.getSubtotal());
            }
            System.out.println("Total Bayar  : Rp" + trx001.getTotalBayar());
        } else {
            System.out.println("Transaksi gagal: stok bahan baku tidak mencukupi.");
        }

        System.out.println("\n--- Stok Setelah Transaksi ---");
        System.out.println(bijiKopi.getInfoStok());
        System.out.println(susuSegar.getInfoStok());
    }
}