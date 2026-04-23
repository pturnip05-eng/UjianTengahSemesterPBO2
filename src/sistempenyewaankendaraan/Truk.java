
package sistempenyewaankendaraan;

public class Truk extends Kendaraan {
    
    private double tonase;
 
    public Truk(String nama, double tarifPerHari, double tonase) {
        super(nama, tarifPerHari);
        this.tonase = tonase;
    }
 
    @Override
    public String getJenis() {
        return "Truk, Tonase " + tonase + " ton";
    }
}
