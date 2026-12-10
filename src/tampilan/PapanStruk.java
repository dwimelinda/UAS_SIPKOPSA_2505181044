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
import javax.swing.JLabel;
import javax.swing.JTextArea;

public class PapanStruk extends PanelBulat {
    private final JTextArea areaStruk = new JTextArea(12, 26);

    public PapanStruk() {
        super(16, Tema.LATAR_KARTU);
        setLayout(new BorderLayout(6, 6));

        JLabel lblJudul = new JLabel("Pratinjau Struk Transaksi");
        lblJudul.setFont(Tema.FONT_SUBJUDUL);
        lblJudul.setForeground(Tema.TEKS_UTAMA);

        areaStruk.setEditable(false);
        areaStruk.setFont(Tema.FONT_TEKS);
        areaStruk.setForeground(Tema.TEKS_UTAMA);
        areaStruk.setBackground(Tema.LATAR_UTAMA);

        add(lblJudul, BorderLayout.NORTH);
        add(new PanelGulir(areaStruk), BorderLayout.CENTER);
    }

    public void tampilkanTeks(String teks) {
        areaStruk.setText(teks == null ? "" : teks);
    }
}
