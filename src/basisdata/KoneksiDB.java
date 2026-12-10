/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package basisdata;

/**
 * Design Pattern: Singleton
 * 1. KoneksiDB digunakan agar SIPKOPSA hanya memiliki satu instance pengelola
 *    koneksi basis data selama aplikasi berjalan.
 * 2. Satu titik akses terpusat melalui getInstance() menjaga konfigurasi koneksi
 *    MySQL tetap konsisten di seluruh DAO dan kontrol.
 * 3. Pola ini mencegah pembukaan koneksi berulang yang boros dan memudahkan
 *    perubahan konfigurasi database di satu tempat.
 *
 * Dua kemungkinan nyata yang membuat pattern ini diperlukan:
 * - Kasir memproses transaksi dan memperbarui stok bahan baku berulang kali
 *   dalam satu sesi sehingga koneksi terpusat jauh lebih efisien.
 * - Konfigurasi host/port/kredensial MySQL berubah saat pindah perangkat,
 *   sehingga cukup disesuaikan pada satu kelas koneksi.
 *
 * @author ASUS
 */

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class KoneksiDB {
    private static KoneksiDB instance;

    private static final String URL = "jdbc:mysql://localhost:3306/db_kopi_sanubari";
    private static final String USER = "root";
    private static final String PASSWORD = "";

    private Connection connection;

    private KoneksiDB() {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            this.connection = DriverManager.getConnection(URL, USER, PASSWORD);
        } catch (ClassNotFoundException e) {
            throw new GalatData("Driver MySQL JDBC tidak ditemukan.", e);
        } catch (SQLException e) {
            this.connection = null;
        }
    }

    public static synchronized KoneksiDB getInstance() {
        if (instance == null) {
            instance = new KoneksiDB();
        }
        return instance;
    }

    public Connection getConnection() {
        return connection;
    }
    
    public static Connection ambil() throws SQLException {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            throw new SQLException("Driver MySQL JDBC tidak ditemukan.", e);
        }
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }
}