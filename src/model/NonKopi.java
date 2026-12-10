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
    private String varianRasa;

    public NonKopi(String kode, String nama, double harga, String varianRasa) {
        super(kode, nama, harga);
        this.varianRasa = (varianRasa == null || varianRasa.isBlank())
                ? "Original"
                : varianRasa.trim();
    }

    public String getVarianRasa() {
        return varianRasa;
    }
}