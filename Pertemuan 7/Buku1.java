import java.util.Scanner;

public class Buku1 {
    String judul;
    String penulis;
    int tahunTerbit;

    public Buku1(String judul, String penulis, int tahunTerbit) {
        this.judul = judul;
        this.penulis = penulis;
        this.tahunTerbit = tahunTerbit;
    }

    public void tampilkanInfo() {
        System.out.println("=== Informasi Data Buku ===");
        System.out.println("Judul       : " + judul);
        System.out.println("Penulis     : " + penulis);
        System.out.println("Tahun Terbit: " + tahunTerbit);
    }

    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            System.out.print("Masukkan judul buku: ");
            String judul = scanner.nextLine();

            System.out.print("Masukkan nama penulis: ");
            String penulis = scanner.nextLine();

            System.out.print("Masukkan tahun terbit: ");
            int tahunTerbit = scanner.nextInt();

            Buku1 buku = new Buku1(judul, penulis, tahunTerbit);
            buku.tampilkanInfo();
        }
    }
}
