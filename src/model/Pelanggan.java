/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *
 * @author ASUS
 */
public class Pelanggan {
    private final String idPelanggan;
    private final String nama;
    private final boolean member;

    public Pelanggan(String idPelanggan, String nama, boolean member) {
        this.idPelanggan = idPelanggan;
        this.nama = nama;
        this.member = member;
    }

    public String getIdPelanggan() { return idPelanggan; }
    public String getNama() { return nama; }
    public boolean isMember() { return member; }
}
