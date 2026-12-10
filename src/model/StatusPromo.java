/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *
 * @author ASUS
 */

public class StatusPromo {
    private final String kodePromo;
    private final String keterangan;
    private final double nominalPotongan;
    private final boolean aktif;

    public StatusPromo(String kodePromo, String keterangan, double nominalPotongan, boolean aktif) {
        this.kodePromo = kodePromo;
        this.keterangan = keterangan;
        this.nominalPotongan = nominalPotongan;
        this.aktif = aktif;
    }

    public String getKodePromo() { return kodePromo; }
    public String getKeterangan() { return keterangan; }
    public double getNominalPotongan() { return nominalPotongan; }
    public boolean isAktif() { return aktif; }
}
