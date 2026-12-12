package pertemuanke14;

import java.util.Scanner;

public class RekapLaundry28 {

    static Scanner fauzi = new Scanner(System.in);

    public static void main(String[] args) {
        String layanan[] = {"Cuci Kering", "Cuci Strika", "Strika Saja", "Exprees"};
        int hargaPerKg[] = {6000, 8000, 5000, 12000};
        String hari[] = {"Senin", "Selasa", "Rabu", "Kamis", "Jumat", "Sabtu"};
        int dataCucian [][] =  inputData(layanan, hari);
        tampilanData(dataCucian, layanan, hari, hargaPerKg);
        for (int i = 0; i < dataCucian.length; i++) {
            System.out.println(layanan[i] + ": (kg)" + totalPerlayanan(dataCucian, i));
        }
        System.out.println();
        layananTertinggi(dataCucian, layanan);
        int indeksSibuk = hariTersibuk(dataCucian);
        System.out.println("Hari tersibuk: " + hari[indeksSibuk] + " (indeks ke-" + indeksSibuk);
        System.out.println();
        pendapatan(dataCucian, layanan, hargaPerKg);
    }

    public static int [][] inputData(String[] layanan, String[] hari) {
        int data[][] = new int[layanan.length][hari.length];
        for (int i = 0; i < data.length; i++) {
            System.out.println("Layanan " + layanan[i]);
            for (int j = 0; j < data[i].length; j++) {
                do {
                    System.out.print("Masukkan berat cucian untuk hari " + hari[j] + ":(kg) ");
                    data[i][j] = fauzi.nextInt();
                    if (data[i][j] < 0) {
                        System.out.println("Berat tidak valid silahkan input ulang!");
                    }
                } while (data[i][j] < 0);

            }
        }
        return data;
    }

    public static void tampilanData(int data[][], String[] layanan, String[] hari, int[] hargaPerKg){
        System.out.println("\n----------------------------------------------------------------------------------------------");
        System.out.printf("%15s | %-10s", "Layanan", "Harga/kg");
        for (int i = 0; i < hari.length; i++) {
            System.out.printf(" |%-9s", hari[i]);
        }
        System.out.println();
        System.out.println("-----------------------------------------------------------------------------------------------");
        for (int i = 0; i < data.length; i++) {
            System.out.printf("%-15s | Rp%-8d", layanan[i], hargaPerKg[i]);
            for (int j = 0; j < data[i].length; j++) {
                System.out.printf(" | %-8d", data[i][j]);
            }
            System.out.println();
        }
        System.out.println("----------------------------------------------------------------------------------------------");
    }

    public static int totalPerlayanan (int[][] data, int idxLayanan){
        int total = 0;
            for (int j = 0; j < data[idxLayanan].length; j++) {
                total += data[idxLayanan][j];
            }
        return total;
    }

    public static void layananTertinggi (int [][]data, String []layanan){
        int idxTertinggi = 0;
        int Terbanyak = totalPerlayanan(data, 0);

        for (int i = 1; i < layanan.length; i++) {
            int saatIni = totalPerlayanan(data, i);
            if (saatIni > Terbanyak) {
                Terbanyak = saatIni;
                idxTertinggi = i;
            }
        }
        System.out.println("Layanan dengan total berat tertinggi: " + layanan[idxTertinggi] + " (" + Terbanyak + "kg)");
    }

    public static int hariTersibuk (int [][] data){
        int idxTersibuk = 0;
        int tersibuk = -1;
        for (int j = 0; j < data[0].length; j++) {
            int total = 0;
            for (int i = 0; i < data.length; i++) {
                total += data[i][j];
            }
            if (total > tersibuk) {
                tersibuk = total;
                idxTersibuk = j;
            }
        }
        return idxTersibuk;
    }

    public static void pendapatan(int[][] data, String[] layanan, int[] hargaPerKg){
        int totalPendapatan = 0;
        System.out.println("========== PENDAPATAN PERLAYANAN ==========");
        for (int i = 0; i < layanan.length; i++) {
            int beratLayanan = totalPerlayanan(data, i);
            int pendapatanLayanan = beratLayanan * hargaPerKg[i];
            totalPendapatan += pendapatanLayanan;

            System.out.println(layanan[i] + ": Rp" + pendapatanLayanan);
        }
        System.out.println("Total pendapatan selama 6 hari: Rp" + totalPendapatan);
    }
}
