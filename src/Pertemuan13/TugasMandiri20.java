package Pertemuan13;

import java.util.Scanner;

public class TugasMandiri20 {
    public static void main(String[] args) {
        Scanner fatus = new Scanner(System.in);

        int jmlResponden = 10;
        int jmlPertanyaan = 6;
        int[][] survei = new int[jmlResponden][jmlPertanyaan];

        System.out.println("DATA HASIL SURVEI (Jawaban 1 sampai 5)");
        for (int i = 0; i < jmlResponden; i++) {
            System.out.println("Responden ke-" + (i + 1) + ": ");
            for (int j = 0; j < jmlPertanyaan; j++) {
                System.out.print("Jawaban pertanyaan ke-" + (j + 1) + ": ");
                survei[i][j] = fatus.nextInt();
            }
            System.out.println();
        }

        System.out.println("RATA-RATA SETIAP RESPONDEN");
        for (int i = 0; i < jmlResponden; i++) {
            double totPerResponden = 0;
            for (int j = 0; j < jmlPertanyaan; j++) {
                totPerResponden += survei[i][j];
            }
            double rataResponden = totPerResponden / jmlPertanyaan;
            System.out.println("Rata-rata Responden ke-" + (i + 1) + ": " + rataResponden);
        }
        System.out.println();

        System.out.println("RATA-RATA SETIAP PERTANYAAN");
        for (int i = 0; i < jmlPertanyaan; i++) {
            double totPerPertanyaan = 0;
            for (int j = 0; j < jmlResponden; j++) {
                totPerPertanyaan += survei[j][i];
            }
            double rataPertanyaan = totPerPertanyaan / jmlResponden;
            System.out.println("Rata-rata Pertanyaan ke-" + (i+1) + ": " + rataPertanyaan);
        }
        System.out.println();

        System.out.println("RATA-RATA KESELURUHAN");
        double totKeseluruhan = 0;
        for (int i = 0; i < jmlResponden; i++) {
            for (int j = 0; j < jmlPertanyaan; j++) {
                totKeseluruhan += survei[i][j];
            }
        }
        double rataKeseluruhan = totKeseluruhan / (jmlResponden * jmlPertanyaan);
        System.out.println("Rata-rata Keseluruhan: " + rataKeseluruhan);
        System.out.println();
    }
}
