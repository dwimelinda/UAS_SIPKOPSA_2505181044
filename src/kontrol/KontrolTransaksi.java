/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package kontrol;

/**
 *
 * @author ASUS
 */

import aturan.AturanPromo;
import basisdata.BahanDAO;
import basisdata.DAOFactory;
import basisdata.GalatData;
import basisdata.ResepDAO;
import basisdata.TransaksiDAO;
import java.util.ArrayList;
import java.util.List;
import model.BahanBaku;
import model.Menu;
import model.PemakaianBahan;
import model.Transaksi;

public class KontrolTransaksi {
    private final BahanDAO bahanDAO;
    private final TransaksiDAO transaksiDAO;
    private final ResepDAO resepDAO;
    private final AturanPromo aturanPromo;

    public KontrolTransaksi() {
        this(DAOFactory.buatTransaksiDAO(), DAOFactory.buatResepDAO());
    }

    // Dipakai untuk pengujian (DAO palsu di memori)
    public KontrolTransaksi(TransaksiDAO transaksiDAO) {
        this(transaksiDAO, DAOFactory.buatResepDAO());
    }

    public KontrolTransaksi(TransaksiDAO transaksiDAO, ResepDAO resepDAO) {
        this.bahanDAO = DAOFactory.buatBahanDAO();
        this.transaksiDAO = transaksiDAO;
        this.resepDAO = resepDAO;
        this.aturanPromo = new AturanPromo();
    }

    public String buatKodeBaru() {
        return String.format("TRX-%03d", transaksiDAO.nomorBerikutnya());
    }

    /** Resep satu porsi menu (untuk pratinjau di tampilan). */
    public List<PemakaianBahan> ambilResep(Menu menu) {
        return resepDAO.ambilResep(menu.getKode());
    }

    /** Alur baru: bahan ditentukan otomatis oleh resep menu. */
    public Transaksi prosesPesanan(String kodeTransaksi, Menu menu, int jumlah, boolean member) {
        if (menu == null) {
            throw new GalatData("Menu wajib dipilih.");
        }
        double subtotal = menu.hitungSubtotal(jumlah);

        List<PemakaianBahan> resep = resepDAO.ambilResep(menu.getKode());
        if (resep.isEmpty()) {
            throw new GalatData("Menu " + menu.getNama() + " belum memiliki resep.");
        }

        List<PemakaianBahan> pemakaian = new ArrayList<>();
        for (PemakaianBahan r : resep) {
            int dibutuhkan = r.getJumlah() * jumlah;
            BahanBaku b = r.getBahan();
            if (dibutuhkan > b.getStok()) {
                throw new GalatData("Stok " + b.getNamaBahan() + " tidak mencukupi (tersedia: "
                        + b.getStok() + ", dibutuhkan: " + dibutuhkan + ").");
            }
            pemakaian.add(new PemakaianBahan(b, dibutuhkan));
        }

        double diskon = aturanPromo.hitungDiskon(subtotal, member);
        double totalAkhir = subtotal - diskon;

        Transaksi transaksi = new Transaksi(kodeTransaksi, menu, pemakaian, jumlah, totalAkhir);
        transaksiDAO.simpan(transaksi);   // simpan + kurangi stok di database

        // Samakan objek di memori setelah database berhasil
        for (PemakaianBahan p : pemakaian) {
            p.getBahan().kurangiStok(p.getJumlah());
        }
        return transaksi;
    }

    /** Alur lama (satu bahan dipilih manual). Dipertahankan untuk Main/pengujian. */
    public Transaksi prosesPesanan(String kodeTransaksi, Menu menu, BahanBaku bahanBaku,
                                   int jumlah, boolean member) {
        if (menu == null || bahanBaku == null) {
            throw new GalatData("Menu dan bahan baku wajib dipilih.");
        }
        if (jumlah > bahanBaku.getStok()) {
            throw new GalatData("Stok " + bahanBaku.getNamaBahan() + " tidak mencukupi.");
        }

        double subtotal = menu.hitungSubtotal(jumlah);
        double diskon = aturanPromo.hitungDiskon(subtotal, member);
        double totalAkhir = subtotal - diskon;

        Transaksi transaksi = new Transaksi(kodeTransaksi, menu, bahanBaku, jumlah, totalAkhir);
        transaksiDAO.simpan(transaksi);
        bahanBaku.kurangiStok(jumlah);
        return transaksi;
    }

    public BahanDAO getBahanDAO() {
        return bahanDAO;
    }

    public TransaksiDAO getTransaksiDAO() {
        return transaksiDAO;
    }
}