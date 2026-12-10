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
import javax.swing.BorderFactory;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import util.Pengaturan;

public class RangkaUtama extends JFrame {
    protected final JPanel panelKonten = new JPanel(new BorderLayout());

    public RangkaUtama(String judulJendela) {
        super(judulJendela);
        setSize(820, 520);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JPanel akar = new JPanel(new BorderLayout(12, 12));
        akar.setBackground(Tema.LATAR_UTAMA);
        akar.setBorder(BorderFactory.createEmptyBorder(14, 16, 14, 16));

        PanelBulat header = new PanelBulat(16, Tema.PANEL_BIRU);
        header.setLayout(new BorderLayout(10, 2));

        JLabel lblJudul = new JLabel(Pengaturan.NAMA_APLIKASI + " — " + Pengaturan.NAMA_KEDAI);
        lblJudul.setFont(Tema.FONT_JUDUL);
        lblJudul.setForeground(Tema.TEKS_UTAMA);

        JLabel lblSub = new JLabel(Pengaturan.TAGLINE);
        lblSub.setFont(Tema.FONT_TEKS);
        lblSub.setForeground(Tema.TEKS_SEKUNDER);

        JPanel teks = new JPanel(new BorderLayout());
        teks.setOpaque(false);
        teks.add(lblJudul, BorderLayout.NORTH);
        teks.add(lblSub, BorderLayout.SOUTH);

        header.add(new Avatar("KS"), BorderLayout.WEST);
        header.add(teks, BorderLayout.CENTER);

        panelKonten.setOpaque(false);
        akar.add(header, BorderLayout.NORTH);
        akar.add(panelKonten, BorderLayout.CENTER);
        setContentPane(akar);
    }
}
