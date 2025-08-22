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
public class Pemasukan extends Pencatatan {
    private String sumber;

    public Pemasukan(String tanggal, double jumlah, String sumber) {
        super(tanggal, jumlah);
        this.sumber = sumber;
    }

    @Override
    public void tampilkanDetail() {
        System.out.println("Pemasukan:");
        System.out.println("Tanggal: " + tanggal);
        System.out.println("Jumlah: " + jumlah);
        System.out.println("Sumber: " + sumber);
    }
}
