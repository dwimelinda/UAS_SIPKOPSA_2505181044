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
import java.awt.FlowLayout;
import javax.swing.DefaultListModel;
import javax.swing.JCheckBox;
import javax.swing.JLabel;
import javax.swing.JList;
import javax.swing.JPanel;
import kontrol.KontrolPelanggan;
import model.Pelanggan;

public class PanelPelanggan extends JPanel {
    private final KontrolPelanggan kontrolPelanggan;
    private final DefaultListModel<String> modelList = new DefaultListModel<>();
    private int counter = 1;

    public PanelPelanggan(KontrolPelanggan kontrolPelanggan) {
        this.kontrolPelanggan = (kontrolPelanggan != null) ? kontrolPelanggan : new KontrolPelanggan();
        setLayout(new BorderLayout(8, 8));
        setBackground(Tema.LATAR_UTAMA);

        JLabel judul = new JLabel("Data Pelanggan Sanubari");
        judul.setFont(Tema.FONT_SUBJUDUL);
        judul.setForeground(Tema.TEKS_UTAMA);

        KolomBulat txtNama = new KolomBulat(14);
        JCheckBox chkMember = new JCheckBox("Member");
        chkMember.setOpaque(false);
        chkMember.setFont(Tema.FONT_TEKS);
        chkMember.setForeground(Tema.TEKS_UTAMA);

        TombolBulat btnTambah = new TombolBulat("Tambah");
        btnTambah.addActionListener(e -> {
            String nama = txtNama.getText().trim();
            if (nama.isEmpty()) {
                return;
            }
            Pelanggan p = new Pelanggan(String.format("PLG-%03d", counter++), nama, chkMember.isSelected());
            this.kontrolPelanggan.tambahPelanggan(p);
            modelList.addElement(p.getIdPelanggan() + " - " + p.getNama() + (p.isMember() ? " (Member)" : " (Reguler)"));
            txtNama.setText("");
            chkMember.setSelected(false);
        });

        PanelBulat formAtas = new PanelBulat(14, Tema.PANEL_BIRU);
        formAtas.setLayout(new FlowLayout(FlowLayout.LEFT, 8, 4));
        formAtas.add(new JLabel("Nama:"));
        formAtas.add(txtNama);
        formAtas.add(chkMember);
        formAtas.add(btnTambah);

        JList<String> listPelanggan = new JList<>(modelList);
        listPelanggan.setFont(Tema.FONT_TEKS);
        listPelanggan.setBackground(Tema.LATAR_KARTU);
        listPelanggan.setForeground(Tema.TEKS_UTAMA);

        JPanel atas = new JPanel(new BorderLayout(0, 6));
        atas.setOpaque(false);
        atas.add(judul, BorderLayout.NORTH);
        atas.add(formAtas, BorderLayout.CENTER);

        add(atas, BorderLayout.NORTH);
        add(new PanelGulir(listPelanggan), BorderLayout.CENTER);
    }
}
