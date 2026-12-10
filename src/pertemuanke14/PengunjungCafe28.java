package pertemuanke14;

public class PengunjungCafe28 {
    static void daftarPengunjung(int nomorMeja, String... namaPengunjung) {
        System.out.println("Daftar Nama Pengunjung:");
        int i = 1 ;
        for (String namaPengunjung1 : namaPengunjung) {
            System.out.println(i + "- " + namaPengunjung1);
            i++;
        }
    }

    public static void main(String[] args) {
        String tamu [] = {"Ali", "Budi", "Citra"};
        daftarPengunjung(1,tamu);
        // daftarPengunjung("Doni", "Eti", "Fahmi", "Galih");
        int total1 = hitungTotalBelanja(90000);
        System.out.println("Total belanja untuk pengunjung ke1:" + total1);
        int total2 = hitungTotalBelanja(78000, 100000,200000);
        System.out.println("Total belanja untuk pengujung ke2:" + total2);
        int total3 = hitungTotalBelanja(56000, 55000, 99000, 54000, 88000);
        System.out.println("Total belanja untuk pengunjung ke3:" + total3);
    }

    static int hitungTotalBelanja(int...harga) {
        int total = 0;
        for (int i : harga) {
            total += i;
        }
        return total;
    }
}
