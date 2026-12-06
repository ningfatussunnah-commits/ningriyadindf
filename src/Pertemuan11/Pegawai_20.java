package Pertemuan11;

import java.util.Scanner;

public class Pegawai_20 {
    public static void main(String[] args){
        Scanner fatus = new Scanner(System.in);
        String namaPegawai;
        int jamKerja;
        int jmlHari= 5;
        int jmlPegawai;
        int jmlLembur;
        int jmlTidakLembur;
        int maksJamKerja= -1;

        System.out.println("Masukkan Nama Pegawai: ");
        namaPegawai = fatus.nextLine();

        for (int i = 1 ; i <= jmlHari ; i++ ) {
                System.out.print("Jam Kerja hari ke- " +i+ ": ");
            jamKerja = fatus.nextInt();
            if (jamKerja >= 0 || jamKerja <=12) {
                System.out.println("Jam tidak valid. ulangi!")
            }
        }

        while 
         
        System.out.print("Tambah Pegawai? (y/t): ");
        }

    }
}