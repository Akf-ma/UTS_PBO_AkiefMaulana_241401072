package jawaban2;

public class Kendaraan {
    private String jenisKendaraan;
    private int durasiParkir;
    private double totalBiaya;

    // Constructor
    public Kendaraan(String jenisKendaraan) {
        this.jenisKendaraan = jenisKendaraan.toLowerCase();
    }

    // Method Overloading 1: Input durasi manual
    public void hitungBiaya(int durasi) {
        this.durasiParkir = durasi;
        kalkulasiTarif();
    }

    // Method Overloading 2: Input jam masuk dan keluar
    public void hitungBiaya(int jamMasuk, int jamKeluar) {
        // Logika sederhana: jika jam keluar lebih kecil, anggap lewat tengah malam
        if (jamKeluar >= jamMasuk) {
            this.durasiParkir = jamKeluar - jamMasuk;
        } else {
            this.durasiParkir = (24 - jamMasuk) + jamKeluar;
        }
        kalkulasiTarif();
    }

    // Method pembantu untuk menghitung tarif dan diskon
    private void kalkulasiTarif() {
        double tarifPerJam = 0;

        if (jenisKendaraan.equals("motor")) {
            tarifPerJam = 2000;
        } else if (jenisKendaraan.equals("mobil")) {
            tarifPerJam = 5000;
        } else if (jenisKendaraan.equals("truk")) {
            tarifPerJam = 10000;
        } else {
            System.out.println("Jenis kendaraan tidak valid!");
            return;
        }

        totalBiaya = tarifPerJam * durasiParkir;

        // Diskon 10% jika parkir lebih dari 5 jam
        if (durasiParkir > 5) {
            totalBiaya = totalBiaya - (totalBiaya * 0.10);
        }
    }

    public String getJenisKendaraan() { return jenisKendaraan; }
    public int getDurasiParkir() { return durasiParkir; }
    public double getTotalBiaya() { return totalBiaya; }
}