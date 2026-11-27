import java.util.Scanner;

public class TypicalCallingSequence {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            Buku1 buku = inputBuku(scanner);
            tampilkanBuku(buku);
        }
    }

    private static Buku1 inputBuku(Scanner scanner) {
        System.out.print("Masukkan judul buku: ");
        String judul = scanner.nextLine();

        System.out.print("Masukkan nama penulis: ");
        String penulis = scanner.nextLine();

        System.out.print("Masukkan tahun terbit: ");
        int tahunTerbit = scanner.nextInt();

        return new Buku1(judul, penulis, tahunTerbit);
    }

    private static void tampilkanBuku(Buku1 buku) {
        buku.tampilkanInfo();
    }
}
