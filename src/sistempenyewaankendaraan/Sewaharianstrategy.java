
package sistempenyewaankendaraan;

public class Sewaharianstrategy implements Kendaraanstrategy {

    Sewaharianstrategy() {
    
    }
    
        @Override
    public String hitung(int hari, double tarifPerHari) {
        double total = hari * tarifPerHari;
        return String.format(
            "Jenis Sewa  : Harian\n" +
            "Durasi      : %d hari\n" +
            "Tarif/Hari  : Rp %.0f\n" +
            "Total Biaya : Rp %.0f",
            hari, tarifPerHari, total
        );
    }
}
    

   
