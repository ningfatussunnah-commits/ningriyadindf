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
    public static int hitungPermukaan(int p, int l, int t){
        int LuasPermukaan = 2 * (hitungLuas(p, l) + hitungLuas(p, t) + (hitungLuas(l, t)));
        return LuasPermukaan;
    }
    public static void main(String[] args) {
        Scanner fatus = new Scanner(System.in);
        int p, l, t, L, vol, permukaan;
        
        for (int i = 0; i < 3; i++) {
            System.out.println("\nBalok ke-" + (i+1));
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
            permukaan = hitungPermukaan(p, l, t);
            System.out.println("Luas Permukaan Balok adalah: " + permukaan);
        }

    }
}
