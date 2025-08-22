/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package BAB1;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        pencatatankeuangann pencatatan = new pencatatankeuangann();
        
        while (true) {
            System.out.println("\n=== Pencatatan Keuangan ===");
            System.out.println("1. Tambah Transaksi");
            System.out.println("2. Tampilkan Transaksi");
            System.out.println("3. Keluar");
            System.out.print("Pilih menu: ");
            int pilihan = scanner.nextInt();
            scanner.nextLine(); // membersihkan newline

            if (pilihan == 1) {
                System.out.print("Masukkan jenis transaksi (Pemasukan/Pengeluaran): ");
                String jenis = scanner.nextLine();
                System.out.print("Masukkan nominal: ");
                double nominal = scanner.nextDouble();
                scanner.nextLine(); // membersihkan newline
                System.out.print("Masukkan keterangan: ");
                String keterangan = scanner.nextLine();
                
                pencatatan.tambahTransaksi(jenis, nominal, keterangan);
                System.out.println("Transaksi berhasil ditambahkan.");
            } else if (pilihan == 2) {
                pencatatan.tampilkanTransaksi();
            } else if (pilihan == 3) {
                System.out.println("Terima kasih! Program selesai.");
                break;
            } else {
                System.out.println("Pilihan tidak valid. Silakan coba lagi.");
            }
        }
        
        scanner.close();
    }
}
