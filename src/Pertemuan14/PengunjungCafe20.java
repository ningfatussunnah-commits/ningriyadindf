package Pertemuan14;

public class PengunjungCafe20 {
    public static void daftarPengunjung(String... namaPengunjung) {
        System.out.println("Daftar nama pengunjung: ");
        for (String nama : namaPengunjung) {
            System.out.println("- " + nama);
        }
    }
    public static void main(String[] args) {
        String [] tamu = {"Ali", "Budi", "Citra"};
        daftarPengunjung(tamu);
    }
}
