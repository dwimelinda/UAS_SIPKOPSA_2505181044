/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package basisdata;

/**
 *
 * @author ASUS
 */


import java.util.List;
import model.Transaksi;

public interface TransaksiDAO {
    List<Transaksi> semua() throws GalatData;
    Transaksi cariByKode(String kodeTransaksi) throws GalatData;
    void simpan(Transaksi t) throws GalatData;
    void hapus(String kodeTransaksi) throws GalatData;
    int nomorBerikutnya() throws GalatData;
}