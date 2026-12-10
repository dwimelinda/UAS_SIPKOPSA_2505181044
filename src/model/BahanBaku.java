/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *
 * @author ASUS
 */

public class BahanBaku {
    private String kodeBahan;
    private String namaBahan;
    private int stok;
    private int batasMinimum;

    public BahanBaku(String kodeBahan, String namaBahan, int stok, int batasMinimum) {
        if (kodeBahan == null || kodeBahan.isBlank()) {
            throw new IllegalArgumentException("Kode bahan baku tidak boleh kosong.");
        }
        if (namaBahan == null || namaBahan.isBlank()) {
            throw new IllegalArgumentException("Nama bahan baku tidak boleh kosong.");
        }
        if (stok < 0 || batasMinimum < 0) {
            throw new IllegalArgumentException("Stok dan batas minimum tidak boleh negatif.");
        }
        this.kodeBahan = kodeBahan.trim();
        this.namaBahan = namaBahan.trim();
        this.stok = stok;
        this.batasMinimum = batasMinimum;
    }

    public String getKodeBahan() {
        return kodeBahan;
    }

    public String getNamaBahan() {
        return namaBahan;
    }

    public int getStok() {
        return stok;
    }

    public int getBatasMinimum() {
        return batasMinimum;
    }

    public boolean isStokMenipis() {
        return stok <= batasMinimum;
    }

    public void tambahStok(int jumlahMasuk) {
        if (jumlahMasuk <= 0) {
            throw new IllegalArgumentException("Jumlah penambahan stok harus lebih dari 0.");
        }
        this.stok += jumlahMasuk;
    }

    public void kurangiStok(int jumlahDipakai) {
        if (jumlahDipakai <= 0) {
            throw new IllegalArgumentException("Jumlah pemakaian bahan baku harus lebih dari 0.");
        }
        if (jumlahDipakai > stok) {
            throw new IllegalStateException(
                    "Stok " + namaBahan + " tidak mencukupi (tersedia: " + stok + ", diminta: " + jumlahDipakai + ")."
            );
        }
        this.stok -= jumlahDipakai;
    }

    @Override
    public String toString() {
        return "[" + kodeBahan + "] " + namaBahan + " (Stok: " + stok + ")";
    }
}