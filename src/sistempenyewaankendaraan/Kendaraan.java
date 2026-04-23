
package sistempenyewaankendaraan;

public abstract class Kendaraan {
     protected String nama;
    protected double tarifPerHari;
    protected Kendaraanstrategy strategy;
 
    public Kendaraan(String nama, double tarifPerHari) {
        this.nama = nama;
        this.tarifPerHari = tarifPerHari;
    }
 
    public void setStrategy(Kendaraanstrategy strategy) {
        this.strategy = strategy;
    }
 
    public String getNama() {
        return nama;
    }
 
    public double getTarifPerHari() {
        return tarifPerHari;
    }
 
    public abstract String getJenis();
 
    /**
     * Menjalankan perhitungan sewa menggunakan strategy yang dipilih.
     * Tidak ada if-else panjang di sini — strategy menangani logika sendiri.
     */
    public String prosesSewa(int hari) {
        if (strategy == null) {
            return "Error: Strategy belum ditentukan!";
        }
        return String.format(
            "Kendaraan   : %s (%s)\n", nama, getJenis()
        ) + strategy.hitung(hari, tarifPerHari);
    }
}
