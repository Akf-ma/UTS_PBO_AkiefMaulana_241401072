package jawaban3;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        LotreBoard lotre = new LotreBoard();
        boolean isPlaying = true;

        System.out.println("Welcome to E-Lottery Gosok");
        lotre.displayBoard();

        while (isPlaying) {
            System.out.print("\nMasukkan tebakan anda (baris dan kolom): ");
            int row = scanner.nextInt();
            int col = scanner.nextInt();

            // Memasukkan tebakan
            isPlaying = lotre.guess(row, col);

            if (!isPlaying) {
                System.out.println("BOOM! Anda menemukan bom! Permainan berakhir.");
                lotre.displayBoard();
                break;
            }

            if (lotre.isGameOver()) {
                System.out.println("Selamat anda menang");
                lotre.displayBoard();
                break;
            }

            System.out.println("Kotak Aman");
            lotre.displayBoard();
        }
        scanner.close();
    }
}