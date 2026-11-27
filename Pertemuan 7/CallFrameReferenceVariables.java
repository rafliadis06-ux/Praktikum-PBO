import java.util.Scanner;

public class CallFrameReferenceVariables {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            System.out.print("Masukkan judul buku: ");
            String judul = scanner.nextLine();

            System.out.print("Masukkan nama penulis: ");
            String penulis = scanner.nextLine();

            System.out.print("Masukkan tahun terbit: ");
            int tahunTerbit = scanner.nextInt();

            Buku1 buku = new Buku1(judul, penulis, tahunTerbit);
            tampilkanBuku(buku);
        }
    }

    private static void tampilkanBuku(Buku1 buku) {
        buku.tampilkanInfo();
    }
}
