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
import java.util.ArrayList;
import java.util.List;
import model.BahanBaku;
import model.Menu;
import model.PemakaianBahan;
import model.Transaksi;

public class TransaksiDAOMySQL implements TransaksiDAO {

    private final BahanDAO bahanDAO = DAOFactory.buatBahanDAO();

    @Override
    public void simpan(Transaksi t) throws GalatData {
        String sqlTransaksi = "INSERT INTO transaksi "
                + "(kode_transaksi, kode_menu, kode_bahan, jumlah, total_bayar) "
                + "VALUES (?, ?, ?, ?, ?)";
        String sqlStok = "UPDATE bahan_baku SET stok = stok - ? "
                + "WHERE kode_bahan = ? AND stok >= ?";

        // Transaksi berbasis resep -> semua bahan resep; transaksi lama -> satu bahan
        List<PemakaianBahan> pakai = t.getPemakaian().isEmpty()
                ? List.of(new PemakaianBahan(t.getBahanBaku(), t.getJumlah()))
                : t.getPemakaian();

        try (Connection c = KoneksiDB.ambil()) {
            c.setAutoCommit(false);
            try {
                try (PreparedStatement ps = c.prepareStatement(sqlTransaksi)) {
                    ps.setString(1, t.getKodeTransaksi());
                    ps.setString(2, t.getMenu().getKode());
                    ps.setString(3, t.getBahanBaku().getKodeBahan());
                    ps.setInt(4, t.getJumlah());
                    ps.setDouble(5, t.getTotalBayar());
                    ps.executeUpdate();
                }
                try (PreparedStatement ps = c.prepareStatement(sqlStok)) {
                    for (PemakaianBahan p : pakai) {
                        ps.setInt(1, p.getJumlah());
                        ps.setString(2, p.getBahan().getKodeBahan());
                        ps.setInt(3, p.getJumlah());
                        if (ps.executeUpdate() == 0) {
                            throw new SQLException("Stok " + p.getBahan().getNamaBahan()
                                    + " tidak mencukupi.");
                        }
                    }
                }
                c.commit();
            } catch (SQLException e) {
                c.rollback();
                throw e;
            }
        } catch (SQLException e) {
            throw new GalatData("Gagal menyimpan transaksi: " + e.getMessage(), e);
        }
    }

    @Override
    public List<Transaksi> semua() throws GalatData {
        List<Transaksi> hasil = new ArrayList<>();
        String sql = "SELECT kode_transaksi, kode_menu, kode_bahan, jumlah, total_bayar "
                + "FROM transaksi ORDER BY kode_transaksi";
        try (Connection c = KoneksiDB.ambil();
             PreparedStatement ps = c.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                hasil.add(petakan(rs));
            }
        } catch (SQLException e) {
            throw new GalatData("Gagal memuat transaksi", e);
        }
        return hasil;
    }

    @Override
    public Transaksi cariByKode(String kodeTransaksi) throws GalatData {
        String sql = "SELECT kode_transaksi, kode_menu, kode_bahan, jumlah, total_bayar "
                + "FROM transaksi WHERE kode_transaksi = ?";
        try (Connection c = KoneksiDB.ambil();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, kodeTransaksi);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next() ? petakan(rs) : null;
            }
        } catch (SQLException e) {
            throw new GalatData("Gagal mencari transaksi", e);
        }
    }

    @Override
    public void hapus(String kodeTransaksi) throws GalatData {
        try (Connection c = KoneksiDB.ambil();
             PreparedStatement ps = c.prepareStatement(
                     "DELETE FROM transaksi WHERE kode_transaksi = ?")) {
            ps.setString(1, kodeTransaksi);
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new GalatData("Gagal menghapus transaksi", e);
        }
    }

    @Override
    public int nomorBerikutnya() throws GalatData {
        String sql = "SELECT COALESCE(MAX(CAST(SUBSTRING(kode_transaksi, 5) AS UNSIGNED)), 0) + 1 "
                + "FROM transaksi";
        try (Connection c = KoneksiDB.ambil();
             PreparedStatement ps = c.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            return rs.next() ? rs.getInt(1) : 1;
        } catch (SQLException e) {
            throw new GalatData("Gagal membuat nomor transaksi", e);
        }
    }

    private Transaksi petakan(ResultSet rs) throws SQLException, GalatData {
        Menu menu = cariMenu(rs.getString("kode_menu"));
        BahanBaku bahan = bahanDAO.cariBerdasarkanKode(rs.getString("kode_bahan"));
        if (menu == null || bahan == null) {
            throw new GalatData("Menu atau bahan pada transaksi "
                    + rs.getString("kode_transaksi") + " tidak ditemukan", null);
        }
        return new Transaksi(rs.getString("kode_transaksi"), menu, bahan,
                rs.getInt("jumlah"), rs.getDouble("total_bayar"));
    }

    private Menu cariMenu(String kode) throws GalatData {
        String sql = "SELECT kode_menu, nama_menu, harga FROM menu WHERE kode_menu = ?";
        try (Connection c = KoneksiDB.ambil();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, kode);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next() ? new Menu(rs.getString("kode_menu"),
                        rs.getString("nama_menu"), rs.getDouble("harga")) : null;
            }
        } catch (SQLException e) {
            throw new GalatData("Gagal mencari menu", e);
        }
    }
}