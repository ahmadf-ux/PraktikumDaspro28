package pertemuanke14;

import java.util.Scanner;

public class RekapLaundry28 {

    static Scanner fauzi = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.print("Masukkan jumlah layanan: ");
        int jmlLayanan = fauzi.nextInt();
        System.out.print("Masukkan jumlah hari: ");
        int jmlHari = fauzi.nextInt();
        fauzi.nextLine();

        String layanan[] = new String[jmlLayanan];
        int hargaPerKg[] = new int[jmlLayanan];
        for (int i = 0; i < layanan.length; i++) {
            System.out.print("Masukkan nama layanan: ");
            layanan[i] = fauzi.nextLine();
            System.out.print("Masukkan harga per kg: ");
            hargaPerKg[i] = fauzi.nextInt();
            fauzi.nextLine();
        }

        String hari[] = new String[jmlHari];
        for (int i = 0; i < hari.length; i++) {
            hari[i] = "Hari ke-" + (i + 1);
        }

        int dataCucian[][] = inputData(layanan, hari);
        tampilanData(dataCucian, layanan, hari, hargaPerKg);
        for (int i = 0; i < dataCucian.length; i++) {
            System.out.println(layanan[i] + ": " + totalPerLayanan(dataCucian, i) + "(kg)");
        }
        System.out.println();
        layananTertinggi(dataCucian, layanan);
        int indeksSibuk = hariTersibuk(dataCucian);
        System.out.println("Hari tersibuk: " + hari[indeksSibuk] + " (indeks ke-" + indeksSibuk + ")");
        System.out.println();
        pendapatan(dataCucian, layanan, hargaPerKg);
        fauzi.close();
    }

    public static int[][] inputData(String[] layanan, String[] hari) {
        int data[][] = new int[layanan.length][hari.length];
        for (int i = 0; i < data.length; i++) {
            System.out.println("Layanan " + layanan[i]);
            for (int j = 0; j < data[i].length; j++) {
                do {
                    System.out.print("Masukkan berat cucian untuk " + hari[j] + ":(kg) ");
                    data[i][j] = fauzi.nextInt();
                    if (data[i][j] < 0) {
                        System.out.println("Berat tidak valid silahkan input ulang!");
                    }
                } while (data[i][j] < 0);

            }
        }
        return data;
    }

    public static void tampilanData(int data[][], String[] layanan, String[] hari, int[] hargaPerKg) {
        System.out.println("\n----------------------------------------------------------------------------------------------");
        System.out.printf("%-15s | %-10s", "Layanan", "Harga/kg");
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

    public static int totalPerLayanan(int[][] data, int idxLayanan) {
        int total = 0;
        for (int j = 0; j < data[idxLayanan].length; j++) {
            total += data[idxLayanan][j];
        }
        return total;
    }

    public static void layananTertinggi(int[][] data, String[] layanan) {
        int idxTertinggi = 0;
        int Terbanyak = totalPerLayanan(data, 0);

        for (int i = 1; i < layanan.length; i++) {
            int saatIni = totalPerLayanan(data, i);
            if (saatIni > Terbanyak) {
                Terbanyak = saatIni;
                idxTertinggi = i;
            }
        }
        System.out.println("Layanan dengan total berat tertinggi: " + layanan[idxTertinggi] + " (" + Terbanyak + "kg)");
    }

    public static int hariTersibuk(int[][] data) {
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

    public static void pendapatan(int[][] data, String[] layanan, int[] hargaPerKg) {
        int totalPendapatan = 0;
        System.out.println("========== PENDAPATAN PERLAYANAN ==========");
        for (int i = 0; i < layanan.length; i++) {
            int beratLayanan = totalPerLayanan(data, i);
            int pendapatanLayanan = beratLayanan * hargaPerKg[i];
            totalPendapatan += pendapatanLayanan;

            System.out.println(layanan[i] + ": Rp" + pendapatanLayanan);
        }
        System.out.println("Total pendapatan selama " + (data[0].length) + " hari: Rp" + totalPendapatan);
    }
}
