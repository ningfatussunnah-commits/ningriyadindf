package Pertemuan14;
import java.util.Scanner;
public class KubusLimas20 {
    public static int luasPersegi(int s) {
        int Luas = s * s;
        return Luas;
    }
    public static int volumeKubus(int s) {
        int VolumeKubus = s * s * s;
        return VolumeKubus;
    }
    public static int luasPermukaanKubus(int s) {
        int Permukaan = 6 * luasPersegi(s);
        return Permukaan;
    }
    public static double volumeLimasPersegi(int s, int t) {
        double VolumeLimas = luasPersegi(s) * t / 3.0;
        return VolumeLimas;
    }

    public static void main(String[] args) {
        Scanner fatus = new Scanner(System.in);
        int pilihanMenu, s, t; 
        int luas, volKubus, luasPermukaan;
        double volLimas;

        do {
            System.out.println("\n===== MENU PERHITUNGAN =====");
            System.out.println("1. Luas persegi");
            System.out.println("2. Volume kubus");
            System.out.println("3. Luas permukaan kubus");
            System.out.println("4. Volume limas persegi");
            System.out.println("0. Berhenti");
            System.out.print("Pilih menu: ");
            pilihanMenu = fatus.nextInt();

            switch (pilihanMenu) {
                case 1: {
                    System.out.print("Masukkan sisi: ");
                    s = fatus.nextInt();
                    luas = luasPersegi(s);
                    System.out.println("Luas persegi = " + luas);
                    break;
                }
                case 2: {
                    System.out.print("Masukkan sisi: ");
                    s = fatus.nextInt();
                    volKubus = volumeKubus(s);
                    System.out.println("Volume kubus = " + volKubus);
                    break;
                }
                case 3: {
                    System.out.print("Masukkan sisi: ");
                    s = fatus.nextInt();
                    luasPermukaan = luasPermukaanKubus(s);
                    System.out.println("Luas permukaan kubus = " + luasPermukaan);
                    break;
                }
                case 4: {
                    System.out.print("Masukkan sisi alas: ");
                    s = fatus.nextInt();
                    System.out.print("Masukkan tinggi: ");
                    t = fatus.nextInt();
                    volLimas = volumeLimasPersegi(s, t);
                    System.out.println("Volume limas persegi = " + volLimas);
                    break;
                }
                case 0:
                    System.out.println("Selesai.");
                    break;
                default:
                    System.out.println("Pilihan tidak valid");
            }
        } while (pilihanMenu != 0);
    }
}
