package Pertemuan14;
import java.util.Scanner;
public class RekapLaundry20 {
    public static void inputData(String[] layanan, String[] hari, int[][] data) {
        Scanner sc = new Scanner(System.in);
        for (int i = 0; i < layanan.length; i++) {
            for (int j = 0; j < hari.length; j++) {
                System.out.print("Berat " + layanan[i] + " hari " + hari[j] + " (kg): ");
                data[i][j] = sc.nextInt();
            }
        }
    }
    public static void tampilTabel(String[] layanan, int[] harga, String[] hari, int[][] data) {
        System.out.print("Layanan\t\tHarga/kg\t");
        for (int j = 0; j < hari.length; j++) {
            System.out.print(hari[j] + "\t");
        }
        System.out.println();
        for (int i = 0; i < layanan.length; i++) {
            System.out.print(layanan[i] + "\t");
            if (layanan[i].length() < 8) {
                System.out.print("\t"); 
            }
            System.out.print("Rp" + harga[i] + "\t        ");
            for (int j = 0; j < hari.length; j++) {
                System.out.print(data[i][j] + "\t\t");
            }
            System.out.println();
        }
    }
    public static int totalPerLayanan(int[][] data, int idxLayanan) {
        int total = 0;
        for (int j = 0; j < data[idxLayanan].length; j++) {
            total = total + data[idxLayanan][j];
        }
        return total;
    }
    public static void tampilLayananTertinggi(String[] layanan, int[][] data) {
        int idxTertinggi = 0;
        for (int i = 1; i < layanan.length; i++) {
            if (totalPerLayanan(data, i) > totalPerLayanan(data, idxTertinggi)) {
                idxTertinggi = i;
            }
        }
        System.out.println("Layanan dengan total cucian tertinggi: " + layanan[idxTertinggi]
                + " (" + totalPerLayanan(data, idxTertinggi) + " kg)");
    }
    public static int hariTersibuk(int[][] data) {
        int idxTersibuk = 0;
        int totalTerbesar = 0;
        for (int j = 0; j < data[0].length; j++) {
            int totalHari = 0;
            for (int i = 0; i < data.length; i++) {
                totalHari = totalHari + data[i][j];
            }
            if (totalHari > totalTerbesar) {
                totalTerbesar = totalHari;
                idxTersibuk = j;
            }
        }
        return idxTersibuk;
    }
    public static void hitungPendapatan(String[] layanan, int[] harga, int[][] data) {
        int totalPendapatan = 0;
        for (int i = 0; i < layanan.length; i++) {
            int pendapatan = totalPerLayanan(data, i) * harga[i];
            System.out.println("Pendapatan " + layanan[i] + " : Rp" + pendapatan);
            totalPendapatan = totalPendapatan + pendapatan;
        }
        System.out.println("Total pendapatan 6 hari : Rp" + totalPendapatan);
        System.out.println("Total pendapatan " + data[0].length + " hari : Rp" + totalPendapatan);
    }
    public static void inputLayanan(String[] layanan, int[] harga) {
        Scanner sc = new Scanner(System.in);
        for (int i = 0; i < layanan.length; i++) {
            System.out.print("Nama layanan ke-" + (i + 1) + " : ");
            layanan[i] = sc.nextLine();
            System.out.print("Harga per kg " + layanan[i] + " : ");
            harga[i] = sc.nextInt();
            sc.nextLine();
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.print("Jumlah layanan : ");
        int jumlahLayanan = sc.nextInt();
        System.out.print("Jumlah hari    : ");
        int jumlahHari = sc.nextInt();
        sc.nextLine();

        String[] layanan = new String[jumlahLayanan];
        int[] harga = new int[jumlahLayanan];
        String[] hari = new String[jumlahHari];
        int[][] data = new int[jumlahLayanan][jumlahHari];

        for (int j = 0; j < jumlahHari; j++) {
            hari[j] = "Hari ke-" + (j + 1);
        }
        inputLayanan(layanan, harga);
        inputData(layanan, hari, data);

        System.out.println("\n=== Rekap Berat Cucian (kg) ===");
        tampilTabel(layanan, harga, hari, data);

        System.out.println("\n=== Total Berat per Layanan ===");
        for (int i = 0; i < layanan.length; i++) {
            System.out.println(layanan[i] + " : " + totalPerLayanan(data, i) + " kg");
        }

        System.out.println();
        tampilLayananTertinggi(layanan, data);

        int idxHari = hariTersibuk(data);
        System.out.println("Hari tersibuk : " + hari[idxHari]);

        System.out.println("\n=== Pendapatan ===");
        hitungPendapatan(layanan, harga, data);
    }
}
