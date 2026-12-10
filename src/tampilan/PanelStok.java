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
import java.util.List;
import javax.swing.DefaultListModel;
import javax.swing.JLabel;
import javax.swing.JList;
import javax.swing.JPanel;
import model.BahanBaku;
import util.Format;

public class PanelStok extends JPanel {
    private final DefaultListModel<String> modelList = new DefaultListModel<>();
    private final JList<String> listStok = new JList<>(modelList);

    public PanelStok(List<BahanBaku> daftarBahan) {
        setLayout(new BorderLayout(8, 8));
        setBackground(Tema.LATAR_UTAMA);

        JLabel judul = new JLabel("Inventaris Stok Bahan Baku");
        judul.setFont(Tema.FONT_SUBJUDUL);
        judul.setForeground(Tema.TEKS_UTAMA);

        listStok.setFont(Tema.FONT_TEKS);
        listStok.setBackground(Tema.LATAR_KARTU);
        listStok.setForeground(Tema.TEKS_UTAMA);

        add(judul, BorderLayout.NORTH);
        add(new PanelGulir(listStok), BorderLayout.CENTER);
        muatStok(daftarBahan);
    }

    public final void muatStok(List<BahanBaku> daftarBahan) {
        modelList.clear();
        if (daftarBahan != null) {
            for (BahanBaku b : daftarBahan) {
                String status = b.isStokMenipis() ? " [MENIPIS]" : " [AMAN]";
                modelList.addElement(String.format("[%s] %s — Stok: %s (Min: %s)%s",
                        b.getKodeBahan(), b.getNamaBahan(),
                        Format.angka(b.getStok()), Format.angka(b.getBatasMinimum()), status));
            }
        }
    }
}
