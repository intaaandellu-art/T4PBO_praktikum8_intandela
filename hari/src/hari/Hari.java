/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package hari;

/**
 *
 * @author intan
 */
import java.util.Scanner;

public class Hari {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Scanner scanner = new Scanner(System.in);
        System.out.print("Masukkan kode hari (1-7): ");

        if (!scanner.hasNextInt()) {
            System.out.println("Input bukan angka. Silakan masukkan angka 1 sampai 7.");
            scanner.close();
            return;
        }

        int kode = scanner.nextInt();
        String namaHari;

        switch (kode) {
            case 1: namaHari = "Senin"; break;
            case 2: namaHari = "Selasa"; break;
            case 3: namaHari = "Rabu"; break;
            case 4: namaHari = "Kamis"; break;
            case 5: namaHari = "Jumat"; break;
            case 6: namaHari = "Sabtu"; break;
            case 7: namaHari = "Minggu"; break;
            default:
            namaHari = null;
        }

        if (namaHari != null) {
            System.out.println("Nama hari: " + namaHari);
        } else {
            System.out.println("Kode tidak valid. Masukkan angka antara 1 dan 7.");
        }

        scanner.close();

    }
    
}
