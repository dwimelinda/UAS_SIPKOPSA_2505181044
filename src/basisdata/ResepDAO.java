/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package basisdata;

/**
 *
 * @author ASUS
 */

import java.util.List;
import model.PemakaianBahan;

public interface ResepDAO {
    List<PemakaianBahan> ambilResep(String kodeMenu) throws GalatData;
}
