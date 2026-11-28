import java.time.LocalDate;

public class Main extends KomponenPerpustakaan {

    public Main() {
        super();
    }

    public static void main(String[] args) {
        Main aplikasi = new Main();
        Anggota anggota = new Anggota("A001", "Rafli", "08123456789");
        Buku bukuDasar = new Buku("Belajar Java", 3);
        Buku bukuKategori = new Buku("OOP Java", "Pemrograman", 4);
        Buku bukuLengkap = new Buku(
            "Java Lanjutan",
            "Rafli",
            "ISBN-001",
            "Pemrograman",
            5
        );
        Peminjaman peminjaman = new Peminjaman(
            anggota,
            bukuDasar,
            LocalDate.now()
        );
        MenuPerpustakaan menu = new MenuPerpustakaan();
        PengelolaanPeminjaman pengelolaan = new PengelolaanPeminjaman();

        Perpustakaan[] komponen = {
            aplikasi,
            anggota,
            bukuDasar,
            peminjaman,
            menu,
            pengelolaan
        };
        System.out.println(
            "KomponenPerpustakaan extends "
            + KomponenPerpustakaan.class.getSuperclass().getSimpleName()
        );
        for (Perpustakaan komponenPerpustakaan : komponen) {
            System.out.println(
                komponenPerpustakaan.getClass().getSimpleName()
                + " extends "
                + komponenPerpustakaan.getClass().getSuperclass().getSimpleName()
            );
        }

        System.out.println("Nama perpustakaan: " + aplikasi.getNama());
        System.out.println("Argumen program: " + args.length);
        System.out.println(
            anggota.getId() + " | " + anggota.getNama()
            + " | " + anggota.getNomorTelepon()
        );
        System.out.println("Status anggota: " + anggota.isAktif());
        anggota.setAktif(false);
        System.out.println("Status anggota terbaru: " + anggota.isAktif());

        tampilkanBuku(bukuDasar);
        tampilkanBuku(bukuKategori);
        tampilkanBuku(bukuLengkap);
        System.out.println(
            "Peminjaman: " + peminjaman.getAnggota().getNama()
            + " meminjam " + peminjaman.getBuku().getJudul()
            + " pada " + peminjaman.getTanggalPinjam()
            + " sampai " + peminjaman.getTanggalJatuhTempo()
        );
    }

    private static void tampilkanBuku(Buku buku) {
        System.out.println(
            buku.getJudul() + " | " + buku.getPenulis()
            + " | " + buku.getIsbn() + " | " + buku.getKategori()
            + " | stok: " + buku.getStok()
        );
    }
}

abstract class Perpustakaan {
    private final String nama;

    protected Perpustakaan(String nama) {
        this.nama = nama;
    }

    public String getNama() {
        return nama;
    }
}

abstract class KomponenPerpustakaan extends Perpustakaan {
    protected KomponenPerpustakaan() {
        super("Perpustakaan");
    }
}

class Anggota extends KomponenPerpustakaan {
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

class Buku extends KomponenPerpustakaan {
    private final String judul;
    private final String penulis;
    private final String isbn;
    private final String kategori;
    private final int stok;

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
}

class Peminjaman extends KomponenPerpustakaan {
    private final Anggota anggota;
    private final Buku buku;
    private final LocalDate tanggalPinjam;
    private final LocalDate tanggalJatuhTempo;

    public Peminjaman(Anggota anggota, Buku buku, LocalDate tanggalPinjam) {
        super();
        this.anggota = anggota;
        this.buku = buku;
        this.tanggalPinjam = tanggalPinjam;
        this.tanggalJatuhTempo = tanggalPinjam.plusDays(7);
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
}

class MenuPerpustakaan extends KomponenPerpustakaan {
    public MenuPerpustakaan() {
        super();
    }
}

class PengelolaanPeminjaman extends KomponenPerpustakaan {
    public PengelolaanPeminjaman() {
        super();
    }
}
