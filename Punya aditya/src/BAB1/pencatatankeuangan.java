/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package BAB1;
import java.util.ArrayList;

public class pencatatankeuangan {
    protected ArrayList<String> daftarTransaksi;
    protected double saldo;
    protected double saldoAwal;

    // 🔥 Konstruktor untuk inisialisasi saldo awal
    public pencatatankeuangan(double saldoAwal) {
        this.saldoAwal = saldoAwal;
        this.saldo = saldoAwal;
        this.daftarTransaksi = new ArrayList<>();
    }

    public double getSaldoAwal() {
        return saldoAwal;
    }
    
    public String getTransaksi() {
        StringBuilder transaksi = new StringBuilder();
        for (String t : daftarTransaksi) {
            transaksi.append(t).append("\n");
        }
        return transaksi.toString();
    }

    public void tambahTransaksi(String jenis, double nominal, String keterangan) {
        if (jenis.equalsIgnoreCase("Pemasukan")) {
            saldo += nominal;
        } else if (jenis.equalsIgnoreCase("Pengeluaran")) {
            if (saldo >= nominal) {
                saldo -= nominal;
            } else {
                System.out.println("Saldo tidak mencukupi!");
                return;
            }
        }
        daftarTransaksi.add(jenis + ": Rp " + nominal + " (" + keterangan + ")");
    }
}


