import java.util.Scanner;

public class MatriksNilai {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Input jumlah baris dan kolom
        System.out.print("Masukkan jumlah baris :  ");
        int baris = input.nextInt();

        System.out.print("Masukkan jumlah kolom :  ");
        int kolom = input.nextInt();

        // Deklarasi matriks
        int[][] matriks = new int[baris][kolom];

        // Input nilai matriks
        for (int i = 0; i < baris; i++) {
            for (int j = 0; j < kolom; j++) {
                System.out.print("Nilai Matriks[" + i + "][" + j + "] :  ");
                matriks[i][j] = input.nextInt();
            }
        }

        // Tampilkan hasil matriks
        System.out.println("Matriks = ");
        for (int i = 0; i < baris; i++) {
            for (int j = 0; j < kolom; j++) {
                System.out.print(matriks[i][j]);
                if (j < kolom - 1) System.out.print(" "); 
            }
            System.out.println(); 
        }

        input.close();
    }
}
    