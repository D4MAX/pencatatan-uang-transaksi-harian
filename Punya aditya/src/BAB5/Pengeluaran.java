/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package BAB5;


/**
 *
 * @author 𝘿𝙄𝘿𝙊𝙏𝙕𝙆𝙄𝙄 ⭐
 */
public class Pengeluaran extends Pemasukan {

    public Pengeluaran(double saldoAwal) {
        super(saldoAwal);
    }

    // Method overloading: tambahPengeluaran dengan keterangan
    public void tambahPengeluaran(double nominal, String keterangan) {
        if (nominal <= 0) {
            System.out.println("Nominal harus lebih dari 0!");
            return;
        }
        if (transaksi.getSaldo() < nominal) {
            System.out.println("Saldo tidak cukup untuk transaksi ini!");
            return;
        }
        transaksi.tambahTransaksi("Pengeluaran", nominal, keterangan);
    }

    // Method overloading: tambahPengeluaran tanpa keterangan
    public void tambahPengeluaran(double nominal) {
        if (nominal <= 0) {
            System.out.println("Nominal harus lebih dari 0!");
            return;
        }
        transaksi.tambahTransaksi("Pengeluaran", nominal, "Pengeluaran Tanpa Keterangan");  // Default keterangan
    }

    // Overriding method toString() untuk menampilkan info Pengeluaran
    @Override
    public String toString() {
        return "Pengeluaran [Saldo: " + transaksi.getSaldo() + ", Transaksi: " + transaksi.getTransaksi() + "]";
    }
}

