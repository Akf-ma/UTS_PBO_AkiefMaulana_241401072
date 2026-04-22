package jawaban2;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String lanjut = "y";
        int totalKendaraanFinal = 0;
        double totalPendapatanFinal = 0;

        System.out.println("Welcome to ParkingChan");

        while (lanjut.equalsIgnoreCase("y")) {
            System.out.print("Enter vehicle type (Motor/Mobil/Truk): ");
            String jenis = scanner.next();
            Kendaraan k = new Kendaraan(jenis);

            System.out.print("Enter Duration (Manual/Time): ");
            String tipeInput = scanner.next();

            if (tipeInput.equalsIgnoreCase("Manual")) {
                System.out.print("Enter Duration (in hour): ");
                int durasi = scanner.nextInt();
                k.hitungBiaya(durasi); // Memanggil method overloading ke-1
            } else if (tipeInput.equalsIgnoreCase("Time")) {
                System.out.print("Enter entry time: ");
                int masuk = scanner.nextInt();
                System.out.print("Enter exit time : ");
                int keluar = scanner.nextInt();
                k.hitungBiaya(masuk, keluar); // Memanggil method overloading ke-2
            }

            // Rekap Data
            System.out.println("---- PARKING SUMMARY ----");
            System.out.println("Vehicle Type : " + k.getJenisKendaraan());
            System.out.println("Parking Time : " + k.getDurasiParkir() + " hour(s)");
            System.out.println("Total Fee    : Rp" + k.getTotalBiaya());

            totalKendaraanFinal++;
            totalPendapatanFinal += k.getTotalBiaya();

            System.out.print("Add another vehicle? (y/n): ");
            lanjut = scanner.next();
        }

        // Final Report
        System.out.println("==== FINAL REPORT ====");
        System.out.println("Total Vehicle Final    : " + totalKendaraanFinal);
        System.out.println("Total Parking Fees Final : " + totalPendapatanFinal);
        System.out.println("Thank You.....");

        scanner.close();
    }
}