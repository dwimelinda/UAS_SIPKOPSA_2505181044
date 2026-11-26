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
    private String idBahan;
    private String namaBahan;
    private int stok;
    private String satuan;

    public BahanBaku(String idBahan, String namaBahan, int stok, String satuan) {
        this.idBahan = idBahan;
        this.namaBahan = namaBahan;
        this.stok = stok;
        this.satuan = satuan;
    }

    public String getIdBahan() {
        return idBahan;
    }

    public String getNamaBahan() {
        return namaBahan;
    }

    public int getStok() {
        return stok;
    }

    public String getSatuan() {
        return satuan;
    }

    public void tambahStok(int jumlah) {
        if (jumlah > 0) {
            this.stok += jumlah;
        }
    }

    public boolean kurangiStok(int jumlah) {
        if (jumlah <= 0) {
            return false;
        }
        if (this.stok < jumlah) {
            return false;
        }
        this.stok -= jumlah;
        return true;
    }

    public String getInfoStok() {
        return "[" + idBahan + "] " + namaBahan + ": " + stok + " " + satuan;
    }
}
