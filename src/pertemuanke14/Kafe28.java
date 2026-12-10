package pertemuanke14;
import java.util.Scanner;
public class Kafe28 {

    public static void menu(String namaPelanggan, boolean isMember) { //, int jamKunjung) {
        System.out.println("Selamat datang, " + namaPelanggan + "!");

        if (isMember) {
            System.out.println("Anda adalah member, dapatkan diskon 10% untuk setiap pembelian!");
        }
        
        System.out.println("===== MENU RESTO KAFE =====");
        System.out.println("1. Kopi Hitam - Rp 15,000");
        System.out.println("2. Cappucino - Rp 20,000");
        System.out.println("3. Latte - Rp 22,000");
        System.out.println("4. Teh Tarik - Rp 12,000");
        System.out.println("5. Roti Bakar - Rp 10,000");
        System.out.println("6. Mie Goreng - Rp 18,000");
        System.out.println("===========================");
        System.out.println("Silahkan pilih menu yang anda inginkan.");
    }

    public static void main(String[] args) {
        Scanner fauzi = new Scanner(System.in);
        
        System.out.print("Masukkan nama pelanggan: ");
        String nama = fauzi.nextLine();
        
        System.out.print("Apakah member (y/n)?: ");
        String statusMember = fauzi.nextLine();
        boolean isMember = statusMember.equalsIgnoreCase("y");
        menu(nama, isMember);
        
        System.out.print("Banyak jenis menu yang ingin anda pesan: ");
        int banyakMenu = fauzi.nextInt();

        int totalKeseluruhan = 0;
        for (int i = 0; i < banyakMenu; i++) {
            int pilihanMenu;
           do {
            System.out.print("\nMasukkan nomor menu ke-" +(i+1)+ " yang ingin anda pesan: ");
            pilihanMenu = fauzi.nextInt();
            if (pilihanMenu < 1 || pilihanMenu > 6) {
                System.out.println("Menu tidak tersedia!");
            }
           } while (pilihanMenu < 1 || pilihanMenu > 6);
            System.out.print("\nMasukkan jumlah item yang ingin dipesan: ");
            int banyakItem = fauzi.nextInt();

            int totalBayar = hitungTotalHarga28(pilihanMenu, banyakItem);
            System.out.println("Total harga untuk pesanan Anda: Rp" + totalBayar);  
            totalKeseluruhan+= totalBayar;
        }
        fauzi.nextLine();
        System.out.print("Masukkan kode promo: ");
        String kodePromo = fauzi.nextLine();

        int diskon = hitungDiskon(totalKeseluruhan, kodePromo, isMember);
        int totalAkhir = totalKeseluruhan - diskon;
        System.out.println("Total keseluruhan biaya: Rp" + totalKeseluruhan);
        System.out.println("Besar diskon: Rp" + diskon);
        System.out.println("Total yang harus dibayar: Rp" + totalAkhir);
        fauzi.close();
    }

    public static int hitungTotalHarga28( int pilihanMenu, int banyakItem){
        int[] hargaItems = {15000, 20000, 22000, 12000, 10000, 18000};

        int hargaTotal = hargaItems [pilihanMenu - 1] * banyakItem;
        return hargaTotal;
    }
    public static int  hitungDiskon (int totalKeseluruhan, String kodePromo, boolean isMember){
        int diskon = 0;

    if (kodePromo.equals("DISKON50")) {
        diskon += (totalKeseluruhan * 50) / 100;
    } else if (kodePromo.equals("DISKON30")) {
        diskon += (totalKeseluruhan * 30) / 100;
    } else {
        System.out.println("Kode promo invalid");
    }

    if (isMember) {
        diskon += (totalKeseluruhan * 10) / 100;
    }
        return diskon;
    }
}
