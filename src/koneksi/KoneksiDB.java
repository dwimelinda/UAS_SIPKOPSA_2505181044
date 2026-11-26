/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package koneksi;

/**
 *
 * @author ASUS
 */

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/*
 * Design Pattern yang dipilih: Singleton
 *
 * Mengapa pattern ini dipilih:
 * Pattern Singleton dipilih agar aplikasi Kedai Kopi Sanubari hanya memiliki satu instance
 * koneksi basis data yang terkelola secara terpusat selama aplikasi berjalan. Dengan cara ini,
 * pembuatan objek koneksi berulang kali dapat dihindari sehingga penggunaan memori dan resource
 * tetap efisien. Selain itu, seluruh bagian sistem yang membutuhkan akses ke database MySQL
 * akan memakai titik akses yang konsisten dan mudah dipelihara.
 *
 * Dua kemungkinan nyata yang membuat pattern ini diperlukan:
 * 1. Saat kasir memproses banyak transaksi penjualan secara beruntun sekaligus mengecek dan
 *    mengurangi stok bahan baku (biji kopi, susu, gula aren) di Kedai Kopi Sanubari, koneksi
 *    tidak menumpuk atau kehabisan slot koneksi database.
 * 2. Jika di kemudian hari alamat server database, port, username, atau password berubah saat
 *    aplikasi dipindah ke komputer kasir lain, konfigurasi cukup diperbarui di satu tempat saja.
 */
public class KoneksiDB {
    private static final String URL = "jdbc:mysql://localhost:3306/db_kopi_sanubari";
    private static final String USER = "root";
    private static final String PASSWORD = "";

    private static KoneksiDB instance;
    private Connection connection;

    private KoneksiDB() {
        initConnection();
    }

    private void initConnection() {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
            this.connection = DriverManager.getConnection(URL, USER, PASSWORD);
        } catch (ClassNotFoundException e) {
            System.out.println("Driver MySQL JDBC tidak ditemukan: " + e.getMessage());
        } catch (SQLException e) {
            System.out.println("Koneksi database gagal: " + e.getMessage());
        }
    }

    public static KoneksiDB getInstance() {
        if (instance == null) {
            instance = new KoneksiDB();
        }
        return instance;
    }

    public Connection getConnection() {
        try {
            if (connection == null || connection.isClosed()) {
                initConnection();
            }
        } catch (SQLException e) {
            initConnection();
        }
        return connection;
    }
}
