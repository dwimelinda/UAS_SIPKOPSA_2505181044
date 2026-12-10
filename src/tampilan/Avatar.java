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

public class Avatar extends JLabel {
    public Avatar(String inisial) {
        super(inisial == null || inisial.isBlank() ? "KS" : inisial.trim().toUpperCase(), SwingConstants.CENTER);
        setPreferredSize(new Dimension(44, 44));
        setFont(TemaBiruMuda.FONT_SUBJUDUL);
        setForeground(TemaBiruMuda.TEKS_UTAMA);
        setOpaque(false);
    }

    @Override
    protected void paintComponent(Graphics g) {
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        int diameter = Math.min(getWidth(), getHeight()) - 2;
        int x = (getWidth() - diameter) / 2;
        int y = (getHeight() - diameter) / 2;

        g2.setColor(TemaBiruMuda.BIRU_Muda_PANEL);
        g2.fillOval(x, y, diameter, diameter);

        g2.setColor(TemaBiruMuda.BIRU_AKSEN);
        g2.drawOval(x, y, diameter, diameter);

        g2.dispose();
        super.paintComponent(g);
    }
}
