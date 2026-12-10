/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package kontrol;

/**
 *
 * @author ASUS
 */
import java.util.List;
import model.RingkasanLaporan;
import model.Transaksi;

public class KontrolLaporan {
    public RingkasanLaporan buatRingkasan(List<Transaksi> riwayat) {
        int jumlahTransaksi = (riwayat == null) ? 0 : riwayat.size();
        double totalPendapatan = 0;
        int totalCup = 0;

        if (riwayat != null) {
            for (Transaksi t : riwayat) {
                totalPendapatan += t.getTotalBayar();
                totalCup += t.getJumlah();
            }
        }
        return new RingkasanLaporan(jumlahTransaksi, totalCup, totalPendapatan);
    }
}
