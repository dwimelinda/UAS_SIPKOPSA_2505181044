/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package basisdata;

/**
 *
 * @author ASUS
 */

public class GalatData extends RuntimeException {
    public GalatData(String pesan) {
        super(pesan);
    }

    public GalatData(String pesan, Throwable penyebab) {
        super(pesan, penyebab);
    }
    
}
