/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package kontrol;

/**
 *
 * @author ASUS
 */

import model.BahanBaku;

public class KontrolStok {

    public void tambahStok(BahanBaku bahan, int jumlahTambah) {
        if (bahan == null) {
            throw new IllegalArgumentException("Bahan baku tidak boleh kosong.");
        }
        bahan.tambahStok(jumlahTambah);
    }

    public boolean cekPerluRestock(BahanBaku bahan) {
        return bahan != null && bahan.isStokMenipis();
    }
}
