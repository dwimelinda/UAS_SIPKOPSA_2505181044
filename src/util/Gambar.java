/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package util;

/**
 *
 * @author ASUS
 */

import java.awt.Image;
import java.net.URL;
import javax.swing.ImageIcon;

public class Gambar {
    public static ImageIcon muatIcon(String pathResource, int lebar, int tinggi) {
        if (pathResource == null || pathResource.isBlank()) {
            return null;
        }
        URL url = Gambar.class.getResource(pathResource);
        if (url == null) {
            return null;
        }
        ImageIcon ikonAsli = new ImageIcon(url);
        Image skala = ikonAsli.getImage().getScaledInstance(lebar, tinggi, Image.SCALE_SMOOTH);
        return new ImageIcon(skala);
    }
}
