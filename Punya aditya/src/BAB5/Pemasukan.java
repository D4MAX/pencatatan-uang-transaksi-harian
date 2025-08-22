/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package BAB5;

/**
 *
 * @author 𝘿𝙄𝘿𝙊𝙏𝙕𝙆𝙄𝙄 ⭐
 */

public class Pemasukan {

    Transaksi transaksi;  // Komposisi: Pemasukan "memiliki" Transaksi

    public Pemasukan(double saldoAwal) {
        transaksi = new Transaksi(saldoAwal);
    }

    // Method overloading: tambahPemasukan dengan keterangan
    public void tambahPemasukan(double nominal, String keterangan) {
        if (nominal <= 0) {
            System.out.println("Nominal harus lebih dari 0!");
            return;
        }
        transaksi.tambahTransaksi("Pemasukan", nominal, keterangan);  // Pakai method dari Transaksi
    }

    // Method overloading: tambahPemasukan tanpa keterangan
    public void tambahPemasukan(double nominal) {
        if (nominal <= 0) {
            System.out.println("Nominal harus lebih dari 0!");
            return;
        }
        transaksi.tambahTransaksi("Pemasukan", nominal, "Pemasukan Tanpa Keterangan");  // Default keterangan
    }

    public double getSaldo() {
        return transaksi.getSaldo();  // Ambil saldo dari Transaksi
    }

    public String getTransaksi() {
        return transaksi.getTransaksi();  // Ambil daftar transaksi dari Transaksi
    }
}