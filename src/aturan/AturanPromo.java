/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package aturan;

/**
 *
 * @author ASUS
 */

public class AturanPromo {

    // Member
    private static final double MEMBER_BATAS_1 = 30000;   // >= Rp30.000
    private static final double MEMBER_PERSEN_1 = 0.10;   // diskon 10%
    private static final double MEMBER_BATAS_2 = 75000;   // >= Rp75.000
    private static final double MEMBER_PERSEN_2 = 0.15;   // diskon 15%

    // Non-member
    private static final double UMUM_BATAS = 100000;      // >= Rp100.000
    private static final double UMUM_PERSEN = 0.05;       // diskon 5%

    public double hitungDiskon(double subtotal, boolean member) {
        if (subtotal < 0) {
            throw new IllegalArgumentException("Subtotal tidak boleh negatif.");
        }
        if (member) {
            if (subtotal >= MEMBER_BATAS_2) {
                return subtotal * MEMBER_PERSEN_2;
            }
            if (subtotal >= MEMBER_BATAS_1) {
                return subtotal * MEMBER_PERSEN_1;
            }
            return 0.0;
        }
        if (subtotal >= UMUM_BATAS) {
            return subtotal * UMUM_PERSEN;
        }
        return 0.0;
    }

    public String deskripsi() {
        return "Member: 10% (>= Rp30.000), 15% (>= Rp75.000). "
                + "Non-member: 5% (>= Rp100.000).";
    }
}