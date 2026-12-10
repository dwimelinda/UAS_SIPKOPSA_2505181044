/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tampilan;

/**
 *
 * @author ASUS
 */

import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.RenderingHints;
import javax.swing.BorderFactory;
import javax.swing.JTextField;

public class KolomBulat extends JTextField {
    private final int radius;

    public KolomBulat(int kolom) {
        this(kolom, 16);
    }

    public KolomBulat(int kolom, int radius) {
        super(kolom);
        this.radius = radius;
        setOpaque(false);
        setFont(TemaBiruMuda.FONT_TEKS);
        setForeground(TemaBiruMuda.TEKS_UTAMA);
        setCaretColor(TemaBiruMuda.BIRU_AKSEN);
        setBorder(BorderFactory.createEmptyBorder(8, 14, 8, 14));
    }

    @Override
    protected void paintComponent(Graphics g) {
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        g2.setColor(TemaBiruMuda.LATAR_KARTU);
        g2.fillRoundRect(0, 0, getWidth(), getHeight(), radius, radius);

        g2.setColor(isFocusOwner() ? TemaBiruMuda.BIRU_AKSEN : TemaBiruMuda.GARIS_BIRU);
        g2.drawRoundRect(0, 0, getWidth() - 1, getHeight() - 1, radius, radius);

        g2.dispose();
        super.paintComponent(g);
    }
}
