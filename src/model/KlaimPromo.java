/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

/**
 *
 * @author ASUS
 */

public class KlaimPromo {
    private final String kodeTransaksi;
    private final StatusPromo statusPromo;

    public KlaimPromo(String kodeTransaksi, StatusPromo statusPromo) {
        this.kodeTransaksi = kodeTransaksi;
        this.statusPromo = statusPromo;
    }

    public String getKodeTransaksi() { return kodeTransaksi; }
    public StatusPromo getStatusPromo() { return statusPromo; }
}
