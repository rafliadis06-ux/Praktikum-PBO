package Projek;

import java.time.LocalDate;
import java.util.ArrayList;

/**
 * Mengelola anggota, katalog buku, dan transaksi peminjaman.
 */
// INHERITANCE: PengelolaanPeminjaman mewarisi KomponenPerpustakaan, yang mewarisi Perpustakaan.
public class PengelolaanPeminjaman extends KomponenPerpustakaan {

    // ENCAPSULATION: daftar objek disimpan private agar hanya dikelola melalui metode kelas.
    private final ArrayList<Buku> daftarBuku;
    private final ArrayList<Anggota> daftarAnggota;
    private final ArrayList<Peminjaman> daftarPeminjaman;

    // MEMORY MANAGEMENT: ArrayList dialokasikan di heap untuk menyimpan referensi koleksi data.
    public PengelolaanPeminjaman() {
        // Memanggil konstruktor kelas induk.
        super();
        daftarBuku = new ArrayList<>();
        daftarAnggota = new ArrayList<>();
        daftarPeminjaman = new ArrayList<>();

        daftarBuku.add(new Buku(
            "Pemrograman SQL untuk Pemula",
            "Budi Raharjo",
            "978-602-03-1234-1",
            "Teknologi & Pemrograman",
            12
        ));
        daftarBuku.add(new Buku(
            "Ekonomi Politik Masyarakat Modern",
            "Max Weber",
            "978-979-22-5678-2",
            "Sosiologi & Psikologi",
            8
        ));
        daftarBuku.add(new Buku(
            "Hujan",
            "Tere Liye",
            "978-602-03-3243-3",
            "Novel & Fiksi",
            5
        ));
        daftarBuku.add(new Buku(
            "Agile Business Strategy",
            "Rhenald Kasali",
            "978-602-04-9876-4",
            "Ekonomi & Bisnis",
            6
        ));
        daftarBuku.add(new Buku(
            "Bumi Manusia",
            "Pramoedya Ananta Toer",
            "978-979-49-1123-5",
            "Sejarah & Budaya",
            3
        ));
        daftarBuku.add(new Buku(
            "Basis Data dengan PostgreSQL",
            "Suwanto Raharjo dan Ema Utami",
            "978-623-01-4207-9",
            "Teknologi & Pemrograman",
            10
        ));
        daftarBuku.add(new Buku(
            "Berdamai dengan Frustasi",
            "Herman Adasmon",
            "978-623-400-695-7",
            "Sosiologi & Psikologi",
            13
        ));
        daftarBuku.add(new Buku(
            "Pemrograman Java untuk Programmer",
            "R.H. Sianipar",
            "978-979-29-4782-3",
            "Teknologi & Pemrograman",
            7
        ));
        daftarBuku.add(new Buku(
            "Buku Panduan Praktis dan Jitu Menguasai Pemrograman C++",
            "Randi Adika Putra",
            "978-623-7156-03-1",
            "Teknologi & Pemrograman",
            8
        ));
        daftarBuku.add(new Buku(
            "Psikologi Komunikasi",
            "Drs. Jalaluddin Rakhmat, M.Sc",
            "979-514-145-7",
            "Sosiologi & Psikologi",
            18
        ));
        daftarBuku.add(new Buku(
            "Konsep dan Implementasi Pemrograman Python Kasus BIG DATA",
            "Rosihan Ari Yuana",
            "978-602-6231-23-9",
            "Teknologi & Pemrograman",
            11
        ));
        daftarBuku.add(new Buku(
            "Software Engineering",
            "Roger S. Pressman",
            "0-07-118182-2",
            "Teknologi & Pemrograman",
            3
        ));
        daftarBuku.add(new Buku(
            "Mudah Belajar Python Untuk Web",
            "Budi Raharjo",
            "978-623-7131-08-3",
            "Teknologi & Pemrograman",
            16
        ));
        daftarBuku.add(new Buku(
            "Thinking, Fast and Slow",
            "Daniel Kahneman",
            "978-0374533557",
            "Sosiologi & Psikologi",
            2
        ));
        daftarBuku.add(new Buku(
            "Sapiens: Riwayat Singkat Umat Manusia",
            "Yuval Noah Harari",
            "978-6024244163",
            "Sosiologi & Psikologi",
            9
        ));
        daftarBuku.add(new Buku(
            "Filosofi Teras",
            "Henry Manampiring",
            "978-6024125189",
            "Sosiologi & Psikologi",
            3
        ));
        daftarBuku.add(new Buku(
            "The Sociological Imagination",
            "C. Wright Mills",
            "978-0195133738",
            "Sosiologi & Psikologi",
            5
        ));
        daftarBuku.add(new Buku(
            "Atomic Habits",
            "James Clear",
            "978-6020633176",
            "Sosiologi & Psikologi",
            1
        ));
        daftarBuku.add(new Buku(
            "Sistem Basis Data: Konsep, Desain, dan Implementasi Modern",
            "Fera Damayanti",
            "-",
            "Teknologi & Pemrograman",
            3
        ));
        daftarBuku.add(new Buku(
            "Konsep dan Panduan Aplikatif Basis Data",
            "Abdul Kadir",
            "-",
            "Teknologi & Pemrograman",
            4
        ));
    }

    // FUNCTION AND PARAMETER: metode daftarAnggota menerima satu objek Anggota sebagai parameter.
    public boolean daftarAnggota(Anggota anggota) {
        if (anggota == null) {
            throw new ValidasiPerpustakaanException("Data anggota tidak boleh kosong!");
        }
        if (cariAnggota(anggota.getId()) != null) {
            return false;
        }
        daftarAnggota.add(anggota);
        return true;
    }

    public Anggota cariAnggota(String id) {
        for (Anggota anggota : daftarAnggota) {
            if (anggota.getId().equalsIgnoreCase(id)) {
                return anggota;
            }
        }
        return null;
    }

    public ArrayList<Anggota> getDaftarAnggota() {
        return new ArrayList<>(daftarAnggota);
    }

    // MEMORY MANAGEMENT: objek Buku yang diterima disimpan sebagai referensi dalam ArrayList.
    public void tambahBuku(Buku buku) {
        if (buku == null) {
            throw new ValidasiPerpustakaanException("Objek buku tidak boleh kosong!");
        }
        daftarBuku.add(buku);
    }

    public ArrayList<Buku> cariBuku(String kataKunci) {
        if (kataKunci == null) {
            throw new ValidasiPerpustakaanException("Kata kunci tidak boleh kosong!");
        }
        ArrayList<Buku> hasil = new ArrayList<>();
        String kunci = kataKunci.toLowerCase();

        for (Buku buku : daftarBuku) {
            if (buku.getJudul().toLowerCase().contains(kunci)
                    || buku.getPenulis().toLowerCase().contains(kunci)
                    || buku.getIsbn().toLowerCase().contains(kunci)
                    || buku.getKategori().toLowerCase().contains(kunci)) {
                hasil.add(buku);
            }
        }
        return hasil;
    }

    public ArrayList<Buku> getDaftarBuku() {
        return new ArrayList<>(daftarBuku);
    }

    public void tampilBuku() {
        System.out.println("\n=== DAFTAR BUKU ===");

        String[] header = {"No", "Judul", "Penulis", "Kategori", "ISBN", "Stok"};
        int[] lebar = new int[header.length];
        for (int i = 0; i < header.length; i++) {
            lebar[i] = header[i].length();
        }

        for (int i = 0; i < daftarBuku.size(); i++) {
            Buku buku = daftarBuku.get(i);
            lebar[0] = Math.max(lebar[0], Integer.toString(i + 1).length());
            lebar[1] = Math.max(lebar[1], buku.getJudul().length());
            lebar[2] = Math.max(lebar[2], buku.getPenulis().length());
            lebar[3] = Math.max(lebar[3], buku.getKategori().length());
            lebar[4] = Math.max(lebar[4], buku.getIsbn().length());
            lebar[5] = Math.max(lebar[5], Integer.toString(buku.getStok()).length());
        }

        String format = "| %-" + lebar[0] + "s | %-" + lebar[1]
            + "s | %-" + lebar[2] + "s | %-" + lebar[3]
            + "s | %-" + lebar[4] + "s | %-" + lebar[5] + "s |%n";

        tampilGarisTabel(lebar);
        System.out.printf(format, (Object[]) header);
        tampilGarisTabel(lebar);

        for (int i = 0; i < daftarBuku.size(); i++) {
            Buku buku = daftarBuku.get(i);
            System.out.printf(
                format,
                Integer.toString(i + 1),
                buku.getJudul(),
                buku.getPenulis(),
                buku.getKategori(),
                buku.getIsbn(),
                Integer.toString(buku.getStok())
            );
        }
        tampilGarisTabel(lebar);
    }

    private void tampilGarisTabel(int[] lebar) {
        StringBuilder garis = new StringBuilder("+");
        for (int panjangKolom : lebar) {
            for (int i = 0; i < panjangKolom + 2; i++) {
                garis.append("-");
            }
            garis.append("+");
        }
        System.out.println(garis);
    }

    public void tampilAnggota() {
        System.out.println("\n=== DAFTAR ANGGOTA ===");

        if (daftarAnggota.isEmpty()) {
            System.out.println("Belum ada anggota terdaftar.");
            return;
        }

        for (Anggota anggota : daftarAnggota) {
            System.out.println(
                anggota.getId() + " - " + anggota.getNama()
                + " | " + anggota.getNomorTelepon()
                + " | " + (anggota.isAktif() ? "Aktif" : "Nonaktif")
            );
        }
    }

    public int pilihBuku(int nomor) {
        if (nomor < 1 || nomor > daftarBuku.size()) {
            return -1;
        }
        return nomor - 1;
    }

    public String pinjamBuku(String idAnggota, int nomor) {
        Anggota anggota = cariAnggota(idAnggota);
        if (anggota == null) {
            return "Anggota tidak ditemukan!";
        }
        if (!anggota.isAktif()) {
            return "Keanggotaan anggota nonaktif!";
        }

        int indeks = pilihBuku(nomor);
        if (indeks < 0) {
            return "Nomor buku tidak valid!";
        }

        int jumlahAktif = 0;
        for (Peminjaman transaksi : daftarPeminjaman) {
            if (transaksi.getAnggota().equals(anggota)
                    && transaksi.isBelumKembali()) {
                jumlahAktif++;
            }
        }
        if (jumlahAktif >= 3) {
            return "Anggota sudah meminjam 3 buku aktif!";
        }

        Buku pilihan = daftarBuku.get(indeks);
        if (!pilihan.pinjam()) {
            return "Stok buku habis!";
        }

        Peminjaman transaksi = new Peminjaman(
            anggota,
            pilihan,
            LocalDate.now()
        );
        daftarPeminjaman.add(transaksi);

        return "Buku " + pilihan.getJudul()
            + " berhasil dipinjam oleh " + anggota.getNama()
            + "! Jatuh tempo: " + transaksi.getTanggalJatuhTempo();
    }

    /**
     * Versi lama dipertahankan untuk kompatibilitas.
     */
    public String pinjamBuku(int nomor) {
        return "Masukkan ID anggota untuk meminjam buku!";
    }

    public String kembalikanBuku(String idAnggota, int nomor) {
        if (idAnggota == null || idAnggota.trim().isEmpty()) {
            throw new ValidasiPerpustakaanException("ID anggota tidak boleh kosong!");
        }
        Anggota anggota = cariAnggota(idAnggota);
        if (anggota == null) {
            return "Anggota tidak ditemukan!";
        }

        int indeks = pilihBuku(nomor);
        if (indeks < 0) {
            return "Nomor buku tidak valid!";
        }

        Buku pilihan = daftarBuku.get(indeks);
        Peminjaman ditemukan = null;

        for (Peminjaman transaksi : daftarPeminjaman) {
            if (transaksi.getAnggota().equals(anggota)
                    && transaksi.getBuku().equals(pilihan)
                    && transaksi.isBelumKembali()) {
                ditemukan = transaksi;
                break;
            }
        }

        if (ditemukan == null) {
            return "Anggota tidak memiliki peminjaman aktif untuk buku tersebut!";
        }

        LocalDate sekarang = LocalDate.now();
        long denda = ditemukan.kembalikan(sekarang);
        pilihan.kembalikan();

        if (denda > 0) {
            return "Buku berhasil dikembalikan. Denda keterlambatan: Rp"
                + denda;
        }
        return "Buku berhasil dikembalikan tanpa denda.";
    }

    public String kembalikanBuku(int nomor) {
        return "Masukkan ID anggota untuk mengembalikan buku!";
    }

    public void tampilRiwayat(String idAnggota) {
        System.out.println("\n=== RIWAYAT PEMINJAMAN ===");
        Anggota anggota = cariAnggota(idAnggota);

        if (anggota == null) {
            System.out.println("Anggota tidak ditemukan.");
            return;
        }

        boolean ada = false;
        for (Peminjaman transaksi : daftarPeminjaman) {
            if (transaksi.getAnggota().equals(anggota)) {
                ada = true;
                String status = transaksi.isBelumKembali()
                    ? "Belum dikembalikan"
                    : "Dikembalikan " + transaksi.getTanggalKembali();

                System.out.println(
                    transaksi.getBuku().getJudul()
                    + " | Pinjam: " + transaksi.getTanggalPinjam()
                    + " | Tempo: " + transaksi.getTanggalJatuhTempo()
                    + " | " + status
                );
            }
        }

        if (!ada) {
            System.out.println("Anggota belum memiliki riwayat peminjaman.");
        }
    }

    public void tampilPeminjamanAktif() {
        System.out.println("\n=== PEMINJAMAN AKTIF ===");
        boolean ada = false;

        for (Peminjaman transaksi : daftarPeminjaman) {
            if (transaksi.isBelumKembali()) {
                ada = true;
                long dendaKini = transaksi.hitungDenda(LocalDate.now());

                System.out.println(
                    transaksi.getAnggota().getId() + " - "
                    + transaksi.getAnggota().getNama()
                    + " | " + transaksi.getBuku().getJudul()
                    + " | Tempo: " + transaksi.getTanggalJatuhTempo()
                    + " | Denda kini: Rp" + dendaKini
                );
            }
        }

        if (!ada) {
            System.out.println("Tidak ada peminjaman aktif.");
        }
    }

    @Override
    public String getDeskripsi() {
        return "Pengelola perpustakaan: "
            + daftarBuku.size() + " buku, "
            + daftarAnggota.size() + " anggota";
    }
}
