/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package luas_bangun_datar;

/**
 *
 * @author intan
 */
import java.util.Scanner;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;

public class Luas_bangun_datar {
        private static String formatNumber(double value) {
        DecimalFormatSymbols symbols = new DecimalFormatSymbols();
        symbols.setGroupingSeparator('.');
        symbols.setDecimalSeparator(',');
        DecimalFormat df = new DecimalFormat("#,##0.##", symbols);
        return df.format(value);
    }
    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Scanner sc = new Scanner(System.in);

        System.out.println("Program Perhitungan Luas Bangun Datar");
        System.out.println("1. Luas Persegi");
        System.out.println("2. Luas Segitiga");
        System.out.println("3. Luas Lingkaran");
        System.out.println("4. Luas Trapesium");
        System.out.println("5. Luas Layang-layang");
        System.out.print("Pilih menu (1-5): ");

        int pilihan;
        try {
            pilihan = Integer.parseInt(sc.nextLine().trim());
        } catch (NumberFormatException e) {
            System.out.println("Input tidak valid. Pilih angka 1-5.");
            sc.close();
            return;
        }
        
        double luas = 0;
        switch (pilihan) {
            case 1: // Persegi
                System.out.print("Masukkan panjang sisi: ");
                double s = readDouble(sc);
                if (Double.isNaN(s)) { sc.close(); return; }
                luas = s * s;
                System.out.println("Luas Persegi = " + formatNumber(luas));
                break;

            case 2: // Segitiga
                System.out.print("Masukkan alas: ");
                double a = readDouble(sc);
                if (Double.isNaN(a)) { sc.close(); return; }
                System.out.print("Masukkan tinggi: ");
                double t = readDouble(sc);
                if (Double.isNaN(t)) { sc.close(); return; }
                luas = 0.5 * a * t;
                System.out.println("Luas Segitiga = " + formatNumber(luas));
                break;

            case 3: // Lingkaran
                System.out.print("Masukkan jari-jari: ");
                double r = readDouble(sc);
                if (Double.isNaN(r)) { sc.close(); return; }
                luas = Math.PI * r * r;
                System.out.println("Luas Lingkaran = " + formatNumber(luas));
                break;

            case 4: // Trapesium
                System.out.print("Masukkan sisi sejajar a: ");
                double a1 = readDouble(sc);
                if (Double.isNaN(a1)) { sc.close(); return; }
                System.out.print("Masukkan sisi sejajar b: ");
                double b1 = readDouble(sc);
                if (Double.isNaN(b1)) { sc.close(); return; }
                System.out.print("Masukkan tinggi: ");
                double t1 = readDouble(sc);
                if (Double.isNaN(t1)) { sc.close(); return; }
                luas = 0.5 * (a1 + b1) * t1;
                System.out.println("Luas Trapesium = " + formatNumber(luas));
                break;

            case 5: // Layang-layang
                System.out.print("Masukkan diagonal 1: ");
                double d1 = readDouble(sc);
                if (Double.isNaN(d1)) { sc.close(); return; }
                System.out.print("Masukkan diagonal 2: ");
                double d2 = readDouble(sc);
                if (Double.isNaN(d2)) { sc.close(); return; }
                luas = 0.5 * d1 * d2;
                System.out.println("Luas Layang-layang = " + formatNumber(luas));
                break;

            default:
                System.out.println("Pilihan tidak tersedia.");
        }

        sc.close();
    }
    private static double readDouble(Scanner sc) {
        String line = sc.nextLine().trim().replace(".", "").replace(",", ".");
        try {
            double val = Double.parseDouble(line);
            if (val < 0) {
                System.out.println("Nilai tidak boleh negatif.");
                return Double.NaN;
            }
            return val;
        } catch (NumberFormatException e) {
            System.out.println("Input tidak valid.");
            return Double.NaN;
        }
    }
}
    
    

