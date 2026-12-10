/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package basisdata.mysql;

/**
 *
 * @author ASUS
 */

import basisdata.KoneksiDB;
import java.sql.Connection;

public class Jdbc {
    public static Connection getConnection() {
        return KoneksiDB.getInstance().getConnection();
    }
}
