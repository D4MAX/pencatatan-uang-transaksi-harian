/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package BAB1;
import java.util.ArrayList;
/**
 *
 * @author 𝘿𝙄𝘿𝙊𝙏𝙕𝙆𝙄𝙄 ⭐
 */
public class pencatatankeuangann {
    private ArrayList<String> daftarTransaksi;
    private double saldo;

    public pencatatankeuangann() {
        this.daftarTransaksi = new ArrayList<>();
        this.saldo = 0;
    }

    public pencatatankeuangann(double saldoAwal) {
        this(); // panggil konstruktor default
        this.saldo = saldoAwal;
    }

    public void tambahTransaksi(String jenis, double nominal, String keterangan) {
        if (jenis.equalsIgnoreCase("Pemasukan")) {
            saldo += nominal;
        } else if (jenis.equalsIgnoreCase("Pengeluaran")) {
            saldo -= nominal;
        }
        daftarTransaksi.add(jenis + " - Rp " + nominal + " (" + keterangan + ")");
    }

    public double getSaldo() {
        return saldo;
    }

    public String getTransaksi() {
        StringBuilder sb = new StringBuilder();
        for (String transaksi : daftarTransaksi) {
            sb.append(transaksi).append("\n");
        }
        return sb.toString();
    }

    void tampilkanTransaksi() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
}