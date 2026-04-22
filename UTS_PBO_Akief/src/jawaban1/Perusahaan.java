package jawaban1;
import java.util.ArrayList;

public class Perusahaan {
    // Menyimpan daftar karyawan
    private ArrayList<Karyawan> daftarKaryawan = new ArrayList<>();

    // Menambahkan karyawan baru
    public void tambahKaryawan(Karyawan karyawanBaru) {
        // Validasi ID tidak boleh duplikat
        for (Karyawan k : daftarKaryawan) {
            if (k.getId().equals(karyawanBaru.getId())) {
                System.out.println("Error: ID Karyawan sudah terdaftar!");
                return;
            }
        }
        // Validasi gaji tidak boleh negatif
        if (karyawanBaru.getGaji() < 0) {
            System.out.println("Error: Gaji tidak boleh negatif!");
            return;
        }

        daftarKaryawan.add(karyawanBaru);
        System.out.println("Karyawan berhasil ditambahkan.");
    }

    // Menghapus karyawan berdasarkan ID
    public void hapusKaryawan(String id) {
        for (int i = 0; i < daftarKaryawan.size(); i++) {
            if (daftarKaryawan.get(i).getId().equals(id)) {
                daftarKaryawan.remove(i);
                System.out.println("Karyawan berhasil dihapus.");
                return;
            }
        }
        System.out.println("Karyawan dengan ID tersebut tidak ditemukan.");
    }

    // Mengubah posisi berdasarkan ID
    public void ubahPosisi(String id, String posisiBaru) {
        for (Karyawan k : daftarKaryawan) {
            if (k.getId().equals(id)) {
                k.setPosisi(posisiBaru);
                System.out.println("Posisi berhasil diubah.");
                return;
            }
        }
        System.out.println("Karyawan dengan ID tersebut tidak ditemukan.");
    }

    // Mengubah gaji berdasarkan ID
    public void ubahGaji(String id, double gajiBaru) {
        if (gajiBaru < 0) {
            System.out.println("Error: Gaji tidak boleh negatif!");
            return;
        }
        for (Karyawan k : daftarKaryawan) {
            if (k.getId().equals(id)) {
                k.setGaji(gajiBaru);
                System.out.println("Gaji berhasil diubah.");
                return;
            }
        }
        System.out.println("Karyawan dengan ID tersebut tidak ditemukan.");
    }

    // Menampilkan semua data
    public void tampilkanSemua() {
        if (daftarKaryawan.isEmpty()) {
            System.out.println("Belum ada data karyawan.");
            return;
        }
        for (Karyawan k : daftarKaryawan) {
            System.out.println("ID: " + k.getId() + ", Nama: " + k.getNama() +
                    ", Posisi: " + k.getPosisi() + ", Gaji: Rp" + k.getGaji());
        }
    }
}