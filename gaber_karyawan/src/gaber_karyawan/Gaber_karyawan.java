/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package gaber_karyawan;

/**
 *
 * @author intan
 */
import java.util.Scanner;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;

public class Gaber_karyawan {
    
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

        System.out.print("Masukkan NIK: ");
        String nik = sc.nextLine().trim();

        System.out.print("Masukkan Nama: ");
        String nama = sc.nextLine().trim();

        System.out.println("\nKode Golongan:");
        System.out.println("1 = Menikah (Rp1.200.000)");
        System.out.println("2 = Belum menikah (Rp1.500.000)");
        System.out.println("3 = Cerai (Rp1.750.000)");
        System.out.println("4 = Menikah dan punya anak (Rp2.000.000)");
        System.out.print("Masukkan Kode Golongan (1-4): ");
        int kodeGol;
        try {
            kodeGol = Integer.parseInt(sc.nextLine().trim());
        } catch (NumberFormatException e) {
            System.out.println("Input kode golongan tidak valid. Harus angka 1-4.");
            sc.close();
            return;
        }

        System.out.print("Masukkan Jumlah Anak (0 jika tidak ada): ");
        int jumlahAnak;
        try {
            jumlahAnak = Integer.parseInt(sc.nextLine().trim());
            if (jumlahAnak < 0) {
                System.out.println("Jumlah anak tidak boleh negatif.");
                sc.close();
                return;
            }
        } catch (NumberFormatException e) {
            System.out.println("Input jumlah anak harus angka.");
            sc.close();
            return;
        }

        sc.close();

        // Gaji pokok berdasarkan kode golongan
        double gajiPokok;
        String status;
        switch (kodeGol) {
            case 1:
                gajiPokok = 1_200_000;
                status = "Menikah";
                break;
            case 2:
                gajiPokok = 1_500_000;
                status = "Belum menikah";
                break;
            case 3:
                gajiPokok = 1_750_000;
                status = "Cerai";
                break;
            case 4:
                gajiPokok = 2_000_000;
                status = "Menikah dan punya anak";
                // kode 4 mengindikasikan punya anak; jika user memasukkan 0, beri peringatan dan set ke 1
                if (jumlahAnak == 0) {
                    System.out.println("Peringatan: Kode 4 menunjukkan 'Menikah dan punya anak'. Jumlah anak diset ke 1 secara otomatis.");
                    jumlahAnak = 1;
                }
                break;
            default:
                System.out.println("Kode golongan tidak valid. Pilih 1-4.");
                return;
        }

        // Tentukan hak tunjangan pasangan dari kode (1 atau 4 => menikah)
        boolean isMenikah = (kodeGol == 1 || kodeGol == 4);

        double tunjanganPasangan = isMenikah ? 0.10 * gajiPokok : 0.0; // 10% jika menikah
        double tunjanganAnak = 0.05 * gajiPokok * jumlahAnak; // 5% per anak
        double totalTunjangan = tunjanganPasangan + tunjanganAnak;
        double gajiBersih = gajiPokok + totalTunjangan;

        // Tampilkan hasil
        System.out.println("\n--- Rincian Gaji ---");
        System.out.println("NIK               : " + nik);
        System.out.println("Nama              : " + nama);
        System.out.println("Kode Golongan     : " + kodeGol);
        System.out.println("Status            : " + status);
        System.out.println("Jumlah Anak       : " + jumlahAnak);
        System.out.println("Gaji Pokok        : " + formatRupiah(gajiPokok));
        System.out.println("Tunjangan Pasangan: " + formatRupiah(tunjanganPasangan));
        System.out.println("Tunjangan Anak    : " + formatRupiah(tunjanganAnak));
        System.out.println("Total Tunjangan   : " + formatRupiah(totalTunjangan));
        System.out.println("Gaji Bersih       : " + formatRupiah(gajiBersih));
    }
}

    

