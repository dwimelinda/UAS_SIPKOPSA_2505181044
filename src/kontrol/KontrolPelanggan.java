/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package kontrol;

/**
 *
 * @author ASUS
 */

import java.util.ArrayList;
import java.util.List;
import model.Pelanggan;

public class KontrolPelanggan {
    private final List<Pelanggan> daftarPelanggan = new ArrayList<>();

    public void tambahPelanggan(Pelanggan pelanggan) {
        if (pelanggan == null) {
            throw new IllegalArgumentException("Data pelanggan tidak boleh kosong.");
        }
        daftarPelanggan.add(pelanggan);
    }

    public List<Pelanggan> ambilSemuaPelanggan() {
        return daftarPelanggan;
    }
}
