/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package basisdata;

/**
 *
 * @author ASUS
 */

import basisdata.mysql.BahanDAOMySQL;
import basisdata.mysql.PelangganDAOMySQL;
import basisdata.mysql.ResepDAOMySQL;
import basisdata.mysql.TransaksiDAOMySQL;

public class DAOFactory {
    public static BahanDAO buatBahanDAO() {
        return new BahanDAOMySQL();
    }

    public static TransaksiDAO buatTransaksiDAO() {
        return new TransaksiDAOMySQL();
    }

    public static PelangganDAO buatPelangganDAO() {
        return new PelangganDAOMySQL();
    }

    public static ResepDAO buatResepDAO() {
        return new ResepDAOMySQL();
    }
}