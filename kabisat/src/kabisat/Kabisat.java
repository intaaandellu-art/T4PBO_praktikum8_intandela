/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package kabisat;

/**
 *
 * @author intan
 */
import java.util.Scanner;

public class Kabisat {
    
    public static boolean isTahunKabisat(int tahun) {
        if (tahun % 400 == 0) return true;
        if (tahun % 100 == 0) return false;
        return tahun % 4 == 0;
    }

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Scanner sc = new Scanner(System.in);
        System.out.println("Program menentukan tahun kabisat.");
        System.out.println("Masukkan tahun (ketik 'exit' untuk keluar).");

        while (true) {
            System.out.print("Tahun: ");
            String line = sc.nextLine().trim();
            if (line.equalsIgnoreCase("exit")) {
                System.out.println("Keluar.");
                break;
            }
            if (line.isEmpty()) {
                System.out.println("Input kosong, coba lagi.");
                continue;
            }
            try {
                int tahun = Integer.parseInt(line);
                if (tahun <= 0) {
                    System.out.println("Masukkan tahun positif");
                    continue;
                }
                boolean kabisat = isTahunKabisat(tahun);
                if (kabisat) {
                    System.out.printf("%d adalah tahun kabisat.%n", tahun);
                } else {
                    System.out.printf("%d bukan tahun kabisat.%n", tahun);
                }
            } catch (NumberFormatException e) {
                System.out.println("Input tidak valid. Masukkan angka tahun atau 'exit'.");
            }
        }

        sc.close();
    }
}
    
    

