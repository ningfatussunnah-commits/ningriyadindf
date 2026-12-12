package Pertemuan14;
import java.util.Scanner;
public class BankSampah20 {
    public static double[] inputSetoran(int n) {
        Scanner fatus = new Scanner(System.in);
        double[] setoran = new double[n];
        for (int i = 0; i < n; i++) {
            System.out.print("Berat setoran nasabah ke-" + (i + 1) + " (kg): ");
            setoran[i] = fatus.nextDouble();
        }
        return setoran;
    }
    public static void tampilSetoran(double[] setoran) {
        for (int i = 0; i < setoran.length; i++) {
            System.out.println("Nasabah ke-" + (i + 1) + " : " + setoran[i] + " kg");
        }
    }
    public static double totalSetoran(double[] setoran) {
        double total = 0;
        for (int i = 0; i < setoran.length; i++) {
            total += setoran[i];
        }
        return total;
    }
    public static double hitungSaldo(double berat, double hargaPerKg) {
        double saldo = berat * hargaPerKg;
        return saldo;
    }
    public static int nasabahTerbanyak(double[] setoran) {
        int terbanyak = 0;
        for (int i = 1; i < setoran.length; i++) {
            if (setoran[i] > setoran[terbanyak]) {
                terbanyak = i;
            }
        }
        return terbanyak;
    }

    public static void main(String[] args) {
        Scanner fatus = new Scanner(System.in);
        int n, indeks;
        double hargaPerKg = 3000, total, saldo;
        double setoran[];

        System.out.print("Masukkan jumlah nasabah: ");
        n = fatus.nextInt();

        setoran = inputSetoran(n);
        System.out.println("\nData setoran:");
        tampilSetoran(setoran);

        total = totalSetoran(setoran);
        System.out.println("\nTotal setoran: " + total + " kg");

        System.out.println("\nSaldo setiap nasabah:");
        for (int i = 0; i < setoran.length; i++) {
            saldo = hitungSaldo(setoran[i], hargaPerKg);
            System.out.println("Nasabah ke-" + (i + 1) + " : Rp" + saldo);
        }

        indeks = nasabahTerbanyak(setoran);
        System.out.println("\nNasabah dengan setoran terbanyak: nasabah ke-" + (indeks + 1) + ", " + setoran[indeks] + " kg");
    }
}
