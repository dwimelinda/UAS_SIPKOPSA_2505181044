/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *
 * @author ASUS
 */

public class Kopi extends Menu {
    private String ukuran; // "Regular" atau "Large"
    private boolean tambahanEspresso;

    public Kopi(String idMenu, String nama, double hargaDasar, String ukuran, boolean tambahanEspresso) {
        super(idMenu, nama, hargaDasar);
        this.ukuran = ukuran;
        this.tambahanEspresso = tambahanEspresso;
    }

    public String getUkuran() {
        return ukuran;
    }

    public boolean isTambahanEspresso() {
        return tambahanEspresso;
    }

    @Override
    public double hitungHargaJual() {
        double total = hargaDasar;
        if ("Large".equalsIgnoreCase(ukuran)) {
            total += 5000;
        }
        if (tambahanEspresso) {
            total += 4000;
        }
        return total;
    }

    @Override
    public String getInfo() {
        String shotInfo = tambahanEspresso ? " + Extra Espresso" : "";
        return "[" + idMenu + "] " + nama + " (" + ukuran + shotInfo + ") - Rp" + hitungHargaJual();
    }
}
