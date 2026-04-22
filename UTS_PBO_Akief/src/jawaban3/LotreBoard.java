package jawaban3;
import java.util.Random;

public class LotreBoard {
    private char[][] board = new char[4][5];
    private boolean[][] revealed = new boolean[4][5];
    private int[][] data = new int[4][5]; // 0 = aman, 1 = bom
    private int safeBoxesOpened = 0;

    public LotreBoard() {
        generateBoard();
    }

    public void generateBoard() {
        // Mengisi papan dengan status awal belum dibuka (*)
        for (int i = 0; i < 4; i++) {
            for (int j = 0; j < 5; j++) {
                board[i][j] = '*';
                revealed[i][j] = false;
                data[i][j] = 0; // Set semua aman dulu
            }
        }

        // Menempatkan 2 bom secara acak
        Random rand = new Random();
        int bombsPlaced = 0;
        while (bombsPlaced < 2) {
            int r = rand.nextInt(4); // Acak baris 0-3
            int c = rand.nextInt(5); // Acak kolom 0-4

            // Kalau di posisi itu belum ada bom, taruh bom
            if (data[r][c] == 0) {
                data[r][c] = 1;
                bombsPlaced++;
            }
        }
    }

    public void displayBoard() {
        for (int i = 0; i < 4; i++) {
            for (int j = 0; j < 5; j++) {
                System.out.print(board[i][j] + " ");
            }
            System.out.println();
        }
    }

    public boolean guess(int row, int col) {
        // Validasi input melebihi papan
        if (row < 0 || row >= 4 || col < 0 || col >= 5) {
            System.out.println("Tebakan diluar papan!");
            return true;
        }

        // Kalau kotak sudah pernah dibuka
        if (revealed[row][col]) {
            System.out.println("Kotak telah dibuka sebelumnya!");
            return true; // Game jalan terus
        }

        revealed[row][col] = true;

        if (data[row][col] == 1) {
            // Kena Bom
            board[row][col] = 'X';
            return false; // Return false tandanya Game Over
        } else {
            // Aman
            board[row][col] = 'O';
            safeBoxesOpened++;
            return true;
        }
    }

    public boolean isGameOver() {
        // Menang jika 18 kotak aman berhasil dibuka (total 20 - 2 bom)
        return safeBoxesOpened == 18;
    }
}