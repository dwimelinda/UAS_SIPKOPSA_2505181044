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
    private String tingkatSangrai;

    public Kopi(String kode, String nama, double harga, String tingkatSangrai) {
        super(kode, nama, harga);
        this.tingkatSangrai = (tingkatSangrai == null || tingkatSangrai.isBlank())
                ? "Medium"
                : tingkatSangrai.trim();
    }

    public String getTingkatSangrai() {
        return tingkatSangrai;
    }
}