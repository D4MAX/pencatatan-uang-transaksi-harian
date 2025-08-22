/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package BAB6;

/**
 *
 * @author 𝘿𝙄𝘿𝙊𝙏𝙕𝙆𝙄𝙄 ⭐
 */
public class Main {
    public static void main(String[] args) {
        Pemasukan pemasukan1 = new Pemasukan("2023-10-01", 1500000, "Gaji");
        Pengeluaran pengeluaran1 = new Pengeluaran("2023-10-02", 500000, "Makanan");

        pemasukan1.tampilkanDetail();
        System.out.println();
        pengeluaran1.tampilkanDetail();
    }
}
