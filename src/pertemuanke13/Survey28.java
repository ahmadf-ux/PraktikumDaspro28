package pertemuanke13;

import java.util.Scanner;

public class Survey28 {

    public static void main(String[] args) {
        Scanner scn = new Scanner(System.in);

        int survey[][] = new int[10][6];
        double totalSemua = 0;

        for (int i = 0; i < survey.length; i++) {
            int totalBaris = 0;
            double rataBaris = 0;
            System.out.println("Responden ke-" + (i + 1));
            for (int j = 0; j < survey[i].length; j++) {
                do {
                    System.out.print("Masukkan penilaian anda untuk pertanyaan ke-" + (j + 1) + ": ");
                    survey[i][j] = scn.nextInt();
                    totalBaris += survey[i][j];
                    if (survey[i][j] >= 1 && survey[i][j] <= 5) {
                        break;
                    } else {
                        System.out.println("Nilai tidak valid, masukkan nilai yang valid dengan rentang 1-5!");
                    }
                } while (true);
            }
            rataBaris = (double) totalBaris / survey[i].length;
            totalSemua += rataBaris;
            System.out.println("Rata-rata nilai pertannyaan untuk responden ke-" + (i + 1) + ": " + rataBaris);
            System.out.println();
        }

        for (int j = 0; j < survey[0].length; j++) {
            double totalKolom = 0;
            for (int i = 0; i < survey.length; i++) {
                totalKolom += survey[i][j];
            }
            System.out.println("Rata-rata nilai untuk pertanyaan ke-" + (j + 1) + ": " + totalKolom / survey.length);
        }
        System.out.println();
        double rataSemua = totalSemua / survey.length;
        System.out.println("Rata-rata nilai untuk seluruh hasil penilaian dari 10 responden dan 6 pertannyaan: " + rataSemua);
    }
}
