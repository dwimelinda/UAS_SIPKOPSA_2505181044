/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *
 * @author ASUS
 */

public class ItemKeranjang {
    private final Menu menu;
    private final int jumlah;

    public ItemKeranjang(Menu menu, int jumlah) {
        if (menu == null) {
            throw new IllegalArgumentException("Menu tidak boleh kosong.");
        }
        if (jumlah < 1) {
            throw new IllegalArgumentException("Jumlah item minimal 1.");
        }
        this.menu = menu;
        this.jumlah = jumlah;
    }

    public Menu getMenu() { return menu; }
    public int getJumlah() { return jumlah; }
    public double getSubtotal() { return menu.hitungSubtotal(jumlah); }
}
