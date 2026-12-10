/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *
 * @author ASUS
 */

public class ProdukTerlaris {
    private final String namaMenu;
    private final int totalTerjual;

    public ProdukTerlaris(String namaMenu, int totalTerjual) {
        this.namaMenu = namaMenu;
        this.totalTerjual = totalTerjual;
    }

    public String getNamaMenu() { return namaMenu; }
    public int getTotalTerjual() { return totalTerjual; }
}
