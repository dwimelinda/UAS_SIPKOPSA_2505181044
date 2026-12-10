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
import javax.swing.JCheckBox;
import javax.swing.JLabel;
import javax.swing.JPanel;
import kontrol.KontrolPromo;
import model.StatusPromo;
import util.Format;

public class PanelPromo extends JPanel {
    private final KontrolPromo kontrolPromo = new KontrolPromo();

    public PanelPromo() {
        setLayout(new BorderLayout(8, 8));
        setBackground(Tema.LATAR_UTAMA);

        JLabel judul = new JLabel("Cek Promo Kedai Kopi Sanubari");
        judul.setFont(Tema.FONT_SUBJUDUL);
        judul.setForeground(Tema.TEKS_UTAMA);

        KolomBulat txtSubtotal = new KolomBulat(10);
        txtSubtotal.setText("35000");

        JCheckBox chkMember = new JCheckBox("Pelanggan Member");
        chkMember.setOpaque(false);
        chkMember.setFont(Tema.FONT_TEKS);
        chkMember.setForeground(Tema.TEKS_UTAMA);

        JLabel lblHasil = new JLabel("Diskon: Rp 0");
        lblHasil.setFont(Tema.FONT_SUBJUDUL);
        lblHasil.setForeground(Tema.TEKS_UTAMA);

        TombolBulat btnCek = new TombolBulat("Hitung Promo");
        btnCek.addActionListener(e -> {
            try {
                double sub = Double.parseDouble(txtSubtotal.getText().trim());
                StatusPromo status = kontrolPromo.evaluasiPromo(sub, chkMember.isSelected());
                lblHasil.setText(status.getKeterangan() + " -> " + Format.rupiah(status.getNominalPotongan()));
            } catch (Exception ex) {
                lblHasil.setText("Input subtotal belum valid.");
            }
        });

        PanelBulat kartu = new PanelBulat(16, Tema.LATAR_KARTU);
        kartu.setLayout(new FlowLayout(FlowLayout.LEFT, 10, 10));
        kartu.add(new JLabel("Subtotal (Rp):"));
        kartu.add(txtSubtotal);
        kartu.add(chkMember);
        kartu.add(btnCek);
        kartu.add(lblHasil);

        add(judul, BorderLayout.NORTH);
        add(kartu, BorderLayout.CENTER);
    }
}