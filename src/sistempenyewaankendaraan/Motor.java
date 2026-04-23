
package sistempenyewaankendaraan;

public class Motor extends Kendaraan {
    
    private int cc;
 
    public Motor(String nama, double tarifPerHari, int cc) {
        super(nama, tarifPerHari);
        this.cc = cc;
    }

 
    @Override
    public String getJenis() {
        return "Motor, " + cc + "cc";
    }
}
