/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package BAB2;
import java.util.Scanner;
/**
 *
 * @author 𝘿𝙄𝘿𝙊𝙏𝙕𝙆𝙄𝙄 ⭐
 */

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.print("Masukkan saldo awal: Rp ");
        double saldoAwal = scanner.nextDouble();
        scanner.nextLine(); // Mengonsumsi newline
        
        nyatatuang2 pencatatan = new nyatatuang2(saldoAwal);
        
        while (true) {
            System.out.println("\n=== Menu ===");
            System.out.println("1. Tambah Transaksi");
            System.out.println("2. Tampilkan Transaksi");
            System.out.println("3. Keluar");
            System.out.print("Pilih menu: ");
            int pilihan = scanner.nextInt();
            scanner.nextLine(); // Mengonsumsi newline
            
            switch (pilihan) {
                case 1:
                    System.out.print("Masukkan jenis transaksi (Pemasukan/Pengeluaran): ");
                    String jenis = scanner.nextLine();
                    System.out.print("Masukkan nominal: Rp ");
                    double nominal = scanner.nextDouble();
                    scanner.nextLine(); // Mengonsumsi newline
                    System.out.print("Masukkan keterangan: ");
                    String keterangan = scanner.nextLine();
                    
                    pencatatan.tambahTransaksi(jenis, nominal, keterangan);
                    System.out.println("Transaksi berhasil ditambahkan!");
                    break;
                
                case 2:
                    System.out.println("\n=== Daftar Transaksi ===");
                    System.out.println("Saldo Awal: Rp " + pencatatan.getSaldoAwal());
                    System.out.println(pencatatan.getTransaksi()); // Perbaikan disini
                    break;
                
                case 3:
                    System.out.println("Terima kasih telah menggunakan program ini!");
                    scanner.close();
                    return;
                
                default:
                    System.out.println("Pilihan tidak valid, silakan coba lagi.");
            }
        }
    }
}
