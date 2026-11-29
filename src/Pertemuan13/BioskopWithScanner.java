package Pertemuan13;

import java.util.Scanner;

public class BioskopWithScanner {
    public static void main(String[] args) {
        Scanner fatus = new Scanner(System.in);
        int baris, kolom, menu;
        String nama, pilihan;
        String[][] penonton = new String[4][2];

        do {
            System.out.println("MENU BIOSKOP");
            System.out.println("1. Input Data Penonton");
            System.out.println("2. Tampilkan Daftar Penonton");
            System.out.println("3. Exit");
            System.out.print("Masukkan Menu (1-3): ");
            menu = fatus.nextInt();
            fatus.nextLine();

            switch (menu) {
                case 1:
                    while (true) {
                        System.out.println("Input Data Penonton");
                        System.out.print("Masukkan nama: ");
                        nama = fatus.nextLine();
                        System.out.print("Masukkan baris: ");
                        baris = fatus.nextInt();
                        System.out.print("Masukkan kolom: ");
                        kolom = fatus.nextInt();
                        fatus.nextLine();

                        if (baris < 1 || baris > 4 || kolom < 1 || kolom > 4) {
                            System.out.println("Nomor baris atau kolom tidak tersedia.");
                            continue;
                        }

                        if (penonton[baris - 1][kolom - 1] != null) {
                            System.out.println("Kursi sudah terisi! Pilih kursi lain.");
                            continue;
                        }

                        penonton[baris - 1][kolom - 1] = nama;
                        System.out.println("Data berhasil disimpan!");

                        System.out.print("Input penonton lainnya? (y/n): ");
                        pilihan = fatus.nextLine();
                        if (pilihan.equalsIgnoreCase("n")) {
                            break;
                        }
                    }
                    break;
                case 2:
                    System.out.println("Daftar Penonton");
                    for (int i = 0; i < penonton.length; i++) {
                        for (int j = 0; j < penonton[i].length; j++) {
                            if (penonton[i][j] == null) {
                                System.out.print("***\t");
                            } else {
                                System.out.print(penonton[i][j] + "\t");
                            }
                        }
                        System.out.println();
                    }
                    break;
                case 3:
                    System.out.println("Exit.");
                    break;
                default:
                    System.out.println("Input menu tidak valid.");
                    break;
            }
            System.out.println();
        } while (menu != 3);
        
        }
    }
