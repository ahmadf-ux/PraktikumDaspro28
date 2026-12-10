package pertemuanke14;

import java.util.Scanner;

public class HitungBalok28 {
    public static void main(String[] args) {
        Scanner fauzi = new Scanner(System.in);
        int p, l, t, L, vol;

        System.out.print("Masukkan panjang:");
        p = fauzi.nextInt();
        System.out.print("Masukkan lebar:");
        l = fauzi.nextInt();
        System.out.print("Masukkan tinggi:");
        t = fauzi.nextInt();

        L = hitungLuas(p, l);
        System.out.println("Luas persegi panjang adalah: " + L);
        vol = hitungVolume(p, l, t);
        System.out.println("Volume balok adalah: " + vol);

        fauzi.close();
    }
    static int hitungLuas(int panjang, int lebar){
        int luas = panjang * lebar;
        return  luas;
    }
    static int hitungVolume(int panjang, int lebar, int tinggi){
        int volume = panjang * lebar * tinggi;
        return volume;
    }
}
