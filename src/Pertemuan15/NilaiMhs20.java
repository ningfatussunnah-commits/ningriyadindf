package Pertemuan15;

import java.util.Scanner;

public class NilaiMhs20 {
    public static double hitungNa (double kuis, double uts, double uas, double rataTugas) {
        double na= (0.35 * kuis) + (0.15 * uts) + (0.3 * uas) + (0.2 * rataTugas);
        return na;
    }

    public static String tentukanStatus (double na) {
        String status= "";
        if (na > 50) {
            status = "LULUS";
        } else {
            status = "TIDAK LULUS";
        }
        return status;
    }

    public static void main(String[] args) {
        Scanner fatus = new Scanner(System.in);
        double kuis, uts, uas;
        double tugas[] = new double [5];
        double totalTugas=0, rataTugas, na;
        int jmlMhs= 0, jmlLulus= 0, jmlTidakLulus= 0;
        char tambah;
        String nama, status;

        do {
            System.out.print("Nama Mahasiswa: ");
            nama = fatus.nextLine();
            jmlMhs++;
        
            do {
                System.out.print("Nilai Kuis: ");
                kuis = fatus.nextDouble();

                if (kuis < 0 || kuis > 100) {
                    System.out.println("Nilai tidak valid!");
                }
            } while (kuis < 0 || kuis > 100);

            do {
                System.out.print("Nilai UTS: ");
                uts = fatus.nextDouble();

                if (uts < 0 || uts > 100) {
                    System.out.println("Nilai tidak valid!");
                }
            } while (uts < 0 || uts > 100);

            do {
                System.out.print("Nilai UAS: ");
                uas = fatus.nextDouble();

                if (uas < 0 || uas > 100) {
                    System.out.println("Nilai tidak valid!");
                }
            } while (uas < 0 || uas > 100);

            for (int i = 0; i < tugas.length; i++) {
                do {
                    System.out.print("Nilai Tugas ke-" +(i+1)+ ": ");
                    tugas[i] = fatus.nextDouble();

                    if (tugas[i] < 0 || tugas[i] > 100) {
                        System.out.println("Nilai tidak valid!");
                    }
                } while (tugas[i] < 0 || tugas[i] > 100);
                totalTugas+=tugas[i];
            }
            rataTugas = totalTugas / tugas.length;
            System.out.println("Rata-rata: " +rataTugas);
            
            totalTugas= 0;

            na = hitungNa (kuis,uts,uas,rataTugas);
            System.out.println("na: " + na);

            status = tentukanStatus (na);
            System.out.println("Status: " + status);
            if (na > 50) {
                jmlLulus++;
            } else {
                jmlTidakLulus++;
            }

            System.out.print("mau tambah mahasiswa (y/t)? ");
            tambah = fatus.next().charAt(0);
            fatus.nextLine();

        } while (tambah == 'y' || tambah == 'Y');

        System.out.println("Jumlah mahasiswa: " + jmlMhs);
        System.out.println("Jumlah Lulus: " + jmlLulus);
        System.out.println("jumlahTidakLulus: " +jmlTidakLulus);
        
    }
}
