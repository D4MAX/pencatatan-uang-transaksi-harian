/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package BAB10;


/**
 *
 * @author 𝘿𝙄𝘿𝙊𝙏𝙕𝙆𝙄𝙄 ⭐
 */
public class Pengeluaran implements Pencatatan {
    private String tanggal;
    private double jumlah;
    private String kategori;
    private String nim;

    public Pengeluaran(String nim, String tanggal, double jumlah, String kategori) {
        this.nim = nim;
        this.tanggal = tanggal;
        this.jumlah = jumlah;
        this.kategori = kategori;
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
        System.out.println("Pengeluaran:");
        System.out.println("Tanggal : " + tanggal);
        System.out.println("Jumlah  : " + jumlah);
        System.out.println("Kategori: " + kategori);
    }
}


