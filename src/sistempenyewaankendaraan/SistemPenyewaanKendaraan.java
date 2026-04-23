package sistempenyewaankendaraan;

import java.util.Scanner

public class SistemPenyewaanKendaraan {

    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            System.out.println("============================================");
            System.out.println("   SISTEM PENYEWAAN KENDARAAN - UTB 2026   ");
            System.out.println("============================================");
            // Input jenis kendaraan
            System.out.println("\nPilih Jenis Kendaraan:");
            System.out.println("  1. Mobil");
            System.out.println("  2. Motor");
            System.out.println("  3. Truk");
            System.out.print("Masukkan jenis kendaraan: ");
            String jenisKendaraan = scanner.nextLine().trim();
            // Input jenis sewa
            System.out.println("\nPilih Jenis Sewa:");
            System.out.println("  1. Harian  (tarif normal)");
            System.out.println("  2. Mingguan (diskon 15%)");
            System.out.println("  3. Bulanan  (diskon 30%)");
            System.out.print("Masukkan jenis sewa: ");
            String jenisStrategy = scanner.nextLine().trim();
            // Input durasi
            System.out.print("\nMasukkan jumlah hari sewa: ");
            int hari = Integer.parseInt(scanner.nextLine().trim());
            System.out.println("\n--------------------------------------------");
            try {
                // Factory membuat objek — TIDAK ada "new" langsung di main
                Kendaraan kendaraan = KendaraanFactory.create(jenisKendaraan);
                Kendaraanstrategy strategy = StrategyFactory.create(jenisStrategy);
                
                // Set strategy ke kendaraan
                kendaraan.setStrategy(strategy);
                
                // Proses dan tampilkan hasil
                System.out.println("            STRUK PENYEWAAN");
                System.out.println("--------------------------------------------");
                System.out.println(kendaraan.prosesSewa(hari));
                System.out.println("--------------------------------------------");
                System.out.println("   Terima kasih telah menggunakan layanan kami!");
                
            } catch (IllegalArgumentException e) {
                System.out.println("[ERROR] " + e.getMessage());
            }
 

    }
    
}
