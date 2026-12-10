/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *
 * @author ASUS
 */

public class PemakaianBahan {
    private final BahanBaku bahan;
    private final int jumlah;

    public PemakaianBahan(BahanBaku bahan, int jumlah) {
        if (bahan == null) {
            throw new IllegalArgumentException("Bahan wajib diisi.");
        }
        if (jumlah < 1) {
            throw new IllegalArgumentException("Jumlah pemakaian minimal 1.");
        }
        this.bahan = bahan;
        this.jumlah = jumlah;
    }

    public BahanBaku getBahan() { return bahan; }
    public int getJumlah() { return jumlah; }
}
