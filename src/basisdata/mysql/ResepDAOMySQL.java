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
import model.PemakaianBahan;

public class ResepDAOMySQL implements ResepDAO {

    @Override
    public List<PemakaianBahan> ambilResep(String kodeMenu) throws GalatData {
        String sql = "SELECT kode_bahan, takaran FROM resep WHERE kode_menu = ? ORDER BY kode_bahan";
        List<String> kode = new ArrayList<>();
        List<Integer> takaran = new ArrayList<>();

        try (Connection c = KoneksiDB.ambil();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, kodeMenu);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    kode.add(rs.getString("kode_bahan"));
                    takaran.add(rs.getInt("takaran"));
                }
            }
        } catch (SQLException e) {
            throw new GalatData("Gagal memuat resep: " + e.getMessage(), e);
        }

        BahanDAO bahanDAO = DAOFactory.buatBahanDAO();
        List<PemakaianBahan> hasil = new ArrayList<>();
        for (int i = 0; i < kode.size(); i++) {
            BahanBaku b = bahanDAO.cariBerdasarkanKode(kode.get(i));
            if (b != null && takaran.get(i) > 0) {
                hasil.add(new PemakaianBahan(b, takaran.get(i)));
            }
        }
        return hasil;
    }
}
