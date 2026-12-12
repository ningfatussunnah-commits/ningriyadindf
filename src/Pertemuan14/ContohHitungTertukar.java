package Pertemuan14;

public class ContohHitungTertukar {
    public static int hitungKurang (int a, int b) {
        int kurang = a - b;
        return kurang;
    }
    public static int hitungTertukar (int a, int b) {
        int kurang = b - a;
        return kurang;
    }
    public static void main(String[] args) {
        
        int hasil = hitungKurang(10, 3);
        int hasilTertukar = hitungTertukar(10, 3);
        System.out.println("Hasil: " + hasil);
        System.out.println("Hasil tertukar: " + hasilTertukar);
    }
}
