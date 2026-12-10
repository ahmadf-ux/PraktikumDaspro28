package pertemuanke14;

import java.util.Scanner;

public class HitungBalok28 {
    public static void main(String[] args) {
        Scanner fauzi = new Scanner(System.in);
        int p, l, t, L, vol;

       for (int i = 0; i < 3; i++) {
            System.out.println("================ BALOK KE-" + (i + 1) + " ================");
            System.out.print("Masukkan panjang:");
            p = fauzi.nextInt();
            System.out.print("Masukkan lebar:");
            l = fauzi.nextInt();
            System.out.print("Masukkan tinggi:");
            t = fauzi.nextInt();

            L = hitungLuas(p, l);
            System.out.println("Luas persegi panjang ke-" + (i+1) + " adalah: " + L);
            vol = hitungVolume(p, l, t);
            System.out.println("Volume balok adalah ke-" + (i+1) + ": "+ vol);
            int luasPermukaan = hitungLuasPermukaanBalok(t, p, l);
            System.out.println("Luas permukaan balok ke-" + (i + 1) + ": " + luasPermukaan);
       }

        fauzi.close();
    }
    static int hitungLuas(int panjang, int lebar){
        int luas = panjang * lebar;
        return  luas;
    }
    static int hitungVolume(int tinggi, int a, int b){
        int volume = hitungLuas(a, b) * tinggi;
        return volume;
    }
    static int hitungLuasPermukaanBalok(int p, int l, int t){
        int luasPermukaan = 2 * (hitungLuas(p, l) + hitungLuas(p, t) + hitungLuas(l, t));
        return luasPermukaan; 
    }
}
