/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author ASUS
 */
import basisdata.KoneksiDB;
import java.sql.Connection;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Scanner;
import javax.swing.SwingUtilities;
import kontrol.KontrolTransaksi;
import model.BahanBaku;
import model.Kopi;
import model.Menu;
import model.NonKopi;
import model.Transaksi;
import tampilan.JendelaLogin;
import util.Format;

public class AplikasiSIPKOPSA {

    private static final List<Menu> daftarMenu = new ArrayList<>();
    private static final List<BahanBaku> daftarBahan = new ArrayList<>();
    private static final List<Transaksi> riwayatTransaksi = new ArrayList<>();
    private static final KontrolTransaksi kontrolTransaksi = new KontrolTransaksi();

    /**
     * Default: langsung membuka GUI.
     * Mode konsol: jalankan dengan argumen "--konsol".
     */
    public static void main(String[] args) {
        Locale.setDefault(Locale.of("id", "ID"));

        if (args.length > 0 && args[0].equalsIgnoreCase("--konsol")) {
            inisialisasiData();
            jalankanKonsol();
        } else {
            bukaTampilanBiruMuda();
        }
    }

    // ===================== MODE GUI =====================

    private static void bukaTampilanBiruMuda() {
        SwingUtilities.invokeLater(() -> new JendelaLogin().setVisible(true));
    }

    // ===================== MODE KONSOL =====================

    private static void jalankanKonsol() {
        tampilkanHeaderDanKoneksi();

        try (Scanner scanner = new Scanner(System.in)) {
            boolean berjalan = true;

            while (berjalan) {
                tampilkanMenuUtama();
                System.out.print("Pilih menu (1-6): ");
                String pilihan = scanner.nextLine().trim();

                switch (pilihan) {
                    case "1" -> tampilkanDaftarMenu();
                    case "2" -> tampilkanStokBahanBaku();
                    case "3" -> buatTransaksiPenjualan(scanner);
                    case "4" -> tampilkanRiwayatTransaksi();
                    case "5" -> {
                        System.out.println("Membuka JendelaLogin SIPKOPSA...");
                        bukaTampilanBiruMuda();
                    }
                    case "6" -> {
                        berjalan = false;
                        System.out.println("\nTerima kasih telah menggunakan Aplikasi SIPKOPSA - Kedai Kopi Sanubari!");
                    }
                    default -> System.out.println("\nPilihan tidak valid. Masukkan angka 1 sampai 6.");
                }
            }
        }
    }

    private static void inisialisasiData() {
        daftarMenu.add(new Kopi("KP-01", "Kopi Susu Sanubari", 18000.0, "Medium"));
        daftarMenu.add(new Kopi("KP-02", "V60 Manual Brew", 24000.0, "Light"));
        daftarMenu.add(new NonKopi("NK-01", "Matcha Latte", 22000.0, "Matcha"));
        daftarMenu.add(new NonKopi("NK-02", "Cokelat Hangat", 17000.0, "Dark Chocolate"));

        try {
            List<BahanBaku> dariDB = kontrolTransaksi.getBahanDAO().ambilSemua();
            if (!dariDB.isEmpty()) {
                daftarBahan.addAll(dariDB);
            }
        } catch (RuntimeException ignored) {
            // Fallback ke data awal lokal jika MySQL belum aktif
        }

        if (daftarBahan.isEmpty()) {
            daftarBahan.add(new BahanBaku("BH-01", "Biji Kopi Arabika", 15, 3));
            daftarBahan.add(new BahanBaku("BH-02", "Susu Cair", 12, 3));
            daftarBahan.add(new BahanBaku("BH-03", "Gula Aren", 10, 2));
        }

        try {
            riwayatTransaksi.addAll(kontrolTransaksi.getTransaksiDAO().semua());
        } catch (RuntimeException ignored) {
            // Riwayat kosong jika database tidak dapat dibaca
        }
    }

    private static void tampilkanHeaderDanKoneksi() {
        Connection conn = KoneksiDB.getInstance().getConnection();
        System.out.println("====================================================");
        System.out.println("   SISTEM INFORMASI INVENTARIS & PENJUALAN (SIPKOPSA)");
        System.out.println("              KEDAI KOPI SANUBARI");
        System.out.println("====================================================");
        if (conn != null) {
            System.out.println("Status Koneksi DB (Singleton): Terhubung ke MySQL.");
        } else {
            System.out.println("Status Koneksi DB (Singleton): Mode Simulasi Lokal.");
        }
    }

    private static void tampilkanMenuUtama() {
        System.out.println("\n--- MENU UTAMA SIPKOPSA ---");
        System.out.println("1. Lihat Daftar Menu (Kopi & Non-Kopi)");
        System.out.println("2. Lihat Stok Bahan Baku");
        System.out.println("3. Buat Transaksi Penjualan");
        System.out.println("4. Lihat Riwayat Transaksi");
        System.out.println("5. Buka Tampilan GUI Biru Muda (Login & Dashboard)");
        System.out.println("6. Keluar");
    }

    private static void tampilkanDaftarMenu() {
        System.out.println("\n--- DAFTAR MENU KEDAI KOPI SANUBARI ---");
        for (int i = 0; i < daftarMenu.size(); i++) {
            Menu m = daftarMenu.get(i);
            String info = "";
            if (m instanceof Kopi kopi) {
                info = " | Sangrai: " + kopi.getTingkatSangrai();
            } else if (m instanceof NonKopi nonKopi) {
                info = " | Varian: " + nonKopi.getVarianRasa();
            }
            System.out.printf("%d. [%s] %s - %s%s%n",
                    (i + 1), m.getKode(), m.getNama(), Format.rupiah(m.getHarga()), info);
        }
    }

    private static void tampilkanStokBahanBaku() {
        System.out.println("\n--- STOK BAHAN BAKU ---");
        for (int i = 0; i < daftarBahan.size(); i++) {
            BahanBaku b = daftarBahan.get(i);
            String status = b.isStokMenipis() ? " [MENIPIS/HABIS]" : " [AMAN]";
            System.out.printf("%d. [%s] %s -> Stok: %d (Batas Min: %d)%s%n",
                    (i + 1), b.getKodeBahan(), b.getNamaBahan(), b.getStok(), b.getBatasMinimum(), status);
        }
    }

    /** Mode konsol memakai alur resep: bahan ditentukan otomatis oleh menu. */
    private static void buatTransaksiPenjualan(Scanner scanner) {
        tampilkanDaftarMenu();
        System.out.print("Pilih nomor menu: ");
        int idxMenu = bacaAngka(scanner) - 1;
        if (idxMenu < 0 || idxMenu >= daftarMenu.size()) {
            System.out.println("Nomor menu tidak valid.");
            return;
        }

        System.out.print("Masukkan jumlah pesanan: ");
        int jumlah = bacaAngka(scanner);

        System.out.print("Apakah pelanggan member? (y/n): ");
        boolean member = scanner.nextLine().trim().equalsIgnoreCase("y");

        Menu menuDipilih = daftarMenu.get(idxMenu);

        try {
            String kodeTrx = kontrolTransaksi.buatKodeBaru();
            Transaksi trx = kontrolTransaksi.prosesPesanan(kodeTrx, menuDipilih, jumlah, member);
            riwayatTransaksi.add(trx);

            System.out.println("\nTransaksi berhasil!");
            System.out.println("Kode Transaksi : " + trx.getKodeTransaksi());
            System.out.println("Menu           : " + trx.getMenu().getNama() + " (x" + trx.getJumlah() + ")");
            System.out.println("Total Bayar    : " + Format.rupiah(trx.getTotalBayar()));
            System.out.println("Sisa stok bahan terpakai:");
            for (var p : trx.getPemakaian()) {
                System.out.println(" - " + p.getBahan().getNamaBahan()
                        + " x" + p.getJumlah()
                        + " (sisa: " + p.getBahan().getStok() + ")");
            }
        } catch (RuntimeException e) {
            System.out.println("\nTransaksi gagal: " + e.getMessage());
        }
    }

    private static void tampilkanRiwayatTransaksi() {
        System.out.println("\n--- RIWAYAT TRANSAKSI ---");
        if (riwayatTransaksi.isEmpty()) {
            System.out.println("Belum ada transaksi.");
            return;
        }
        double totalPendapatan = 0;
        for (Transaksi trx : riwayatTransaksi) {
            System.out.printf("- %s | %s x%d | Total: %s%n",
                    trx.getKodeTransaksi(),
                    trx.getMenu().getNama(),
                    trx.getJumlah(),
                    Format.rupiah(trx.getTotalBayar()));
            totalPendapatan += trx.getTotalBayar();
        }
        System.out.println("Total Pendapatan: " + Format.rupiah(totalPendapatan));
    }

    private static int bacaAngka(Scanner scanner) {
        try {
            return Integer.parseInt(scanner.nextLine().trim());
        } catch (NumberFormatException e) {
            return -1;
        }
    }
}