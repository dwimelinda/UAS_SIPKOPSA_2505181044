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
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import javax.swing.BorderFactory;
import javax.swing.JLabel;
import javax.swing.JPanel;
import model.Menu;

public class KartuProduk extends JPanel {
    public KartuProduk(Menu menu) {
        setLayout(new BorderLayout(8, 4));
        setOpaque(false);
        setBorder(BorderFactory.createEmptyBorder(12, 14, 12, 14));

        String kode = (menu != null) ? menu.getKode() : "MENU";
        String nama = (menu != null) ? menu.getNama() : "Menu Sanubari";
        double harga = (menu != null) ? menu.getHarga() : 0.0;

        JLabel lblJudul = new JLabel(nama);
        lblJudul.setFont(TemaBiruMuda.FONT_SUBJUDUL);
        lblJudul.setForeground(TemaBiruMuda.TEKS_UTAMA);

        JLabel lblKode = new JLabel("Kode: " + kode);
        lblKode.setFont(TemaBiruMuda.FONT_TEKS);
        lblKode.setForeground(TemaBiruMuda.TEKS_SEKUNDER);

        JLabel lblHarga = new JLabel("Rp" + String.format("%,.0f", harga));
        lblHarga.setFont(TemaBiruMuda.FONT_TOMBOL);
        lblHarga.setForeground(TemaBiruMuda.BIRU_HOVER);

        JPanel infoTengah = new JPanel(new BorderLayout(0, 2));
        infoTengah.setOpaque(false);
        infoTengah.add(lblJudul, BorderLayout.NORTH);
        infoTengah.add(lblKode, BorderLayout.SOUTH);

        add(new IkonProduk(kode), BorderLayout.WEST);
        add(infoTengah, BorderLayout.CENTER);
        add(lblHarga, BorderLayout.EAST);
    }

    @Override
    protected void paintComponent(Graphics g) {
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        g2.setColor(TemaBiruMuda.LATAR_KARTU);
        g2.fillRoundRect(0, 0, getWidth() - 1, getHeight() - 1, 16, 16);

        g2.setColor(TemaBiruMuda.GARIS_BIRU);
        g2.drawRoundRect(0, 0, getWidth() - 1, getHeight() - 1, 16, 16);

        g2.dispose();
        super.paintComponent(g);
    }
}