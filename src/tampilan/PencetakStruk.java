/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tampilan;

/**
 *
 * @author ASUS
 */

import java.awt.print.PrinterException;
import java.io.StringReader;
import javax.swing.JTextArea;

public class PencetakStruk {
    public boolean cetak(String teksStruk) {
        if (teksStruk == null || teksStruk.isBlank()) {
            return false;
        }
        JTextArea area = new JTextArea(teksStruk);
        try {
            new StringReader(teksStruk).close();
            return area.print();
        } catch (PrinterException e) {
            return false;
        }
    }
}
