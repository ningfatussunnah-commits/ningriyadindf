package Pertemuan14;

public class PengunjungCafe20 {
    public static void daftarPengunjung(String... namaPengunjung) {
        System.out.println("Daftar nama pengunjung: ");
        for (int i = 0; i < namaPengunjung.length; i++) {
            System.out.println("- " + namaPengunjung[i]);
        }
    }

    public static int hitungTotalBelanja(int... harga) {
        int total = 0;
        for (int h : harga) {
            total += h;
        }
        return total;
    }

    public static void main(String[] args) {
        daftarPengunjung("Ali", "Budi", "Citra");
        daftarPengunjung("Andi");
        daftarPengunjung("Doni", "Eti", "Fahmi" , "Galih");

        System.out.println("\nTotalBelanja:");
        System.out.println("- " + hitungTotalBelanja(15000));
        System.out.println("- " + hitungTotalBelanja(15000, 20000, 22000));
        System.out.println("- " + hitungTotalBelanja(15000, 20000, 22000, 12000, 10000));
    }
}