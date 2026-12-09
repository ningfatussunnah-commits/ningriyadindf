package Pertemuan14;

import java.util.Scanner;

public class HitungBalok20 {
    public static void main(String[] args) {
        Scanner fatus = new Scanner(System.in);
        int p, l, t, L, vol;

        System.out.print("Masukkan Panjang: ");
        p = fatus.nextInt();

        System.out.print("Masukkan Lebar: ");
        l = fatus.nextInt();

        System.out.print("Masukkan Tinggi: ");
        t = fatus.nextInt();

        L = p * l;
        System.out.println("Luas Persegi Panjang adalah: " + L);
        vol = p * l * t;
        System.out.println("Volume Balok adalah: " + vol);
    }
}
