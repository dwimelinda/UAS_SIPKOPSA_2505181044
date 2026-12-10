/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author ASUS
 */
import aturan.AturanPromo;
import basisdata.BahanDAO;
import basisdata.DAOFactory;
import basisdata.GalatData;
import basisdata.KoneksiDB;
import basisdata.TransaksiDAO;
import basisdata.mysql.Jdbc;
import java.util.ArrayList;
import java.util.List;
import kontrol.KontrolLaporan;
import kontrol.KontrolLogin;
import kontrol.KontrolPelanggan;
import kontrol.KontrolProduk;
import kontrol.KontrolPromo;
import kontrol.KontrolStok;
import kontrol.KontrolTransaksi;
import kontrol.PusatPerubahan;
import model.BahanBaku;
import model.ItemKeranjang;
import model.KlaimPromo;
import model.Kopi;
import model.Menu;
import model.NonKopi;
import model.Pelanggan;
import model.Pengguna;
import model.ProdukTerlaris;
import model.RingkasanLaporan;
import model.RingkasanPelanggan;
import model.StatusPromo;
import model.Transaksi;
import tampilan.Avatar;
import tampilan.FotoProduk;
import tampilan.GrafikBatang;
import tampilan.IkonProduk;
import tampilan.JendelaLogin;
import tampilan.JendelaUtama;
import tampilan.KartuProduk;
import tampilan.KolomBulat;
import tampilan.KolomSandiBulat;
import tampilan.PanelBulat;
import tampilan.PanelGulir;
import tampilan.PanelLaporan;
import tampilan.PanelMenu;
import tampilan.PanelPelanggan;
import tampilan.PanelPromo;
import tampilan.PanelStok;
import tampilan.PanelTransaksi;
import tampilan.PapanStruk;
import tampilan.PencetakStruk;
import tampilan.RangkaUtama;
import tampilan.Tema;
import tampilan.TemaBiruMuda;
import tampilan.TombolBulat;
import util.Format;
import util.Gambar;
import util.Pengaturan;
import util.StrukTeks;

public class Main {

    private static int lulus = 0;
    private static int gagal = 0;

    /** DAO palsu di memori agar pengujian tidak menyentuh database. */
    private static class DAOPalsu implements TransaksiDAO {
        private final List<Transaksi> data = new ArrayList<>();

        @Override
        public List<Transaksi> semua() {
            return new ArrayList<>(data);
        }

        @Override
        public Transaksi cariByKode(String kodeTransaksi) {
            for (Transaksi t : data) {
                if (t.getKodeTransaksi().equals(kodeTransaksi)) {
                    return t;
                }
            }
            return null;
        }

        @Override
        public void simpan(Transaksi t) {
            data.add(t);
        }

        @Override
        public void hapus(String kodeTransaksi) {
            data.removeIf(t -> t.getKodeTransaksi().equals(kodeTransaksi));
        }

        @Override
        public int nomorBerikutnya() {
            return data.size() + 1;
        }
    }

    public static void main(String[] args) {
        java.util.Locale.setDefault(java.util.Locale.of("id", "ID"));
        System.out.println("============================================================");
        System.out.println("  PENGUJIAN SISTEM - " + Pengaturan.NAMA_APLIKASI + " (" + Pengaturan.NAMA_KEDAI + ")");
        System.out.println("============================================================");

        ujiModelMenuDanKeranjang();
        ujiStokDanKontrolStok();
        ujiPromoDanTransaksi();
        ujiLoginPelangganDanLaporan();
        ujiSingletonDAOFactoryDanGalat();
        ujiUtilitasDanKomponenBiruMuda();

        System.out.println("\n------------------------------------------------------------");
        System.out.println("Ringkasan Pengujian -> Lulus: " + lulus + " | Gagal: " + gagal);
        System.out.println("------------------------------------------------------------");
    }

    private static void ujiModelMenuDanKeranjang() {
        try {
            Menu kopi = new Kopi("KP-01", "Kopi Susu Sanubari", 18000.0, "Medium");
            Menu nonKopi = new NonKopi("NK-01", "Matcha Latte", 22000.0, "Matcha");
            ItemKeranjang item1 = new ItemKeranjang(kopi, 2);
            ItemKeranjang item2 = new ItemKeranjang(nonKopi, 1);

            if (item1.getSubtotal() == 36000.0 && item2.getSubtotal() == 22000.0) {
                tandaiLulus("TC-01 Model Menu, Kopi, NonKopi & ItemKeranjang");
            } else {
                tandaiGagal("TC-01 Model Menu, Kopi, NonKopi & ItemKeranjang", "Subtotal tidak sesuai.");
            }
        } catch (Exception e) {
            tandaiGagal("TC-01 Model Menu, Kopi, NonKopi & ItemKeranjang", e.getMessage());
        }
    }

    private static void ujiStokDanKontrolStok() {
        try {
            BahanBaku biji = new BahanBaku("BH-01", "Biji Kopi Arabika", 5, 2);
            KontrolStok kontrolStok = new KontrolStok();

            kontrolStok.tambahStok(biji, 3); // stok jadi 8
            biji.kurangiStok(6);             // stok jadi 2 (batas minimum -> isStokMenipis = true)

            if (biji.getStok() == 2 && kontrolStok.cekPerluRestock(biji)) {
                tandaiLulus("TC-02 BahanBaku & KontrolStok (Tambah, Kurang, Batas Minimum)");
            } else {
                tandaiGagal("TC-02 BahanBaku & KontrolStok", "Status atau jumlah stok tidak sesuai.");
            }
        } catch (Exception e) {
            tandaiGagal("TC-02 BahanBaku & KontrolStok", e.getMessage());
        }
    }

    private static void ujiPromoDanTransaksi() {
        try {
            Menu kopi = new Kopi("KP-02", "V60 Manual Brew", 20000.0, "Light");
            BahanBaku bahan = new BahanBaku("BH-01", "Biji Kopi Arabika", 10, 2);
            AturanPromo aturanPromo = new AturanPromo();
            KontrolPromo kontrolPromo = new KontrolPromo();

            // DAO palsu: tidak menyentuh database sungguhan
            DAOPalsu daoPalsu = new DAOPalsu();
            KontrolTransaksi kontrolTransaksi = new KontrolTransaksi(daoPalsu);

            // Subtotal 40.000 untuk member -> diskon 10% (4.000) -> bayar 36.000
            double diskon = aturanPromo.hitungDiskon(40000.0, true);
            StatusPromo status = kontrolPromo.evaluasiPromo(40000.0, true);
            KlaimPromo klaim = new KlaimPromo("TRX-001", status);
            Transaksi trx = kontrolTransaksi.prosesPesanan("TRX-001", kopi, bahan, 2, true);

            String struk = StrukTeks.buatStruk(trx, true, diskon);

            if (diskon == 4000.0
                    && status.isAktif()
                    && "TRX-001".equals(klaim.getKodeTransaksi())
                    && trx.getTotalBayar() == 36000.0
                    && bahan.getStok() == 8
                    && daoPalsu.semua().size() == 1
                    && struk.contains("TRX-001")) {
                tandaiLulus("TC-03 AturanPromo, KontrolPromo, KlaimPromo, KontrolTransaksi & StrukTeks");
            } else {
                tandaiGagal("TC-03 Promo & Transaksi", "Hasil perhitungan transaksi atau promo tidak sesuai.");
            }
        } catch (Exception e) {
            tandaiGagal("TC-03 Promo & Transaksi", e.getMessage());
        }
    }

    private static void ujiLoginPelangganDanLaporan() {
        try {
            KontrolLogin kontrolLogin = new KontrolLogin();
            Pengguna kasir = kontrolLogin.autentikasi("kasir_sanubari", "kopi123");

            KontrolPelanggan kontrolPelanggan = new KontrolPelanggan();
            Pelanggan pelanggan = new Pelanggan("PLG-01", "Dwi", true);
            kontrolPelanggan.tambahPelanggan(pelanggan);

            KontrolProduk kontrolProduk = new KontrolProduk();
            kontrolProduk.tambahMenu(new Kopi("KP-01", "Kopi Susu Sanubari", 18000.0, "Medium"));

            Menu menu = new Kopi("KP-01", "Kopi Susu Sanubari", 18000.0, "Medium");
            BahanBaku bahan = new BahanBaku("BH-01", "Biji Kopi Arabika", 10, 2);
            List<Transaksi> riwayat = new ArrayList<>();
            riwayat.add(new Transaksi("TRX-001", menu, bahan, 2, 36000.0));

            KontrolLaporan kontrolLaporan = new KontrolLaporan();
            RingkasanLaporan ringkasan = kontrolLaporan.buatRingkasan(riwayat);
            ProdukTerlaris terlaris = new ProdukTerlaris("Kopi Susu Sanubari", 2);
            RingkasanPelanggan ringkPel = new RingkasanPelanggan("Dwi", 1, 36000.0);

            PusatPerubahan pusat = new PusatPerubahan();
            final boolean[] dipanggil = {false};
            pusat.daftarPendengar(() -> dipanggil[0] = true);
            pusat.beriTahuPerubahan();

            if ("KASIR".equals(kasir.getPeran())
                    && kontrolPelanggan.ambilSemuaPelanggan().size() == 1
                    && kontrolProduk.ambilSemuaMenu().size() == 1
                    && ringkasan.getTotalPendapatan() == 36000.0
                    && terlaris.getTotalTerjual() == 2
                    && ringkPel.getTotalBelanja() == 36000.0
                    && dipanggil[0]) {
                tandaiLulus("TC-04 Login, Pelanggan, Produk, Laporan & PusatPerubahan");
            } else {
                tandaiGagal("TC-04 Login, Pelanggan, Produk, Laporan & PusatPerubahan", "Data kontrol tidak sesuai.");
            }
        } catch (Exception e) {
            tandaiGagal("TC-04 Login, Pelanggan, Produk, Laporan & PusatPerubahan", e.getMessage());
        }
    }

    private static void ujiSingletonDAOFactoryDanGalat() {
        try {
            KoneksiDB db1 = KoneksiDB.getInstance();
            KoneksiDB db2 = KoneksiDB.getInstance();
            BahanDAO dao = DAOFactory.buatBahanDAO();
            boolean helperJdbcAman = (Jdbc.getConnection() == db1.getConnection());

            boolean galatTerpicu = false;
            try {
                throw new GalatData("Contoh galat data SIPKOPSA");
            } catch (GalatData g) {
                galatTerpicu = "Contoh galat data SIPKOPSA".equals(g.getMessage());
            }

            if (db1 != null && db1 == db2 && dao != null && helperJdbcAman && galatTerpicu) {
                tandaiLulus("TC-05 Singleton KoneksiDB, Jdbc, DAOFactory & GalatData");
            } else {
                tandaiGagal("TC-05 Singleton, DAOFactory & GalatData", "Referensi atau galat tidak sesuai.");
            }
        } catch (Exception e) {
            tandaiGagal("TC-05 Singleton, DAOFactory & GalatData", e.getMessage());
        }
    }

    private static void ujiUtilitasDanKomponenBiruMuda() {
        try {
            String rp = Format.rupiah(18000);
            String ang = Format.angka(1500);
            Gambar.muatIcon("/assets/logo.png", 32, 32); // aman bernilai null bila resource belum ada

            // Inisialisasi komponen tampilan & tema biru muda tanpa menampilkan jendela
            new Avatar("KS");
            new FotoProduk("Sanubari");
            new GrafikBatang(new int[]{10, 8}, new String[]{"Kopi", "Teh"});
            new IkonProduk("KP-01");
            new KartuProduk(new Kopi("KP-01", "Kopi Susu Sanubari", 18000.0, "Medium"));
            new KolomBulat(10);
            new KolomSandiBulat(10);
            new PanelBulat();
            new PanelGulir(new PanelBulat());
            new PanelMenu(List.of(new Kopi("KP-01", "Kopi Susu Sanubari", 18000.0, "Medium")));
            new PanelStok(List.of(new BahanBaku("BH-01", "Biji Kopi", 10, 2)));
            new PanelPelanggan(new KontrolPelanggan());
            new PanelPromo();
            new PanelTransaksi(
                    List.of(new Kopi("KP-01", "Kopi Susu Sanubari", 18000.0, "Medium")),
                    List.of(new BahanBaku("BH-01", "Biji Kopi", 10, 2)),
                    new ArrayList<>(),
                    new KontrolTransaksi(new DAOPalsu()),
                    null
            );
            new PanelLaporan(new ArrayList<>());
            new PapanStruk();
            new PencetakStruk();
            new RangkaUtama("Rangka Uji");
            new JendelaLogin();
            new JendelaUtama();

            @SuppressWarnings("unused")
            var warna = Tema.AKSEN_BIRU;
            @SuppressWarnings("unused")
            var tombol = new TombolBulat("Uji");
            @SuppressWarnings("unused")
            var temaLatar = TemaBiruMuda.LATAR_UTAMA;

            if (rp.contains("18.000") && "1.500".equals(ang)) {
                tandaiLulus("TC-06 Format, Gambar, Pengaturan & Komponen Tampilan Biru Muda");
            } else {
                tandaiGagal("TC-06 Format & Komponen Tampilan", "Hasil format tidak sesuai.");
            }
        } catch (Exception e) {
            tandaiGagal("TC-06 Format & Komponen Tampilan", e.getMessage());
        }
    }

    private static void tandaiLulus(String nama) {
        lulus++;
        System.out.println("[PASS] " + nama);
    }

    private static void tandaiGagal(String nama, String alasan) {
        gagal++;
        System.out.println("[FAIL] " + nama + " -> " + alasan);
    }
}