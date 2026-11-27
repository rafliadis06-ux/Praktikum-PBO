import java.util.Scanner;

public class CallFrameSimpleVariables {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            System.out.print("Masukkan judul buku: ");
            String judul = scanner.nextLine();

            System.out.print("Masukkan nama penulis: ");
            String penulis = scanner.nextLine();

            System.out.print("Masukkan tahun terbit buku: ");
            int tahunTerbit = scanner.nextInt();

            Buku1 buku = new Buku1(judul, penulis, tahunTerbit);
            buku.tampilkanInfo();

            System.out.print("Masukkan tahun sekarang: ");
            int tahunSekarang = scanner.nextInt();

            int umurBuku = hitungUmurBuku(buku.tahunTerbit, tahunSekarang);
            System.out.println("Umur buku: " + umurBuku + " tahun");
        }
    }

    private static int hitungUmurBuku(int tahunTerbit, int tahunSekarang) {
        int umurBuku = tahunSekarang - tahunTerbit;
        return umurBuku;
    }
}
