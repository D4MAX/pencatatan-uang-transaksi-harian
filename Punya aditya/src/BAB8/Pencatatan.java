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
public abstract class Pencatatan {
    protected String tanggal;
    protected double jumlah;

    public Pencatatan(String tanggal, double jumlah) {
        this.tanggal = tanggal;
        this.jumlah = jumlah;
    }

    public abstract void tampilkanDetail();
}