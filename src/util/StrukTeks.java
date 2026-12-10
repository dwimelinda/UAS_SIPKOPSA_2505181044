/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package util;

/**
 *
 * @author ASUS
 */
import model.PemakaianBahan;
import model.Transaksi;

public class StrukTeks {

    private static final String GARIS_TEBAL = "========================================";
    private static final String GARIS_TIPIS = "----------------------------------------";

    public static String buatStruk(Transaksi trx, boolean member, double diskon) {
        StringBuilder sb = new StringBuilder();
        sb.append(GARIS_TEBAL).append('\n');
        sb.append("      KEDAI KOPI SANUBARI\n");
        sb.append("           SIPKOPSA\n");
        sb.append(GARIS_TEBAL).append('\n');
        sb.append("Kode Trx : ").append(trx.getKodeTransaksi()).append('\n');
        sb.append("Menu     : ").append(trx.getMenu().getNama()).append('\n');
        sb.append("Harga    : ").append(Format.rupiah(trx.getMenu().getHarga())).append('\n');
        sb.append("Jumlah   : ").append(trx.getJumlah()).append(" cup\n");
        sb.append("Status   : ").append(member ? "Member" : "Reguler").append('\n');
        sb.append(GARIS_TIPIS).append('\n');

        sb.append("Bahan terpakai:\n");
        if (trx.getPemakaian().isEmpty()) {
            sb.append(" - ").append(trx.getBahanBaku().getNamaBahan())
              .append(" (sisa stok: ").append(trx.getBahanBaku().getStok()).append(")\n");
        } else {
            for (PemakaianBahan p : trx.getPemakaian()) {
                sb.append(" - ").append(p.getBahan().getNamaBahan())
                  .append(" x").append(p.getJumlah())
                  .append(" (sisa stok: ").append(p.getBahan().getStok()).append(")\n");
            }
        }
        sb.append(GARIS_TIPIS).append('\n');

        double subtotal = trx.getTotalBayar() + diskon;
        sb.append("Subtotal : ").append(Format.rupiah(subtotal)).append('\n');
        sb.append("Diskon   : ").append(Format.rupiah(diskon)).append('\n');
        sb.append("TOTAL    : ").append(Format.rupiah(trx.getTotalBayar())).append('\n');
        sb.append(GARIS_TEBAL).append('\n');
        sb.append("  Terima kasih sudah mampir ke Sanubari!\n");
        return sb.toString();
    }
}