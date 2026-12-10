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
import java.awt.Color;
import java.awt.Cursor;
import java.awt.FlowLayout;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.SwingConstants;
import kontrol.KontrolLogin;
import model.Pengguna;

public class JendelaLogin extends JFrame {
    private final KontrolLogin kontrolLogin = new KontrolLogin();

    public JendelaLogin() {
        setTitle("Login SIPKOPSA - Kedai Kopi Sanubari");
        setSize(420, 310);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        JPanel konten = new JPanel(new BorderLayout(12, 12));
        konten.setBackground(TemaBiruMuda.LATAR_UTAMA);
        konten.setBorder(BorderFactory.createEmptyBorder(18, 20, 18, 20));

        JPanel header = new JPanel(new BorderLayout(10, 2));
        header.setBackground(TemaBiruMuda.BIRU_Muda_PANEL);
        header.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(TemaBiruMuda.GARIS_BIRU, 1, true),
                BorderFactory.createEmptyBorder(10, 12, 10, 12)
        ));

        JLabel judul = new JLabel("SIPKOPSA LOGIN", SwingConstants.LEFT);
        judul.setFont(TemaBiruMuda.FONT_JUDUL);
        judul.setForeground(TemaBiruMuda.TEKS_UTAMA);

        JLabel subjudul = new JLabel("Kedai Kopi Sanubari • Kasir & Admin");
        subjudul.setFont(TemaBiruMuda.FONT_TEKS);
        subjudul.setForeground(TemaBiruMuda.TEKS_SEKUNDER);

        JPanel teksHeader = new JPanel(new BorderLayout());
        teksHeader.setOpaque(false);
        teksHeader.add(judul, BorderLayout.NORTH);
        teksHeader.add(subjudul, BorderLayout.SOUTH);

        header.add(new Avatar("KS"), BorderLayout.WEST);
        header.add(teksHeader, BorderLayout.CENTER);

        JPanel form = new JPanel(new GridBagLayout());
        form.setOpaque(false);
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(6, 4, 6, 4);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        JLabel lblUser = new JLabel("Username");
        lblUser.setFont(TemaBiruMuda.FONT_TOMBOL);
        lblUser.setForeground(TemaBiruMuda.TEKS_UTAMA);

        KolomBulat txtUser = new KolomBulat(18);
        txtUser.setText("kasir_sanubari");

        JLabel lblPass = new JLabel("Password");
        lblPass.setFont(TemaBiruMuda.FONT_TOMBOL);
        lblPass.setForeground(TemaBiruMuda.TEKS_UTAMA);

        KolomSandiBulat txtPass = new KolomSandiBulat(18);
        txtPass.setText("kopi123");

        gbc.gridx = 0; gbc.gridy = 0; gbc.weightx = 0.3;
        form.add(lblUser, gbc);
        gbc.gridx = 1; gbc.gridy = 0; gbc.weightx = 0.7;
        form.add(txtUser, gbc);

        gbc.gridx = 0; gbc.gridy = 1; gbc.weightx = 0.3;
        form.add(lblPass, gbc);
        gbc.gridx = 1; gbc.gridy = 1; gbc.weightx = 0.7;
        form.add(txtPass, gbc);

        JButton btnMasuk = new JButton("Masuk");
        btnMasuk.setFont(TemaBiruMuda.FONT_TOMBOL);
        btnMasuk.setBackground(TemaBiruMuda.BIRU_AKSEN);
        btnMasuk.setForeground(Color.WHITE);
        btnMasuk.setFocusPainted(false);
        btnMasuk.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btnMasuk.setBorder(BorderFactory.createEmptyBorder(8, 22, 8, 22));

        btnMasuk.addActionListener(e -> {
            try {
                Pengguna pengguna = kontrolLogin.autentikasi(
                        txtUser.getText(), new String(txtPass.getPassword())
                );
                JOptionPane.showMessageDialog(
                        this,
                        "Selamat datang, " + pengguna.getNama() + " (" + pengguna.getPeran() + ")",
                        "Login Berhasil",
                        JOptionPane.INFORMATION_MESSAGE
                );
                new JendelaUtama().setVisible(true);
                dispose();
            } catch (IllegalArgumentException ex) {
                JOptionPane.showMessageDialog(
                        this,
                        ex.getMessage(),
                        "Login Gagal",
                        JOptionPane.ERROR_MESSAGE
                );
            }
        });

        JPanel panelTombol = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        panelTombol.setOpaque(false);
        panelTombol.add(btnMasuk);

        konten.add(header, BorderLayout.NORTH);
        konten.add(form, BorderLayout.CENTER);
        konten.add(panelTombol, BorderLayout.SOUTH);

        setContentPane(konten);
    }
}
