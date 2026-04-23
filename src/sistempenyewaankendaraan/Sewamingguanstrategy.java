
package sistempenyewaankendaraan;

public class Sewamingguanstrategy implements Kendaraanstrategy {
    
    private static final double DISKON = 0.15;

    Sewamingguanstrategy() {
       
    }
 
    @Override
    public String hitung(int hari, double tarifPerHari) {
        double totalSebelumDiskon = hari * tarifPerHari;
        double diskon = totalSebelumDiskon * DISKON;
        double total = totalSebelumDiskon - diskon;
        return String.format(
            "Jenis Sewa  : Mingguan\n" +
            "Durasi      : %d hari\n" +
            "Tarif/Hari  : Rp %.0f\n" +
            "Subtotal    : Rp %.0f\n" +
            "Diskon 15%%  : Rp %.0f\n" +
            "Total Biaya : Rp %.0f",
            hari, tarifPerHari, totalSebelumDiskon, diskon, total
        );
    }
}
