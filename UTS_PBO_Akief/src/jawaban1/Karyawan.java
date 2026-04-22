package jawaban1;

public class Karyawan {
    // Enkapsulasi: atribut dibuat private
    private String id;
    private String nama;
    private String posisi;
    private double gaji;

    // Constructor untuk menginstansiasi objek
    public Karyawan(String id, String nama, String posisi, double gaji) {
        this.id = id;
        this.nama = nama;
        this.posisi = posisi;
        this.gaji = gaji;
    }

    // Getter dan Setter untuk mengakses data
    public String getId() { return id; }
    public String getNama() { return nama; }

    public String getPosisi() { return posisi; }
    public void setPosisi(String posisi) { this.posisi = posisi; }

    public double getGaji() { return gaji; }
    public void setGaji(double gaji) { this.gaji = gaji; }
}