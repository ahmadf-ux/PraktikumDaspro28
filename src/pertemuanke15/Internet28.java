package pertemuanke15;

import java.util.Scanner;

public class Internet28 {
        public static void main(String[] args) {
            Scanner fauzi = new Scanner(System.in);

            int[] hasilUji = new int[5];
            double rataRata;
            String status;
            int gagal = 0; 
            for (int i = 0; i < 5; i++) {
                System.out.print("Masukkan hasil uji ke-" + (i + 1) + ": ");
                hasilUji[i] = fauzi.nextInt();

                if (hasilUji[i] == 0) {
                    gagal ++;
                }
            }

            rataRata = hitungRata(hasilUji, gagal);
            status = tentukanStatus(rataRata);

            System.out.println("Rata-rata : " + rataRata);
            System.out.println("Status    : " + status);

            fauzi.close();
        }

        public static double hitungRata(int[] hasilUji, int gagal) {
            int total = 0;
            int berhasil;
            double jmlRata;

            for (int i = 0; i < hasilUji.length; i++) {
                if (hasilUji[i] != 0) {
                    total += hasilUji[i];
                }
            }

            berhasil = hasilUji.length - gagal;

            if (berhasil == 0) {
                jmlRata = 0;
            } else {
                jmlRata = (double) total / berhasil;
            }

            return jmlRata;
        }
        
        public static String tentukanStatus(double rataRata) {
            String status;

            if (rataRata >= 20) {
                status = "Layak";
            } else {
                status = "TIDAK LAYAK";
            }

            return status;
        }
    }
