/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tampilan;

/**
 *
 * @author ASUS
 */

import java.awt.Component;
import javax.swing.BorderFactory;
import javax.swing.JScrollPane;

public class PanelGulir extends JScrollPane {
    public PanelGulir(Component view) {
        super(view);
        getViewport().setBackground(Tema.LATAR_UTAMA);
        setBackground(Tema.LATAR_UTAMA);
        setBorder(BorderFactory.createLineBorder(Tema.GARIS_BIRU, 1, true));
        getVerticalScrollBar().setUnitIncrement(16);
    }
}
