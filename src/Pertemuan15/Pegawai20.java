package Pertemuan15;

import java.util.Scanner;

public class Pegawai20 {
    public static int cariJamTerbanyak(int[] jamKerja) {
        int maks = jamKerja[0];
        for (int i = 1; i < jamKerja.length; i++) {
            if (jamKerja[i] > maks) {
                maks = jamKerja[i];
            }
        }
        return maks;
    }   
    public static String tentukanStatusLembur(int tot) {
        String status = "";
        if (tot > 40) {
            status = "LEMBUR";
        } else {
            status = "TIDAK LEMBUR";
        }
        return status;
    }
    public static void main(String[] args) {
        Scanner fatus = new Scanner(System.in);
        int hari;
        int jmlPegawai, tot;
        int jamTerbanyak, hariTertimgi, maksTot;
        String status;

        System.out.print("Jumlah Pegawai: ");
        jmlPegawai = fatus.nextInt();
        fatus.nextLine();

        String nama[] = new String[jmlPegawai];
        int jamKerja[][] = new int[jmlPegawai][5];
        int totJamPerHari[] = new int[5];
        int totHari[] = new int[5];
        
        for (int i = 0; i < jmlPegawai; i++) {
            System.out.print("Nama pegawai: ");
            nama[i] = fatus.nextLine();
            tot= 0;
            for (int j = 0; j < 5; j++) {
                do {
                    System.out.print("Jam kerja hari ke-" + (j+1) + (": "));
                    jamKerja[i][j] = fatus.nextInt();
                    if (jamKerja[i][j] < 0 || jamKerja[i][j] > 12) {
                        System.out.println("Jam tidak valid, ulangi!");
                    }
                } while (jamKerja[i][j] < 0 || jamKerja[i][j] > 12);
                
                tot += jamKerja[i][j];
                totHari[j] += jamKerja[i][j]; 
            }
            fatus.nextLine();

            jamTerbanyak = cariJamTerbanyak(jamKerja[i]);
            System.out.println("JamTerbanyak: " +jamTerbanyak);
            status = tentukanStatusLembur(tot);
            System.out.println("Status: " +status);
        }

        maksTot = totHari[0]; 
        int hariTertinggi = 1;
        for (int i = 0; i < 5; i++) {
            System.out.println("Total hari ke-" + (i + 1) + ": " + totHari[i]);
            if (totHari[i] > maksTot) {
                maksTot = totHari[i];
                hariTertinggi = i + 1;
            }
        }
        System.out.println("Hari tertinggi: " + hariTertinggi);
        System.out.println("Maks total    : " + maksTot);
    }
}
