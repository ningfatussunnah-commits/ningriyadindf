package Pertemuan14;

import java.util.Scanner;

public class Kafe20 {
    public static void Menu(String namaPelanggan, boolean isMember, int jamKunjung) {
        System.out.println("Selamat Datang, " + namaPelanggan + "!");

        if (isMember) {
            System.out.println("Anda adalah member, dapatkan diskon 10% untuk setiap pembelian!");
        }

        if (jamKunjung >= 14 || jamKunjung <= 16) {
            System.out.println("Happy Hour! Diskon 20% untuk semua minuman.");
        }

        System.out.println("===== MENU RESTO KAFE =====");
        System.out.println("1. Kopi Hitam - Rp 15,000");
        System.out.println("2. Cappucino - Rp 20,000");
        System.out.println("3. Latte - Rp 22,000");
        System.out.println("4. Teh Tarik - Rp 12,000");
        System.out.println("5. Roti Bakar - Rp 10,000");
        System.out.println("6. Mie Goreng - Rp 18,000");
        System.out.println("==========================");
        System.out.println("Silahkan pilih menu yang Anda inginkan.");
    }

    public static int hitungTotalHarga20(int pilihanMenu, int banyakItem) {
        int[] hargaItems = {15000, 20000, 22000, 12000, 10000, 18000};

        int hargaTotal = hargaItems[pilihanMenu-1] * banyakItem;
        return hargaTotal;
    }

    public static int hitungDiskon (int total, String kodePromo, boolean isMember) {
        int persen = 0;

        if (kodePromo.equals("DISKON50")) {
            persen = 50;
        } else if (kodePromo.equals("DISKON30")) {
            persen = 30;
        } else {
            System.out.println("Kode promo invalid!");
        }

        if (isMember) {
            persen += 10;
        }

        return total * persen / 100;
    }

    public static void main(String[] args) {
        Scanner fatus = new Scanner(System.in);

        System.out.print("Nama Pelanggan: ");
        String nama = fatus.nextLine();
        System.out.print("Status Member (y/n): ");
        boolean isMember = fatus.nextLine().equalsIgnoreCase("y");
        System.out.print("Jam Kunjung: ");
        int jamKunjung = fatus.nextInt();

        Menu (nama, isMember, jamKunjung);

        int totalBayar = 0;
        boolean lanjut = true;

        while (lanjut) {
            System.out.print("\nMasukkan nomor menu yang ingin anda pesan: ");
            int pilihanMenu = fatus.nextInt();

            if (pilihanMenu < 1 || pilihanMenu > 6) {
                System.out.println("Menu tidak tersedia!");
            } else {
                System.out.print("Masukkan jumlah item yang ingin dipesan: ");
                int banyakItems = fatus.nextInt();
                totalBayar += hitungTotalHarga20(pilihanMenu, banyakItems);
            }
            
            
            System.out.print("Pesan menu lain? (y/n): ");
            lanjut = fatus.next().equalsIgnoreCase("y");
        }

        System.out.print("\nMasukkan kode promo: ");
        String kodePromo = fatus.next();

        int diskon = hitungDiskon (totalBayar, kodePromo, isMember);

        System.out.println("\nTotal harga : Rp. " + totalBayar);
        System.out.println("Diskon      : Rp. "+ diskon);
        System.out.println("Total bayar : Rp. " + (totalBayar - diskon));

    }
}
