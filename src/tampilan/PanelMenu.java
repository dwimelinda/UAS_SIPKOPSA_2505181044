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
import model.Menu;

public class PanelMenu extends JPanel {
    private final JPanel gridKartu = new JPanel(new GridLayout(0, 1, 8, 8));

    public PanelMenu(List<Menu> daftarMenu) {
        setLayout(new BorderLayout(8, 8));
        setBackground(Tema.LATAR_UTAMA);
        gridKartu.setOpaque(false);

        JLabel judul = new JLabel("Daftar Menu Kedai Kopi Sanubari");
        judul.setFont(Tema.FONT_SUBJUDUL);
        judul.setForeground(Tema.TEKS_UTAMA);

        add(judul, BorderLayout.NORTH);
        add(new PanelGulir(gridKartu), BorderLayout.CENTER);
        muatMenu(daftarMenu);
    }

    public final void muatMenu(List<Menu> daftarMenu) {
        gridKartu.removeAll();
        if (daftarMenu != null) {
            for (Menu m : daftarMenu) {
                gridKartu.add(new KartuProduk(m));
            }
        }
        gridKartu.revalidate();
        gridKartu.repaint();
    }
}
