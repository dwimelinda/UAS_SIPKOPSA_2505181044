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
import model.Menu;

public class KontrolProduk {
    private final List<Menu> daftarMenu = new ArrayList<>();

    public void tambahMenu(Menu menu) {
        if (menu == null) {
            throw new IllegalArgumentException("Menu tidak boleh kosong.");
        }
        daftarMenu.add(menu);
    }

    public List<Menu> ambilSemuaMenu() {
        return daftarMenu;
    }
}
