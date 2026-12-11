package Projek;

import java.util.ArrayList;
import java.util.Scanner;

/**
 * Menampilkan menu interaktif perpustakaan.
 */
// INHERITANCE: MenuPerpustakaan mewarisi KomponenPerpustakaan, yang mewarisi Perpustakaan.
public class MenuPerpustakaan extends KomponenPerpustakaan {

    // ENCAPSULATION: alat input dan pengelolaan aplikasi disimpan sebagai field private.
    private final Scanner in;
    private final PengelolaanPeminjaman pengelolaan;

    // MEMORY MANAGEMENT: Scanner dan PengelolaanPeminjaman dialokasikan sebagai objek milik Menu.
    public MenuPerpustakaan() {
        // Memanggil konstruktor kelas induk.
        super();
        in = new Scanner(System.in);
        pengelolaan = new PengelolaanPeminjaman();
    }

    // FUNCTION AND PARAMETER: jalankan() tanpa parameter mengontrol alur menu aplikasi.
    public void jalankan() {
        int pilihan;

        do {
            tampilMenu();
            pilihan = bacaAngka("Pilih");

            switch (pilihan) {
                case 1:
                    pengelolaan.tampilBuku();
                    break;
                case 2:
                    prosesCariBuku();
                    break;
                case 3:
                    prosesTambahBuku();
                    break;
                case 4:
                    prosesDaftarAnggota();
                    break;
                case 5:
                    pengelolaan.tampilAnggota();
                    break;
                case 6:
                    prosesPinjam();
                    break;
                case 7:
                    prosesKembali();
                    break;
                case 8:
                    pengelolaan.tampilPeminjamanAktif();
                    break;
                case 9:
                    prosesRiwayat();
                    break;
                case 10:
                    System.out.println("Terima kasih!");
                    break;
                default:
                    System.out.println("Pilihan tidak valid!");
            }
        } while (pilihan != 10);
    }

    private void tampilMenu() {
        System.out.println("\n=== SISTEM PERPUSTAKAAN ===");
        System.out.println("1. Daftar Buku");
        System.out.println("2. Cari Buku");
        System.out.println("3. Tambah Buku");
        System.out.println("4. Daftarkan Anggota");
        System.out.println("5. Daftar Anggota Terdaftar");
        System.out.println("6. Pinjam Buku");
        System.out.println("7. Kembalikan Buku");
        System.out.println("8. Lihat Peminjaman Aktif");
        System.out.println("9. Riwayat Anggota");
        System.out.println("10. Keluar");
    }

    // FUNCTION AND PARAMETER: bacaAngka menerima label sebagai parameter dan mengembalikan integer.
    private int bacaAngka(String label) {
        System.out.print(label + ": ");

        if (!in.hasNextInt()) {
            in.nextLine();
            System.out.println("Input harus berupa angka!");
            return -1;
        }

        int nilai = in.nextInt();
        in.nextLine();
        return nilai;
    }

    // MEMORY MANAGEMENT: ArrayList hasil pencarian dialokasikan dan referensinya dikembalikan ke pemanggil.
    private void prosesCariBuku() {
        System.out.print("Masukkan kata kunci: ");
        String kataKunci = in.nextLine();
        ArrayList<Buku> hasil = pengelolaan.cariBuku(kataKunci);

        if (hasil.isEmpty()) {
            System.out.println("Buku tidak ditemukan.");
            return;
        }

        for (int i = 0; i < hasil.size(); i++) {
            Buku buku = hasil.get(i);
            System.out.println(
                (i + 1) + ". " + buku.getJudul()
                + " | " + buku.getPenulis()
                + " | " + buku.getKategori()
                + " | ISBN: " + buku.getIsbn()
                + " | Stok: " + buku.getStok()
            );
        }
    }

    // FUNCTION AND PARAMETER: metode proses memanggil pengelolaan dengan parameter yang diambil dari input.
    private void prosesTambahBuku() {
        System.out.print("Judul: ");
        String judul = in.nextLine();
        System.out.print("Penulis: ");
        String penulis = in.nextLine();
        System.out.print("ISBN: ");
        String isbn = in.nextLine();
        System.out.print("Kategori: ");
        String kategori = in.nextLine();

        int stok = bacaAngka("Stok");
        if (stok < 0) {
            System.out.println("Stok tidak boleh negatif!");
            return;
        }

        pengelolaan.tambahBuku(
            new Buku(judul, penulis, isbn, kategori, stok)
        );
        System.out.println("Buku berhasil ditambahkan.");
    }

    private void prosesDaftarAnggota() {
        System.out.print("ID anggota: ");
        String id = in.nextLine();
        System.out.print("Nama: ");
        String nama = in.nextLine();
        System.out.print("Nomor telepon: ");
        String telepon = in.nextLine();

        if (pengelolaan.daftarAnggota(
                new Anggota(id, nama, telepon))) {
            System.out.println("Anggota berhasil didaftarkan.");
        } else {
            System.out.println("ID anggota sudah terdaftar.");
        }
    }

    private void prosesPinjam() {
        System.out.print("ID anggota: ");
        String id = in.nextLine();
        pengelolaan.tampilBuku();
        int nomor = bacaAngka("Nomor buku");
        System.out.println(pengelolaan.pinjamBuku(id, nomor));
    }

    private void prosesKembali() {
        System.out.print("ID anggota: ");
        String id = in.nextLine();
        pengelolaan.tampilBuku();
        int nomor = bacaAngka("Nomor buku");
        System.out.println(pengelolaan.kembalikanBuku(id, nomor));
    }

    private void prosesRiwayat() {
        System.out.print("ID anggota: ");
        String id = in.nextLine();
        pengelolaan.tampilRiwayat(id);
    }

    public void tutup() {
        in.close();
    }
}
