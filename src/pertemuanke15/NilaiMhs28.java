package pertemuanke15;

import java.util.Scanner;

public class NilaiMhs28 {

    public static void main(String[] args) {
        double kuis, uts, uas;
        double[] tugas = new double[5];
        double totalTugas = 0, rataTugas, na;
        int i, jumlahMhs = 0, jumlahLulus = 0, jumlahTidakLulus = 0;
        char tambah;
        String nama, status;

        Scanner fauzi = new Scanner(System.in);

        do {
            System.out.print("Masukkan nama anda: ");
            nama = fauzi.nextLine();
            jumlahMhs++;
            do {
                System.out.print("Masukkan nilai kuis: ");
                kuis = fauzi.nextInt();

                if (kuis < 0 || kuis > 100) {
                    System.out.println("Nilai tidak valid.");
                }
            } while (kuis < 0 || kuis > 100);

            do {
                System.out.print("Masukkan nilai uts: ");
                uts = fauzi.nextInt();

                if (uts < 0 || uts > 100) {
                    System.out.println("Nilai tidak valid.");
                }
            } while (uts < 0 || uts > 100);

            do {
                System.out.print("Masukkan nilai uas: ");
                uas = fauzi.nextInt();

                if (uas < 0 || uas > 100) {
                    System.out.println("Nilai tidak valid.");
                }
            } while (uas < 0 || uas > 100);
            totalTugas = 0;
            for (int j = 0; j < tugas.length; j++) {
                System.out.println("==============================");
                do {
                    System.out.print("Masukkan nilai tugas ke-" + (j + 1) + ": ");
                    tugas[j] = fauzi.nextDouble();
                    if (tugas[j] < 0 || tugas[j] > 100) {
                        System.out.println("Nilai tidak valid.");
                    }
                } while (tugas[j] < 0 || tugas[j] > 100);
                totalTugas += tugas[j];
            }
            rataTugas = totalTugas / tugas.length;
            na = hitungNilaiAkhir(kuis, uts, uas, rataTugas);
            status = tentukanStatus(na);
            System.out.println("Nilai akhir dari "+ nama + " : "+ hitungNilaiAkhir(kuis, uts, uas, rataTugas));
            System.out.println("Rata-rata nilai tugas dari "+ nama + " : "+ rataTugas);
            System.out.println("Status dari " + nama + status);
            if (status.equalsIgnoreCase("lulus")) {
                jumlahLulus++;
            } else {
                jumlahTidakLulus++;
            }
            System.out.print("Tambah mahasiswa? (y/t)");
            tambah = fauzi.next().charAt(0);
            fauzi.nextLine();
        } while (tambah == 'y' || tambah == 'Y');

        System.out.println("======================== REKAP ========================");
        System.out.println("Jumlah mahasiswa: " + jumlahMhs);
        System.out.println("JUmlah mahasiswa lulus: " + jumlahLulus);
        System.out.println("Jumlah mahasiswa tidak lulus: " + jumlahTidakLulus);
    }

    static double hitungNilaiAkhir(double kuis, double uts, double uas, double rataTugas) {
        double na = 0.0;
        na = 0.35 * kuis + 0.15 * uts + 0.3 * uas + 0.2 * rataTugas;
        return na;
    }

    static String tentukanStatus(double na) {
        String status = "";
        if (na > 50) {
            status = "LULUS";
            
        } else {
            status = "TIDAK LULUS";
        }
        return status;
    }
}
