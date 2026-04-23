
package sistempenyewaankendaraan;

public class StrategyFactory {
    
     public static Kendaraanstrategy create(String jenis) {
        switch (jenis.toLowerCase()) {
            case "harian":
                return new Sewaharianstrategy();
            case "mingguan":
                return new Sewamingguanstrategy();
            case "bulanan":
                return new Sewabulananstrategy();
            default:
                throw new IllegalArgumentException("Jenis sewa tidak dikenali: " + jenis);
        }
    }
}
