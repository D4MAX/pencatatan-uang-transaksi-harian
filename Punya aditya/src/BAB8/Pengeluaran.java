/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package BAB8;

import BAB7.*;

/**
 *
 * @author 𝘿𝙄𝘿𝙊𝙏𝙕𝙆𝙄𝙄 ⭐
 */
public class Pengeluaran extends Pencatatan {
    private String kategori;

    public Pengeluaran(String tanggal, double jumlah, String kategori) {
        super(tanggal, jumlah);
        this.kategori = kategori;
    }

    @Override
    public void tampilkanDetail() {
        System.out.println("Pengeluaran:");
        System.out.println("Tanggal: " + tanggal);
        System.out.println("Jumlah: " + jumlah);
        System.out.println("Kategori: " + kategori);
    }
}

