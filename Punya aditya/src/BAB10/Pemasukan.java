/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package BAB10;



/**
 *
 * @author 𝘿𝙄𝘿𝙊𝙏𝙕𝙆𝙄𝙄 ⭐
 */
public class Pemasukan implements Pencatatan {
    private String tanggal;
    private double jumlah;
    private String sumber;
    private String nim;

    public Pemasukan(String nim, String tanggal, double jumlah, String sumber) {
        this.nim = nim;
        this.tanggal = tanggal;
        this.jumlah = jumlah;
        this.sumber = sumber;
    }

    @Override
    public double getJumlah() {
        return jumlah;
    }

    @Override
    public String getNim() {
        return nim;
    }

    public void tampilkanDetail() {
        System.out.println("Pemasukan:");
        System.out.println("Tanggal: " + tanggal);
        System.out.println("Jumlah : " + jumlah);
        System.out.println("Sumber : " + sumber);
    }
}

