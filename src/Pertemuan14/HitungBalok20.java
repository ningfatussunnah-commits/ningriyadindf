package Pertemuan14;

import java.util.Scanner;

public class HitungBalok20 {
    public static int hitungLuas(int pjg, int lb){
        int Luas = pjg * lb;
        return Luas;
    }

    public static int hitungVolume(int tinggi, int a, int b){
        int Volume = hitungLuas(a, b) * tinggi;
        return Volume;
    }

    public static void main(String[] args) {
        Scanner fatus = new Scanner(System.in);
        int p, l, t, L, vol;

        System.out.print("Masukkan Panjang: ");
        p = fatus.nextInt();

        System.out.print("Masukkan Lebar: ");
        l = fatus.nextInt();

        System.out.print("Masukkan Tinggi: ");
        t = fatus.nextInt();

        L = hitungLuas(p, l);
        System.out.println("Luas Persegi Panjang adalah: " + L);

        vol = hitungVolume(t, p, l);
        System.out.println("Volume Balok adalah: " + vol);
    }
}
