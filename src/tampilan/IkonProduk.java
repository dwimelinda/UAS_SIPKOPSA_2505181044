/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tampilan;

/**
 *
 * @author ASUS
 */

import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import javax.swing.JLabel;
import javax.swing.SwingConstants;

public class IkonProduk extends JLabel {
    public IkonProduk(String simbol) {
        super(simbol == null || simbol.isBlank() ? "KOPI" : simbol.trim(), SwingConstants.CENTER);
        setPreferredSize(new Dimension(42, 42));
        setFont(TemaBiruMuda.FONT_TOMBOL);
        setForeground(TemaBiruMuda.TEKS_UTAMA);
        setOpaque(false);
    }

    @Override
    protected void paintComponent(Graphics g) {
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        g2.setColor(TemaBiruMuda.LATAR_UTAMA);
        g2.fillRoundRect(0, 0, getWidth() - 1, getHeight() - 1, 12, 12);

        g2.setColor(TemaBiruMuda.GARIS_BIRU);
        g2.drawRoundRect(0, 0, getWidth() - 1, getHeight() - 1, 12, 12);

        g2.dispose();
        super.paintComponent(g);
    }
}
