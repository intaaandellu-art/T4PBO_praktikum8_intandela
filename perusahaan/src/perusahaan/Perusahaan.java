/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package perusahaan;

/**
 *
 * @author intan
 */
import java.util.Scanner;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;

public class Perusahaan {
    
    // Format angka ke bentuk Rupiah, mis. 2500000 -> Rp2.500.000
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

        System.out.println("Program menghitung pendapatan salesman");
        System.out.println("Ketentuan:");
        System.out.println(" - Penjualan hingga Rp2.000.000  => uang jasa Rp100.000 + komisi 10%");
        System.out.println(" - Penjualan di atas Rp2.000.000 hingga Rp5.000.000 => uang jasa Rp200.000 + komisi 15%");
        System.out.println(" - Penjualan di atas Rp5.000.000 => uang jasa Rp300.000 + komisi 20%");
        System.out.println();

        System.out.print("Masukkan jumlah penjualan hari ini: ");
        String input = sc.nextLine().trim();

        // Bersihkan input agar pengguna bisa memasukkan dengan titik/koma ribuan jika ingin
        input = input.replace(".", "").replace(",", "");

        double penjualan;
        try {
            penjualan = Double.parseDouble(input);
            if (penjualan < 0) {
                System.out.println("Jumlah penjualan tidak boleh negatif.");
                sc.close();
                return;
            }
        } catch (NumberFormatException e) {
            System.out.println("Input tidak valid. Masukkan angka penjualan.");
            sc.close();
            return;
        }

        double uangJasa;
        double persenKomisi;

        if (penjualan <= 2_000_000) {
            uangJasa = 100_000;
            persenKomisi = 0.10; // 10%
        } else if (penjualan <= 5_000_000) {
            uangJasa = 200_000;
            persenKomisi = 0.15; // 15%
        } else {
            uangJasa = 300_000;
            persenKomisi = 0.20; // 20%
        }

        double komisi = persenKomisi * penjualan;
        double totalPendapatan = uangJasa + komisi;

        System.out.println();
        System.out.println("--- Rincian Pendapatan ---");
        System.out.println("Penjualan Hari Ini  : " + formatRupiah(penjualan));
        System.out.println("Uang Jasa           : " + formatRupiah(uangJasa));
        System.out.println(String.format("Persen Komisi       : %.0f%%", persenKomisi * 100));
        System.out.println("Jumlah Komisi       : " + formatRupiah(komisi));
        System.out.println("Total Pendapatan    : " + formatRupiah(totalPendapatan));

        sc.close();
    }
}
    
