/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tampilan;

/**
 *
 * @author ASUS
 */

import java.awt.BorderLayout;
import java.awt.GridLayout;
import java.util.List;
import javax.swing.JLabel;
import javax.swing.JPanel;
import kontrol.KontrolLaporan;
import model.RingkasanLaporan;
import model.Transaksi;
import util.Format;

public class PanelLaporan extends JPanel {
    private final KontrolLaporan kontrolLaporan = new KontrolLaporan();
    private final JLabel lblTrx = new JLabel();
    private final JLabel lblCup = new JLabel();
    private final JLabel lblPendapatan = new JLabel();
    private final GrafikBatang grafik;

    public PanelLaporan(List<Transaksi> riwayat) {
        setLayout(new BorderLayout(10, 10));
        setBackground(Tema.LATAR_UTAMA);

        JLabel judul = new JLabel("Ringkasan & Grafik Laporan SIPKOPSA");
        judul.setFont(Tema.FONT_SUBJUDUL);
        judul.setForeground(Tema.TEKS_UTAMA);

        PanelBulat kartuStat = new PanelBulat(16, Tema.PANEL_BIRU);
        kartuStat.setLayout(new GridLayout(1, 3, 12, 0));

        lblTrx.setFont(Tema.FONT_TOMBOL);
        lblCup.setFont(Tema.FONT_TOMBOL);
        lblPendapatan.setFont(Tema.FONT_TOMBOL);
        lblTrx.setForeground(Tema.TEKS_UTAMA);
        lblCup.setForeground(Tema.TEKS_UTAMA);
        lblPendapatan.setForeground(Tema.TEKS_UTAMA);

        kartuStat.add(lblTrx);
        kartuStat.add(lblCup);
        kartuStat.add(lblPendapatan);

        grafik = new GrafikBatang(
                new int[]{12, 8, 15, 6},
                new String[]{"Kopi", "NonKopi", "Stok", "Promo"}
        );

        JPanel atas = new JPanel(new BorderLayout(0, 8));
        atas.setOpaque(false);
        atas.add(judul, BorderLayout.NORTH);
        atas.add(kartuStat, BorderLayout.CENTER);

        add(atas, BorderLayout.NORTH);
        add(grafik, BorderLayout.CENTER);
        perbaruiLaporan(riwayat);
    }

    public final void perbaruiLaporan(List<Transaksi> riwayat) {
        RingkasanLaporan r = kontrolLaporan.buatRingkasan(riwayat);
        lblTrx.setText("Transaksi: " + Format.angka(r.getJumlahTransaksi()));
        lblCup.setText("Total Cup: " + Format.angka(r.getTotalItemTerjual()));
        lblPendapatan.setText("Omzet: " + Format.rupiah(r.getTotalPendapatan()));
        repaint();
    }
}
