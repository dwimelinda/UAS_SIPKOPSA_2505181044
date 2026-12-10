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
import model.StatusPromo;

public class KontrolPromo {
    private final AturanPromo aturanPromo = new AturanPromo();

    public StatusPromo evaluasiPromo(double subtotal, boolean member) {
        double potongan = aturanPromo.hitungDiskon(subtotal, member);
        if (potongan > 0) {
            return new StatusPromo("PROMO-MEMBER-10", "Diskon Member Sanubari 10%", potongan, true);
        }
        return new StatusPromo("NONE", "Tidak ada promo berlaku", 0.0, false);
    }
}
