/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package kontrol;

/**
 *
 * @author ASUS
 */

import model.Pengguna;

public class KontrolLogin {
    public Pengguna autentikasi(String username, String password) {
        if (username == null || username.isBlank() || password == null || password.isBlank()) {
            throw new IllegalArgumentException("Username dan password wajib diisi.");
        }
        if ("kasir_sanubari".equalsIgnoreCase(username.trim()) && "kopi123".equals(password)) {
            return new Pengguna("USR-01", "Kasir Sanubari", "KASIR");
        }
        if ("admin_sanubari".equalsIgnoreCase(username.trim()) && "admin123".equals(password)) {
            return new Pengguna("USR-02", "Barista & Admin", "ADMIN");
        }
        throw new IllegalArgumentException("Username atau password salah.");
    }
}
