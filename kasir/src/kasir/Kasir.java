/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package kasir;

/**
 *
 * @author intan
 */
import java.util.Scanner;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
public class Kasir {
    
    // Format ke Rupiah, mis. 2500000 -> Rp2.500.000
    private static String formatRupiah(double amount) {
        DecimalFormatSymbols symbols = new DecimalFormatSymbols();
        symbols.setGroupingSeparator('.');
        symbols.setDecimalSeparator(',');
        DecimalFormat df = new DecimalFormat("#,##0", symbols);
        return "Rp" + df.format(amount);
    }
    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
         Scanner sc = new Scanner(System.in);

        System.out.println("Program Kasir Sederhana");
        System.out.print("Masukkan total belanja: ");
        String in = sc.nextLine().trim().replace(".", "").replace(",", "");
        double totalBelanja;
        try {
            totalBelanja = Double.parseDouble(in);
            if (totalBelanja < 0) throw new NumberFormatException();
        } catch (NumberFormatException e) {
            System.out.println("Input total belanja tidak valid.");
            sc.close();
            return;
        }

        System.out.print("Apakah memiliki kartu member? (Y/N): ");
        String hasMemberInput = sc.nextLine().trim().toLowerCase();
        boolean isMember = hasMemberInput.equals("y") || hasMemberInput.equals("yes") || hasMemberInput.equals("ya");
        double diskon = 0.0;
        if (isMember) {
            if (totalBelanja > 500_000) {
                diskon = 50_000;
            } else if (totalBelanja > 100_000) {
                diskon = 15_000;
            } else {
                diskon = 0;
            }
        } else {
            if (totalBelanja > 100_000) {
                diskon = 10_000;
            } else {
                diskon = 0;
            }
        }

        double harusDibayar = totalBelanja - diskon;
        System.out.println();
        System.out.println("Total belanja   : " + formatRupiah(totalBelanja));
        System.out.println("Member?         : " + (isMember ? "Ya" : "Tidak"));
        System.out.println("Diskon          : " + formatRupiah(diskon));
        System.out.println("Yang harus dibayar : " + formatRupiah(harusDibayar));

        double uangDiberikan = 0;
        while (true) {
            System.out.print("Masukkan uang yang diberikan pembeli: ");
            String uangIn = sc.nextLine().trim().replace(".", "").replace(",", "");
            try {
                uangDiberikan = Double.parseDouble(uangIn);
                if (uangDiberikan < 0) throw new NumberFormatException();
            } catch (NumberFormatException e) {
                System.out.println("Input uang tidak valid. Coba lagi.");
                continue;
            }
            if (uangDiberikan < harusDibayar) {
                System.out.println("Uang tidak cukup. Kurang " + formatRupiah(harusDibayar - uangDiberikan));
                System.out.print("Apakah ingin memasukkan ulang uang? (Y untuk ulang, lainnya batal): ");
                String ulang = sc.nextLine().trim().toLowerCase();
                if (ulang.equals("y") || ulang.equals("yes") || ulang.equals("ya")) {
                    continue;
                } else {
                    System.out.println("Transaksi dibatalkan.");
                    sc.close();
                    return;
                }
            } else {
                break;
            }
        }
        double kembalian = uangDiberikan - harusDibayar;
        System.out.println();
        System.out.println("--- Struk ---");
        System.out.println("Total Belanja : " + formatRupiah(totalBelanja));
        System.out.println("Diskon        : " + formatRupiah(diskon));
        System.out.println("Bayar         : " + formatRupiah(harusDibayar));
        System.out.println("Uang Diterima : " + formatRupiah(uangDiberikan));
        System.out.println("Kembalian     : " + formatRupiah(kembalian));

        sc.close();
    }
}
    
