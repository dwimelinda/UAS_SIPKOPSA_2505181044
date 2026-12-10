/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tampilan;

/**
 *
 * @author ASUS
 */

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import javax.swing.JPanel;

public class GrafikBatang extends JPanel {
    private final int[] nilai;
    private final String[] label;

    public GrafikBatang(int[] nilai) {
        this(nilai, null);
    }

    public GrafikBatang(int[] nilai, String[] label) {
        this.nilai = (nilai == null) ? new int[0] : nilai;
        this.label = label;
        setPreferredSize(new Dimension(420, 210));
        setOpaque(false);
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        g2.setColor(TemaBiruMuda.LATAR_KARTU);
        g2.fillRoundRect(0, 0, getWidth() - 1, getHeight() - 1, 16, 16);
        g2.setColor(TemaBiruMuda.GARIS_BIRU);
        g2.drawRoundRect(0, 0, getWidth() - 1, getHeight() - 1, 16, 16);

        int maxVal = 1;
        for (int v : nilai) {
            if (v > maxVal) {
                maxVal = v;
            }
        }

        int alas = getHeight() - 36;
        int tinggiMaks = Math.max(40, alas - 32);
        int lebarBatang = 34;
        int jarak = 56;
        int x = 28;

        g2.setColor(TemaBiruMuda.GARIS_BIRU);
        g2.drawLine(18, alas, getWidth() - 18, alas);

        g2.setFont(TemaBiruMuda.FONT_TEKS);
        for (int i = 0; i < nilai.length; i++) {
            int tinggi = (int) ((nilai[i] / (double) maxVal) * tinggiMaks);
            tinggi = Math.max(6, tinggi);
            int y = alas - tinggi;

            g2.setColor(i % 2 == 0 ? TemaBiruMuda.BIRU_AKSEN : new Color(116, 185, 245));
            g2.fillRoundRect(x, y, lebarBatang, tinggi, 10, 10);

            g2.setColor(TemaBiruMuda.TEKS_UTAMA);
            g2.drawString(String.valueOf(nilai[i]), x + 6, y - 5);

            String teksBawah = (label != null && i < label.length) ? label[i] : ("Item " + (i + 1));
            g2.setColor(TemaBiruMuda.TEKS_SEKUNDER);
            g2.drawString(teksBawah, x - 2, alas + 18);

            x += jarak;
        }

        g2.dispose();
    }
}
