
package sistempenyewaankendaraan;

public class Sewabulananstrategy implements Kendaraanstrategy{
    
     private static final double DISKON = 0.30;

    Sewabulananstrategy() {
       
    }
 
    @Override
    public String hitung(int hari, double tarifPerHari) {
        double totalSebelumDiskon = hari * tarifPerHari;
        double diskon = totalSebelumDiskon * DISKON;
        double total = totalSebelumDiskon - diskon;
        return String.format(
            "Jenis Sewa  : Bulanan\n" +
            "Durasi      : %d hari\n" +
            "Tarif/Hari  : Rp %.0f\n" +
            "Subtotal    : Rp %.0f\n" +
            "Diskon 30%%  : Rp %.0f\n" +
            "Total Biaya : Rp %.0f",
            hari, tarifPerHari, totalSebelumDiskon, diskon, total
        );
    }
}
