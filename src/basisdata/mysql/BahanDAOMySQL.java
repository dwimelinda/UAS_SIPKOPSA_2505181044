/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package basisdata.mysql;

/**
 *
 * @author ASUS
 */

import basisdata.BahanDAO;
import basisdata.GalatData;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import model.BahanBaku;

public class BahanDAOMySQL implements BahanDAO {

    @Override
    public List<BahanBaku> ambilSemua() {
        List<BahanBaku> daftar = new ArrayList<>();
        String sql = "SELECT kode_bahan, nama_bahan, stok, batas_minimum FROM bahan_baku";
        Connection conn = Jdbc.getConnection();

        if (conn == null) {
            return daftar;
        }

        try (PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                daftar.add(new BahanBaku(
                        rs.getString("kode_bahan"),
                        rs.getString("nama_bahan"),
                        rs.getInt("stok"),
                        rs.getInt("batas_minimum")
                ));
            }
        } catch (SQLException e) {
            throw new GalatData("Gagal mengambil data bahan baku dari MySQL.", e);
        }
        return daftar;
    }

    @Override
    public BahanBaku cariBerdasarkanKode(String kodeBahan) {
        String sql = "SELECT kode_bahan, nama_bahan, stok, batas_minimum FROM bahan_baku WHERE kode_bahan = ?";
        Connection conn = Jdbc.getConnection();

        if (conn == null) {
            throw new GalatData("Koneksi database MySQL belum aktif.");
        }

        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, kodeBahan);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return new BahanBaku(
                            rs.getString("kode_bahan"),
                            rs.getString("nama_bahan"),
                            rs.getInt("stok"),
                            rs.getInt("batas_minimum")
                    );
                }
            }
        } catch (SQLException e) {
            throw new GalatData("Gagal mencari bahan baku " + kodeBahan + ".", e);
        }
        throw new GalatData("Bahan baku dengan kode " + kodeBahan + " tidak ditemukan.");
    }

    @Override
    public void perbaruiStok(String kodeBahan, int stokBaru) {
        if (stokBaru < 0) {
            throw new GalatData("Stok tidak boleh negatif.");
        }
        String sql = "UPDATE bahan_baku SET stok = ? WHERE kode_bahan = ?";
        Connection conn = Jdbc.getConnection();

        if (conn == null) {
            throw new GalatData("Koneksi database MySQL belum aktif.");
        }

        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, stokBaru);
            ps.setString(2, kodeBahan);
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new GalatData("Gagal memperbarui stok bahan baku " + kodeBahan + ".", e);
        }
    }
}
