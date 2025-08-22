/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package BAB5;
import java.util.ArrayList;

/**
 *
 * @author 𝘿𝙄𝘿𝙊𝙏𝙕𝙆𝙄𝙄 ⭐
 */
public class Transaksi {
    private ArrayList<String> daftarTransaksi; // Diubah menjadi private
    private double saldo; // Diubah menjadi private
    private double saldoAwal; // Diubah menjadi private

    public Transaksi(double saldoAwal) {
        this.daftarTransaksi = new ArrayList<>();
        this.saldo = saldoAwal;
        this.saldoAwal = saldoAwal;
    }

    protected void tambahTransaksi(String transaksi) {
        daftarTransaksi.add(transaksi);
    }
    
    public double getSaldoAwal() { // Metode untuk mendapatkan saldo awal
        return saldoAwal;
    }
    
    public double getSaldo() { // Metode untuk mendapatkan saldo saat ini
        return saldo;
    }
    
    public String getTransaksi() { // Metode untuk mendapatkan daftar transaksi
        StringBuilder transaksi = new StringBuilder();
        for (String t : daftarTransaksi) {
            transaksi.append(t).append("\n");
        }
        return transaksi.toString();
    }
      
    public void tambahTransaksi(String jenis, double nominal, String keterangan) {
        if (nominal <= 0) {
            System.out.println("Nominal harus lebih dari 0!");
            return;
        }
        if (jenis.equalsIgnoreCase("Pemasukan")) {
        saldo += nominal;
    } else if (jenis.equalsIgnoreCase("Pengeluaran")) {
        saldo -= nominal;
    } else {
      System.out.println("Saldo tidak cukup untuk transaksi ini!");
        return;
            }
        daftarTransaksi.add(jenis + " - Rp " + nominal + " (" + keterangan + ")");
    }

    // Overloading: tambah pemasukan tanpa keterangan
    public void tambahPemasukan(double nominal) {
        tambahPemasukan(nominal, "Pemasukan tanpa keterangan");
    }

    public void tambahPemasukan(double nominal, String keterangan) {
        if (nominal <= 0) {
            System.out.println("Nominal harus lebih dari 0!");
            return;
        }
        saldo += nominal;
        tambahTransaksi("Pemasukan", nominal, keterangan);
    }
}
