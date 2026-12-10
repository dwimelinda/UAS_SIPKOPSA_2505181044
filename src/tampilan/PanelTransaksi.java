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
import javax.swing.JCheckBox;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import kontrol.KontrolTransaksi;
import model.BahanBaku;
import model.Menu;
import model.PemakaianBahan;
import model.Transaksi;
import util.StrukTeks;

public class PanelTransaksi extends JPanel {
    private final KontrolTransaksi kontrolTransaksi;
    private final List<Transaksi> riwayat;
    private final PapanStruk papanStruk = new PapanStruk();
    private final JLabel lblResep = new JLabel(" ");

    public PanelTransaksi(List<Menu> daftarMenu, List<BahanBaku> daftarBahan,
                          List<Transaksi> riwayat, KontrolTransaksi kontrolTransaksi,
                          Runnable setelahSukses) {
        this.kontrolTransaksi = (kontrolTransaksi != null) ? kontrolTransaksi : new KontrolTransaksi();
        this.riwayat = riwayat;

        setLayout(new GridLayout(1, 2, 12, 0));
        setBackground(Tema.LATAR_UTAMA);

        PanelBulat formPanel = new PanelBulat(16, Tema.LATAR_KARTU);
        formPanel.setLayout(new GridLayout(0, 1, 8, 8));

        JLabel judul = new JLabel("Form Transaksi Penjualan");
        judul.setFont(Tema.FONT_SUBJUDUL);
        judul.setForeground(Tema.TEKS_UTAMA);

        JComboBox<Menu> cmbMenu = new JComboBox<>(daftarMenu.toArray(new Menu[0]));
        lblResep.setFont(Tema.FONT_TEKS);
        lblResep.setForeground(Tema.TEKS_UTAMA);
        cmbMenu.addActionListener(e -> perbaruiPratinjauResep((Menu) cmbMenu.getSelectedItem()));

        KolomBulat txtJumlah = new KolomBulat(10);
        txtJumlah.setText("1");
        JCheckBox chkMember = new JCheckBox("Pelanggan Member (diskon sampai 15%)");
        chkMember.setOpaque(false);
        chkMember.setFont(Tema.FONT_TEKS);
        chkMember.setForeground(Tema.TEKS_UTAMA);

        TombolBulat btnProses = new TombolBulat("Proses Pesanan");
        btnProses.addActionListener(e -> {
            try {
                Menu menu = (Menu) cmbMenu.getSelectedItem();
                int jml = Integer.parseInt(txtJumlah.getText().trim());
                boolean member = chkMember.isSelected();

                String kode = this.kontrolTransaksi.buatKodeBaru();
                Transaksi trx = this.kontrolTransaksi.prosesPesanan(kode, menu, jml, member);
                if (this.riwayat != null) {
                    this.riwayat.add(trx);
                }
                double subtotal = menu.hitungSubtotal(jml);
                double diskon = Math.max(0, subtotal - trx.getTotalBayar());
                papanStruk.tampilkanTeks(StrukTeks.buatStruk(trx, member, diskon));

                if (setelahSukses != null) {
                    setelahSukses.run();
                }
                JOptionPane.showMessageDialog(this,
                        "Transaksi " + trx.getKodeTransaksi() + " berhasil!");
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Jumlah harus berupa angka.",
                        "Error", JOptionPane.ERROR_MESSAGE);
            } catch (Exception ex) {
                ex.printStackTrace();
                JOptionPane.showMessageDialog(this, "Gagal: " + ex.getMessage(),
                        "Error", JOptionPane.ERROR_MESSAGE);
            }
        });

        formPanel.add(judul);
        formPanel.add(new JLabel("Pilih Menu:"));
        formPanel.add(cmbMenu);
        formPanel.add(new JLabel("Bahan terpakai per cup (otomatis dari resep):"));
        formPanel.add(lblResep);
        formPanel.add(new JLabel("Jumlah Cup:"));
        formPanel.add(txtJumlah);
        formPanel.add(chkMember);
        formPanel.add(btnProses);

        JPanel kanan = new JPanel(new BorderLayout());
        kanan.setOpaque(false);
        kanan.add(papanStruk, BorderLayout.CENTER);

        add(formPanel);
        add(kanan);

        if (cmbMenu.getItemCount() > 0) {
            perbaruiPratinjauResep((Menu) cmbMenu.getSelectedItem());
        }
    }

    private void perbaruiPratinjauResep(Menu menu) {
        if (menu == null) {
            lblResep.setText(" ");
            return;
        }
        try {
            List<PemakaianBahan> resep = kontrolTransaksi.ambilResep(menu);
            if (resep.isEmpty()) {
                lblResep.setText("(menu ini belum punya resep)");
                return;
            }
            StringBuilder sb = new StringBuilder();
            for (PemakaianBahan p : resep) {
                if (sb.length() > 0) {
                    sb.append(", ");
                }
                sb.append(p.getBahan().getNamaBahan()).append(" x").append(p.getJumlah());
            }
            lblResep.setText(sb.toString());
        } catch (RuntimeException ex) {
            lblResep.setText("(resep tidak dapat dimuat)");
        }
    }
}