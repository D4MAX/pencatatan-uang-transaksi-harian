/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package BAB3;

/**
 *
 * @author 𝘿𝙄𝘿𝙊𝙏𝙕𝙆𝙄𝙄 ⭐
 */

 public class Pengeluaran extends pencatatan {

    public Pengeluaran(double saldoAwal) {
        super(saldoAwal);
    }

    public void tambahPengeluaran(double nominal, String keterangan) {
        if (nominal <= 0) {
            System.out.println("Nominal harus lebih dari 0!");
            return;
        }
        if (saldo < nominal) {
            System.out.println("Saldo tidak cukup untuk transaksi ini!");
            return;
        }
        saldo -= nominal; // Kurangi saldo
        tambahTransaksi("Pengeluaran", nominal, keterangan); // Tambah transaksi
    }
}
