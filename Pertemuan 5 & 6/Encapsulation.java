import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.Scanner;

public class Encapsulation {

    public static void main(String[] args) {
        Anggota anggota = new Anggota("A001", "Rafli", "08123456789");
        anggota.setAktif(false);

        Buku buku = new Buku("Belajar Java", 3);
        Buku bukuKategori = new Buku("Belajar Java Lanjutan", "Pemrograman", 2);
        Buku bukuLengkap = new Buku(
            "Java OOP",
            "Rafli",
            "ISBN-001",
            "Pemrograman",
            4
        );
        PengelolaanPeminjaman pengelolaan = new PengelolaanPeminjaman();
        pengelolaan.daftarAnggota(anggota);
        pengelolaan.tambahBuku(buku);
        pengelolaan.tambahBuku(bukuKategori);
        pengelolaan.tambahBuku(bukuLengkap);

        Peminjaman peminjaman = new Peminjaman(
            anggota,
            buku,
            LocalDate.now()
        );
        pengelolaan.tambahPeminjaman(peminjaman);

        System.out.println("Nama anggota: " + anggota.getNama());
        System.out.println("ID anggota: " + anggota.getId());
        System.out.println("Nomor telepon: " + anggota.getNomorTelepon());
        System.out.println("Anggota aktif: " + anggota.isAktif());
        System.out.println("Judul buku: " + buku.getJudul());
        System.out.println("Penulis: " + buku.getPenulis());
        System.out.println("ISBN: " + buku.getIsbn());
        System.out.println("Kategori: " + buku.getKategori());
        System.out.println("Stok buku: " + buku.getStok());
        System.out.println("Nama perpustakaan: " + buku.getNama());
        System.out.println("Tanggal pinjam: " + peminjaman.getTanggalPinjam());
        System.out.println("Anggota peminjaman: " + peminjaman.getAnggota().getNama());
        System.out.println("Buku peminjaman: " + peminjaman.getBuku().getJudul());
        System.out.println("Jatuh tempo: " + peminjaman.getTanggalJatuhTempo());
        System.out.println("Tanggal kembali: " + peminjaman.getTanggalKembali());
        System.out.println("Belum dikembalikan: " + peminjaman.isBelumKembali());

        buku.pinjam();
        buku.kembalikan();
        peminjaman.kembalikan(LocalDate.now().plusDays(10));
        System.out.println("Denda: " + peminjaman.getDenda());
        System.out.println("Jumlah anggota: " + pengelolaan.getDaftarAnggota().size());
        System.out.println("Jumlah buku: " + pengelolaan.getDaftarBuku().size());
        System.out.println("Jumlah peminjaman: " + pengelolaan.getDaftarPeminjaman().size());

        MenuPerpustakaan menu = new MenuPerpustakaan();
        try {
            menu.tampilkanRingkasan();
        } finally {
            menu.tutup();
        }
    }

    private abstract static class Perpustakaan {
        private final String nama;
        public static final int BATAS_PINJAM_HARI = 7;
        public static final long DENDA_PER_HARI = 2000;

        protected Perpustakaan(String nama) {
            this.nama = nama;
        }

        public String getNama() {
            return nama;
        }
    }

    private abstract static class KomponenPerpustakaan extends Perpustakaan {
        protected KomponenPerpustakaan() {
            super("Perpustakaan");
        }
    }

    private static class Anggota extends KomponenPerpustakaan {
        private final String id;
        private final String nama;
        private final String nomorTelepon;
        private boolean aktif;

        public Anggota(String id, String nama, String nomorTelepon) {
            super();
            this.id = id;
            this.nama = nama;
            this.nomorTelepon = nomorTelepon;
            this.aktif = true;
        }

        public String getId() {
            return id;
        }

        public String getNama() {
            return nama;
        }

        public String getNomorTelepon() {
            return nomorTelepon;
        }

        public boolean isAktif() {
            return aktif;
        }

        public void setAktif(boolean aktif) {
            this.aktif = aktif;
        }
    }

    private static class Buku extends KomponenPerpustakaan {
        private final String judul;
        private final String penulis;
        private final String isbn;
        private final String kategori;
        private int stok;
        private int jumlahDipinjam;

        public Buku(String judul, int stok) {
            this(judul, "Tidak diketahui", "-", "Umum", stok);
        }

        public Buku(String judul, String kategori, int stok) {
            this(judul, "Tidak diketahui", "-", kategori, stok);
        }

        public Buku(String judul, String penulis, String isbn, String kategori, int stok) {
            super();
            this.judul = judul;
            this.penulis = penulis;
            this.isbn = isbn;
            this.kategori = kategori;
            this.stok = stok;
            this.jumlahDipinjam = 0;
        }

        public String getJudul() {
            return judul;
        }

        public String getPenulis() {
            return penulis;
        }

        public String getIsbn() {
            return isbn;
        }

        public String getKategori() {
            return kategori;
        }

        public int getStok() {
            return stok;
        }

        public boolean pinjam() {
            if (stok <= 0) {
                return false;
            }

            stok--;
            jumlahDipinjam++;
            return true;
        }

        public boolean kembalikan() {
            if (jumlahDipinjam <= 0) {
                return false;
            }

            stok++;
            jumlahDipinjam--;
            return true;
        }
    }

    private static class Peminjaman extends KomponenPerpustakaan {
        private final Anggota anggota;
        private final Buku buku;
        private final LocalDate tanggalPinjam;
        private final LocalDate tanggalJatuhTempo;
        private LocalDate tanggalKembali;
        private long denda;

        public Peminjaman(Anggota anggota, Buku buku, LocalDate tanggalPinjam) {
            super();
            this.anggota = anggota;
            this.buku = buku;
            this.tanggalPinjam = tanggalPinjam;
            this.tanggalJatuhTempo = tanggalPinjam.plusDays(BATAS_PINJAM_HARI);
        }

        public Anggota getAnggota() {
            return anggota;
        }

        public Buku getBuku() {
            return buku;
        }

        public LocalDate getTanggalPinjam() {
            return tanggalPinjam;
        }

        public LocalDate getTanggalJatuhTempo() {
            return tanggalJatuhTempo;
        }

        public LocalDate getTanggalKembali() {
            return tanggalKembali;
        }

        public boolean isBelumKembali() {
            return tanggalKembali == null;
        }

        public long hitungDenda(LocalDate tanggalPengembalian) {
            long terlambat = ChronoUnit.DAYS.between(
                tanggalJatuhTempo,
                tanggalPengembalian
            );
            return terlambat > 0 ? terlambat * DENDA_PER_HARI : 0;
        }

        public long kembalikan(LocalDate tanggalPengembalian) {
            if (tanggalKembali != null) {
                return denda;
            }

            tanggalKembali = tanggalPengembalian;
            denda = hitungDenda(tanggalPengembalian);
            return denda;
        }

        public long getDenda() {
            return denda;
        }
    }

    private static class PengelolaanPeminjaman extends KomponenPerpustakaan {
        private final ArrayList<Buku> daftarBuku;
        private final ArrayList<Anggota> daftarAnggota;
        private final ArrayList<Peminjaman> daftarPeminjaman;

        public PengelolaanPeminjaman() {
            super();
            daftarBuku = new ArrayList<>();
            daftarAnggota = new ArrayList<>();
            daftarPeminjaman = new ArrayList<>();
        }

        public boolean daftarAnggota(Anggota anggota) {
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

        public void tambahBuku(Buku buku) {
            daftarBuku.add(buku);
        }

        public ArrayList<Buku> getDaftarBuku() {
            return new ArrayList<>(daftarBuku);
        }

        public void tambahPeminjaman(Peminjaman peminjaman) {
            daftarPeminjaman.add(peminjaman);
        }

        public ArrayList<Peminjaman> getDaftarPeminjaman() {
            return new ArrayList<>(daftarPeminjaman);
        }
    }

    private static class MenuPerpustakaan extends KomponenPerpustakaan {
        private final Scanner in;
        private final PengelolaanPeminjaman pengelolaan;

        public MenuPerpustakaan() {
            super();
            in = new Scanner(System.in);
            pengelolaan = new PengelolaanPeminjaman();
        }

        public void tampilkanRingkasan() {
            System.out.println(
                "Perpustakaan mengelola "
                + pengelolaan.getDaftarAnggota().size()
                + " anggota."
            );
        }

        public void tutup() {
            in.close();
        }
    }
}
