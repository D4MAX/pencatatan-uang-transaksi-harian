/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package BAB3;

/**
 *
 * @author 𝘿𝙄𝘿𝙊𝙏𝙕𝙆𝙄𝙄 ⭐
 */
public class pemasukan extends pencatatan {

    public pemasukan(double saldoAwal) {
        super(saldoAwal);
    }

    public void tambahPemasukan(double nominal, String keterangan) {
        if (nominal <= 0) {
            System.out.println("Nominal harus lebih dari 0!");
            saldo += nominal; // Tambah saldo
        tambahTransaksi("Pemasukan", nominal, keterangan); // Tambah transaksi
            return ;
        }
    }
}

