
package sistempenyewaankendaraan;

public class Mobil extends Kendaraan {
    
     private int kapasitas;
 
    public Mobil(String nama, double tarifPerHari, int kapasitas) {
        super(nama, tarifPerHari);
        this.kapasitas = kapasitas;
    }
 
    @Override
    public String getJenis() {
        return "Mobil, Kapasitas " + kapasitas + " penumpang";
    }
}
