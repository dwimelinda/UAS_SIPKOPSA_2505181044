/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package kontrol;

/**
 *
 * @author ASUS
 */

import java.util.ArrayList;
import java.util.List;

public class PusatPerubahan {
    private final List<Runnable> pendengar = new ArrayList<>();

    public void daftarPendengar(Runnable aksi) {
        if (aksi != null) {
            pendengar.add(aksi);
        }
    }

    public void beriTahuPerubahan() {
        for (Runnable aksi : pendengar) {
            aksi.run();
        }
    }
}
