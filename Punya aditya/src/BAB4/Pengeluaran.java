/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package BAB4;

/**
 *
 * @author 𝘿𝙄𝘿𝙊𝙏𝙕𝙆𝙄𝙄 ⭐
 */
public class Pengeluaran extends pencatatan_keuangan {

    public Pengeluaran(double saldoAwal) {
        super(saldoAwal);
    }

    public void tambahPengeluaran(double nominal, String keterangan) {
        if (nominal <= 0) {
            System.out.println("Nominal harus lebih dari 0!");
            return;
        }
        if (getSaldo() < nominal) { // Menggunakan metode getter untuk saldo
            System.out.println("Saldo tidak cukup untuk transaksi ini!");
            return;
        }
        super.tambahTransaksi("Pengeluaran", nominal, keterangan); // Panggil metode dari superclass
    }
}
