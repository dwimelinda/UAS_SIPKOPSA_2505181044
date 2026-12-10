/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tampilan;

/**
 *
 * @author ASUS
 */

import basisdata.GalatData;
import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.GridLayout;
import java.util.ArrayList;
import java.util.List;
import javax.swing.BorderFactory;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTabbedPane;
import kontrol.KontrolPelanggan;
import kontrol.KontrolTransaksi;
import model.BahanBaku;
import model.Kopi;
import model.Menu;
import model.NonKopi;
import model.Transaksi;

public class JendelaUtama extends JFrame {

    private static final int TAB_DASHBOARD = 0;
    private static final int TAB_STOK = 2;
    private static final int TAB_LAPORAN = 6;

    private final KontrolTransaksi kontrolTransaksi = new KontrolTransaksi();
    private final KontrolPelanggan kontrolPelanggan = new KontrolPelanggan();
    private final List<Menu> daftarMenu = new ArrayList<>();
    private final List<BahanBaku> daftarBahan = new ArrayList<>();
    private final List<Transaksi> riwayat = new ArrayList<>();
    private final JTabbedPane tab = new JTabbedPane();

    public JendelaUtama() {
        setTitle("SIPKOPSA - Sistem Informasi Inventaris & Penjualan Kedai Kopi Sanubari");
        setSize(1100, 700);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        muatData();

        JPanel utama = new JPanel(new BorderLayout(14, 14));
        utama.setBackground(TemaBiruMuda.LATAR_UTAMA);
        utama.setBorder(BorderFactory.createEmptyBorder(16, 18, 16, 18));
        utama.add(buatPanelAtas(), BorderLayout.NORTH);

        tab.setFont(TemaBiruMuda.FONT_TEKS);
        tab.addTab("Dashboard", buatDashboard());
        tab.addTab("Menu", new PanelMenu(daftarMenu));
        tab.addTab("Stok", new PanelStok(daftarBahan));
        tab.addTab("Transaksi", new PanelTransaksi(
                daftarMenu, daftarBahan, riwayat, kontrolTransaksi, this::segarkan));
        tab.addTab("Pelanggan", new PanelPelanggan(kontrolPelanggan));
        tab.addTab("Promo", new PanelPromo());
        tab.addTab("Laporan", new PanelLaporan(riwayat));

        utama.add(tab, BorderLayout.CENTER);
        setContentPane(utama);
    }

    private void muatData() {
        // Kode menu harus sama dengan isi tabel menu di database
        daftarMenu.add(new Kopi("KP-01", "Kopi Susu Sanubari", 18000, "Medium"));
        daftarMenu.add(new Kopi("KP-02", "V60 Manual Brew", 24000, "Light"));
        daftarMenu.add(new NonKopi("NK-01", "Matcha Latte", 22000, "Matcha"));
        daftarMenu.add(new NonKopi("NK-02", "Cokelat Hangat", 17000, "Dark Chocolate"));

        try {
            daftarBahan.addAll(kontrolTransaksi.getBahanDAO().ambilSemua());
        } catch (RuntimeException e) {
            e.printStackTrace();
        }
        if (daftarBahan.isEmpty()) {
            daftarBahan.add(new BahanBaku("BH-01", "Biji Kopi Arabika", 15, 3));
            daftarBahan.add(new BahanBaku("BH-02", "Susu Cair", 12, 3));
            daftarBahan.add(new BahanBaku("BH-03", "Gula Aren", 10, 2));
        }

        try {
            riwayat.addAll(kontrolTransaksi.getTransaksiDAO().semua());
        } catch (GalatData e) {
            e.printStackTrace();
        }
    }

    private JPanel buatPanelAtas() {
        JPanel panelAtas = new JPanel(new BorderLayout(12, 0));
        panelAtas.setBackground(TemaBiruMuda.BIRU_Muda_PANEL);
        panelAtas.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(TemaBiruMuda.GARIS_BIRU, 1, true),
                BorderFactory.createEmptyBorder(12, 14, 12, 14)));

        JLabel judul = new JLabel("KEDAI KOPI SANUBARI • SIPKOPSA");
        judul.setFont(TemaBiruMuda.FONT_JUDUL);
        judul.setForeground(TemaBiruMuda.TEKS_UTAMA);

        JLabel info = new JLabel("Dashboard Inventaris & Penjualan (Nuansa Biru Muda)");
        info.setFont(TemaBiruMuda.FONT_TEKS);
        info.setForeground(TemaBiruMuda.TEKS_SEKUNDER);

        JPanel teksAtas = new JPanel(new BorderLayout(0, 2));
        teksAtas.setOpaque(false);
        teksAtas.add(judul, BorderLayout.NORTH);
        teksAtas.add(info, BorderLayout.SOUTH);

        panelAtas.add(new Avatar("SN"), BorderLayout.WEST);
        panelAtas.add(teksAtas, BorderLayout.CENTER);
        panelAtas.add(new FotoProduk("Sanubari"), BorderLayout.EAST);
        return panelAtas;
    }

    private JPanel buatDashboard() {
        // Satu kolom supaya nama menu tidak terpotong; bisa di-scroll
        JPanel daftarKartu = new JPanel(new GridLayout(0, 1, 10, 10));
        daftarKartu.setOpaque(false);
        for (Menu m : daftarMenu) {
            JPanel sel = new JPanel(new BorderLayout());
            sel.setOpaque(false);
            sel.setPreferredSize(new Dimension(0, 120));
            sel.add(new KartuProduk(m), BorderLayout.CENTER);
            daftarKartu.add(sel);
        }

        JPanel pembungkus = new JPanel(new BorderLayout());
        pembungkus.setOpaque(false);
        pembungkus.add(daftarKartu, BorderLayout.NORTH);

        JScrollPane gulir = new JScrollPane(pembungkus);
        gulir.setBorder(BorderFactory.createEmptyBorder());
        gulir.setOpaque(false);
        gulir.getViewport().setOpaque(false);
        gulir.getVerticalScrollBar().setUnitIncrement(16);

        int[] nilai = new int[daftarBahan.size()];
        String[] label = new String[daftarBahan.size()];
        for (int i = 0; i < daftarBahan.size(); i++) {
            nilai[i] = daftarBahan.get(i).getStok();
            label[i] = daftarBahan.get(i).getNamaBahan().split(" ")[0];
        }

        JPanel tengah = new JPanel(new GridLayout(1, 2, 14, 0));
        tengah.setBackground(TemaBiruMuda.LATAR_UTAMA);
        tengah.setBorder(BorderFactory.createEmptyBorder(12, 4, 4, 4));
        tengah.add(gulir);
        tengah.add(new GrafikBatang(nilai, label));
        return tengah;
    }

    private void segarkan() {
        try {
            List<BahanBaku> terbaru = kontrolTransaksi.getBahanDAO().ambilSemua();
            daftarBahan.clear();
            daftarBahan.addAll(terbaru);
        } catch (RuntimeException e) {
            e.printStackTrace();
        }
        tab.setComponentAt(TAB_DASHBOARD, buatDashboard());
        tab.setComponentAt(TAB_STOK, new PanelStok(daftarBahan));
        tab.setComponentAt(TAB_LAPORAN, new PanelLaporan(riwayat));
    }
}