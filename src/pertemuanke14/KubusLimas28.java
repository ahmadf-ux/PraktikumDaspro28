package pertemuanke14;

import java.util.Scanner;

public class KubusLimas28 {
    public static void main(String[] args) {
        Scanner fauzi = new Scanner(System.in);
        boolean kelanjutan = false;
        do {
            System.out.println("=============== MENU PERHITUNGAN ===============");
            System.out.println("0. Mengakhiri program");
            System.out.println("1. Menghitung luas persegi");
            System.out.println("2. Menghitung volume kubus");
            System.out.println("3. Luas permukaan kubus");
            System.out.println("4. Volume limas persegi");
            System.out.println("================================================");
            System.out.print("Masukkan menu pilihan anda:");
            int menu = fauzi.nextInt();

            switch (menu) {
                case 0:
                    System.out.println("Program telah berakhir.");
                    kelanjutan = true;
                    break;
                case 1:
                    System.out.println("Masukkan panjang sisi dari persegi yang ingin anda hitung!");
                    System.out.print("Panjang sisi:");
                    int sisi = fauzi.nextInt();
                    System.out.println("Luas persegi: " + luasPersegi(sisi));
                    break;
                case 2:
                    System.out.println("Masukkan panjang sisi dari kubus yang ingin dihitung!");
                    System.out.print("Panjang sisi: ");
                    sisi = fauzi.nextInt(); 
                    System.out.println("Volume kubus: " + volumeKubus(sisi));
                    break;
                case 3:
                    System.out.print("Masukkan panjang sisi kubus: ");
                    sisi = fauzi.nextInt();
                    System.out.println("Luas permukaan kubus: " + luasPermukaanKubus(sisi));
                    break;
                case 4:
                    System.out.println("Masukkan panjang sisi alas limas yang ingin dihitung");
                    System.out.print("Panjang sisi alas limas: ");
                    sisi = fauzi.nextInt();
                    System.out.print("Masukkan tinggi limas: ");
                    int tinggi = fauzi.nextInt();
                    double volumeLimasPersegi = volumeLimasPersegi(sisi, tinggi);
                    System.out.println("Volume limas persegi: " + volumeLimasPersegi);
                    break;
            
                default:
                    System.out.println("Menu tidak tersedia! Silahkan memilih angka 0-4.");
                    break;
            }
        } while (!kelanjutan);
        fauzi.close();
    }

    public static int luasPersegi (int s){
        int luas = s * s;
        return luas;
    }

    public static int volumeKubus (int s){
        int volume = luasPersegi(s)* s;
        return volume;
    }

    public static int luasPermukaanKubus (int s){
        int luasPermukaanKubus = 6 * luasPersegi(s);
        return luasPermukaanKubus;
    }

    public static double volumeLimasPersegi (int s, int t) {
        double volumeLimasPersegi = (double)luasPersegi(s) * t / 3;
        return volumeLimasPersegi;
    }
    
}
