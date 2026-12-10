/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *
 * @author ASUS
 */
public class Pengguna {
    private final String id;
    private final String nama;
    private final String peran;

    public Pengguna(String id, String nama, String peran) {
        this.id = id;
        this.nama = nama;
        this.peran = peran;
    }

    public String getId() { return id; }
    public String getNama() { return nama; }
    public String getPeran() { return peran; }
}
