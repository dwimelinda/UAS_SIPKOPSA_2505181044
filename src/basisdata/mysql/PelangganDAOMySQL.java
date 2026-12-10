/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package basisdata.mysql;

/**
 *
 * @author ASUS
 */

import basisdata.*;
import java.sql.*;
import java.util.*;
import model.Pelanggan;

public class PelangganDAOMySQL implements PelangganDAO {

    private Pelanggan petakan(ResultSet rs) throws SQLException {
        return new Pelanggan(
                rs.getString("id_pelanggan"),
                rs.getString("nama"),
                rs.getBoolean("member"));
    }

    @Override
    public List<Pelanggan> semua() throws GalatData {
        String sql = "SELECT id_pelanggan, nama, member FROM pelanggan ORDER BY nama";
        List<Pelanggan> hasil = new ArrayList<>();
        try (Connection c = KoneksiDB.ambil();
             PreparedStatement ps = c.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                hasil.add(petakan(rs));
            }
        } catch (SQLException e) {
            throw new GalatData("Gagal memuat pelanggan", e);
        }
        return hasil;
    }

    @Override
    public Pelanggan cariById(String idPelanggan) throws GalatData {
        String sql = "SELECT id_pelanggan, nama, member FROM pelanggan WHERE id_pelanggan = ?";
        try (Connection c = KoneksiDB.ambil();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, idPelanggan);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next() ? petakan(rs) : null;
            }
        } catch (SQLException e) {
            throw new GalatData("Gagal mencari pelanggan", e);
        }
    }

    @Override
    public void simpan(Pelanggan p) throws GalatData {
        jalankan("INSERT INTO pelanggan (id_pelanggan, nama, member) VALUES (?, ?, ?)",
                p.getIdPelanggan(), p.getNama(), p.isMember());
    }

    @Override
    public void ubah(Pelanggan p) throws GalatData {
        jalankan("UPDATE pelanggan SET nama = ?, member = ? WHERE id_pelanggan = ?",
                p.getNama(), p.isMember(), p.getIdPelanggan());
    }

    @Override
    public void hapus(String idPelanggan) throws GalatData {
        jalankan("DELETE FROM pelanggan WHERE id_pelanggan = ?", idPelanggan);
    }

    private void jalankan(String sql, Object... param) throws GalatData {
        try (Connection c = KoneksiDB.ambil();
             PreparedStatement ps = c.prepareStatement(sql)) {
            for (int i = 0; i < param.length; i++) {
                ps.setObject(i + 1, param[i]);
            }
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new GalatData("Gagal menjalankan query", e);
        }
    }
}
