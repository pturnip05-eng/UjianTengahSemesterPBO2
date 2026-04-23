
package sistempenyewaankendaraan;

public class KendaraanFactory {
    
    public static Kendaraan create(String jenis) {
        switch (jenis.toLowerCase()) {
            case "mobil":
                return new Mobil("Toyota Avanza", 300000, 7);
            case "motor":
                return new Motor("Honda Beat", 75000, 110);
            case "truk":
                return new Truk("Mitsubishi Colt Diesel", 700000, 4.5);
            default:
                throw new IllegalArgumentException("Jenis kendaraan tidak dikenali: " + jenis);
        }
    }
}
