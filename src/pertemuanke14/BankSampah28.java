package pertemuanke14;

import java.util.Scanner;

public class BankSampah28 {
    static Scanner fauzi = new Scanner(System.in);

    public static double[] inputSetoran (int n){
        double setoran[] = new double[n];
        for (int i = 0; i < setoran.length; i++) {
            System.out.print("Masukkan berat setoran nasabah ke-" + (i + 1) + " (kg): ");
            setoran[i] = fauzi.nextDouble();
        }
        return setoran;
    }

    public static void tampilSetoran (double [] setoran){
        System.out.println("============= DATA SETORAN SAMPAH =============");
        for (int i = 0; i < setoran.length; i++) {
            System.out.println("Setoran dari nasabah ke-" + (i + 1) + ": " + setoran[i] + "kg");
        }
        System.out.println("===============================================");
    }

     public static double totalSetoran (double [] setoran){
        double ttlSetoran = 0.0;
        for (int i = 0; i < setoran.length; i++) {
            ttlSetoran += setoran[i];
        }
        return ttlSetoran;
     }

     public static double hitungSaldo (double berat, double hargaPerKg){
        double saldo = berat * hargaPerKg;
        return saldo;
     }

    public static int nasabahTerbanyak (double setoran[]){
        int idxTerbesar = 0;
        double terbanyak = setoran[0];
        for (int i = 1; i < setoran.length; i++) {
            if (terbanyak < setoran[i]) {
                terbanyak = setoran[i];
                idxTerbesar = i;
            }
        }
        return idxTerbesar;
    }
    public static void main(String[] args) {
        System.out.print("Masukkan jumlah nasabah: ");
        int nasabah = fauzi.nextInt();

        double data[] = inputSetoran(nasabah);
        System.out.println();
        tampilSetoran(data);
        System.out.println("Total setoran dari seluruh nasabah: " + totalSetoran(data));
        System.out.println();
        System.out.println("========== SALDO NASABAH ==========");
        double hargaPerKg = 3000;
        for (int i = 0; i < data.length; i++) {
            System.out.println("Saldo untuk nasabah ke-" + (i+1) + ": " + hitungSaldo(data[i], hargaPerKg));
        }
        System.out.println("===================================");
        int idx = nasabahTerbanyak(data);
        System.out.println("Nasabah dengan setoran terbanyak adalah nasabah ke-" + (idx + 1) + " Dengan berat " + data[idx] + " kg");
        fauzi.close();
    }
}
