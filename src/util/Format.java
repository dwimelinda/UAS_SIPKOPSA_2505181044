/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package util;

/**
 *
 * @author ASUS
 */

import java.text.NumberFormat;
import java.util.Locale;

public class Format {

    private static final Locale INDONESIA = Locale.of("id", "ID");

    public static String rupiah(double nilai) {
        return "Rp" + NumberFormat.getNumberInstance(INDONESIA).format(Math.round(nilai));
    }

    public static String angka(double nilai) {
        return NumberFormat.getNumberInstance(INDONESIA).format(Math.round(nilai));
    }
}