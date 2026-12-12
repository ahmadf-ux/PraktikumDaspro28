package pertemuanke15;

import java.util.Scanner;

public class Pegawai28 {
    public static void main(String[] args) {
        int jmlKaryawan, totalJamKerja, jamTerbanyak, max, hariTertinggi;
        int totalJamHari[] = new int[5];
        String status;
        Scanner fauzi = new Scanner(System.in);

        System.out.print("Masukkan jumlah karyawan: ");
        jmlKaryawan = fauzi.nextInt();
        fauzi.nextLine();
        String [] namaKaryawan = new String[jmlKaryawan];
        int jamKerja [][] = new int[jmlKaryawan][5];

        for (int i = 0; i < jmlKaryawan; i++) {
            System.out.print("Masukkan nama karyawan ke-" + (i+1) + ": ");
            namaKaryawan[i] = fauzi.nextLine();

            totalJamKerja = 0;
            for (int j = 0; j < 5; j++) {
                do {
                    System.out.print("Masukkan jam kerja " + jamKerja[i][j] + " : ");
                    fauzi.nextInt();
                    if (jamKerja[i][j] < 0 || jamKerja[i][j] > 12) {
                        System.out.println("Jam tidak valid, ulangi!");
                    }
                } while (jamKerja[i][j] < 0 || jamKerja[i][j] > 12);
                totalJamKerja += jamKerja[i][j];
                totalJamHari[j] += jamKerja[i][j];
            }
            jamTerbanyak = cariJamTerbanyak(jamKerja[i]);
            status = tentukanStatusLembur(totalJamKerja);
            System.out.println("NAMA KARYAWAN: " + namaKaryawan[i]);
            System.out.println("TOTAL JAM KERJA: " + totalJamKerja);
            System.out.println("JAM KERJA TERBANYAK: " + jamTerbanyak);
            System.out.println("STATUS: " + status);
        }

        System.out.println("========== TOTAL JAM KERJA PER HARI ==========");
        max = totalJamHari[0];
        hariTertinggi = 0;

        for (int i = 0; i < 5; i++) {
            System.out.println("Hari ke-" + (i + 1) + ": " + totalJamHari[i] + " jam.");
            if (totalJamHari[i] > max) {
                max = totalJamHari[i];
                hariTertinggi = i;
            }
        }
        System.out.println("=============== HASIL TERTINGGI ===============");
        System.out.println("Hari dengan total jam kerja tertinggi: hari ke-" + (hariTertinggi + 1));
        System.out.println("Total jam kerja: " + max + " jam.");
    }

    public static int cariJamTerbanyak(int[] jamKerjaPegawai){
        int max = jamKerjaPegawai[0];
        for (int i = 1; i < jamKerjaPegawai.length; i++) {
           if ( jamKerjaPegawai[i] > max) {
            max = jamKerjaPegawai[i];
           }
        }
        return max;
    }

    public static String tentukanStatusLembur(int totalJamKerja) {
        String status = "";
        if (totalJamKerja > 40) {
            status = "LEMBUR";
        } else {
            status = "TIDAK LEMBUR";
        }
        return status;
    }
}
