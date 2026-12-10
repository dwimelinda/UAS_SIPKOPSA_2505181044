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
import model.Pelanggan;

public interface PelangganDAO {
    List<Pelanggan> semua() throws GalatData;
    Pelanggan cariById(String idPelanggan) throws GalatData;
    void simpan(Pelanggan p) throws GalatData;
    void ubah(Pelanggan p) throws GalatData;
    void hapus(String idPelanggan) throws GalatData;
}
