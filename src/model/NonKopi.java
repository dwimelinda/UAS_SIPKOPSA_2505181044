/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *
 * @author ASUS
 */

public class NonKopi extends Menu {
    private String jenisPemanis; // "Gula Aren", "Normal Sugar", "Less Sugar"

    public NonKopi(String idMenu, String nama, double hargaDasar, String jenisPemanis) {
        super(idMenu, nama, hargaDasar);
        this.jenisPemanis = jenisPemanis;
    }

    public String getJenisPemanis() {
        return jenisPemanis;
    }

    @Override
    public double hitungHargaJual() {
        double total = hargaDasar;
        if ("Gula Aren".equalsIgnoreCase(jenisPemanis)) {
            total += 3000;
        }
        return total;
    }

    @Override
    public String getInfo() {
        return "[" + idMenu + "] " + nama + " (" + jenisPemanis + ") - Rp" + hitungHargaJual();
    }
}
