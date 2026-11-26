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
import java.util.Date;
import java.util.List;

public class Transaksi {
    public static class ItemPesanan {
        private final Menu menu;
        private final int qty;
        private final double subtotal;

        public ItemPesanan(Menu menu, int qty) {
            this.menu = menu;
            this.qty = qty;
            this.subtotal = menu.hitungHargaJual() * qty;
        }

        public Menu getMenu() {
            return menu;
        }

        public int getQty() {
            return qty;
        }

        public double getSubtotal() {
            return subtotal;
        }
    }

    private final String idTransaksi;
    private final Date tanggal;
    private double totalBayar;
    private final List<ItemPesanan> daftarItem;

    public Transaksi(String idTransaksi) {
        this.idTransaksi = idTransaksi;
        this.tanggal = new Date();
        this.totalBayar = 0.0;
        this.daftarItem = new ArrayList<>();
    }

    public String getIdTransaksi() {
        return idTransaksi;
    }

    public Date getTanggal() {
        return tanggal;
    }

    public List<ItemPesanan> getDaftarItem() {
        return Collections.unmodifiableList(daftarItem);
    }

    public void tambahItemPesanan(Menu menu, int qty) {
        if (menu != null && qty > 0) {
            daftarItem.add(new ItemPesanan(menu, qty));
            hitungTotal();
        }
    }

    public double hitungTotal() {
        double total = 0.0;
        for (ItemPesanan item : daftarItem) {
            total += item.getSubtotal();
        }
        this.totalBayar = total;
        return this.totalBayar;
    }

    public boolean prosesTransaksi(BahanBaku bahanBaku, int pemakaianPerItem) {
        hitungTotal();
        int totalPemakaian = 0;
        for (ItemPesanan item : daftarItem) {
            totalPemakaian += item.getQty() * pemakaianPerItem;
        }

        if (bahanBaku != null && totalPemakaian > 0) {
            return bahanBaku.kurangiStok(totalPemakaian);
        }
        return true;
    }

    public double getTotalBayar() {
        return totalBayar;
    }
}
