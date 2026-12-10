package pertemuanke14;

public class PengunjungCafe28 {
    static void daftarPengunjung(String... namaPengunjung) {
        System.out.println("Daftar Nama Pengunjung:");
        for (String namaPengunjung1 : namaPengunjung) {
            System.out.println("- " + namaPengunjung1);
        }
    }


    public static void main(String[] args) {
        String tamu [] = {"Ali", "Budi", "Citra"};
        daftarPengunjung(tamu);
        // daftarPengunjung("Doni", "Eti", "Fahmi", "Galih");
    }
}
