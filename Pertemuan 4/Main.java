import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Scanner;

public class Main extends KomponenPerpustakaan {

    // FUNCTION AND PARAMETER: konstruktor tanpa parameter memanggil konstruktor induk.
    public Main() {
        super();
    }

    // FUNCTION AND PARAMETER: main menerima argumen command-line sebagai parameter String[].
    public static void main(String[] args) {
        MenuPerpustakaan menu = new MenuPerpustakaan();
        try {
            menu.jalankan();
        } finally {
            menu.tutup();
        }
    }
}

abstract class Perpustakaan {
    private final String nama;
    public static final int BATAS_PINJAM_HARI = 7;

    // FUNCTION AND PARAMETER: konstruktor menerima parameter nama.
    protected Perpustakaan(String nama) {
        this.nama = nama;
    }

    // FUNCTION AND PARAMETER: getter tanpa parameter mengembalikan nama.
    public String getNama() {
        return nama;
    }
}

abstract class KomponenPerpustakaan extends Perpustakaan {

    // FUNCTION AND PARAMETER: konstruktor tanpa parameter memanggil konstruktor induk.
    protected KomponenPerpustakaan() {
        super("Perpustakaan");
    }
}

class Anggota extends KomponenPerpustakaan {
    private final String id;
    private final String nama;
    private final String nomorTelepon;
    private boolean aktif;

    // FUNCTION AND PARAMETER: konstruktor menerima id, nama, dan nomorTelepon.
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
    private int stok;
    private int jumlahDipinjam;

    // FUNCTION AND PARAMETER: overload konstruktor menerima judul dan stok.
    public Buku(String judul, int stok) {
        this(judul, "Tidak diketahui", "-", "Umum", stok);
    }

    // FUNCTION AND PARAMETER: overload konstruktor menerima judul, kategori, dan stok.
    public Buku(String judul, String kategori, int stok) {
        this(judul, "Tidak diketahui", "-", kategori, stok);
    }

    // FUNCTION AND PARAMETER: konstruktor lengkap menerima lima parameter data buku.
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

class Peminjaman extends KomponenPerpustakaan {
    private final Anggota anggota;
    private final Buku buku;
    private final LocalDate tanggalPinjam;
    private final LocalDate tanggalJatuhTempo;

    // FUNCTION AND PARAMETER: konstruktor menerima anggota, buku, dan tanggal pinjam.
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
}


class PengelolaanPeminjaman extends KomponenPerpustakaan {
    private final ArrayList<Buku> daftarBuku;
    private final ArrayList<Anggota> daftarAnggota;

    public PengelolaanPeminjaman() {
        super();
        daftarBuku = new ArrayList<>();
        daftarAnggota = new ArrayList<>();
    }

    // FUNCTION AND PARAMETER: metode menerima satu objek Anggota sebagai parameter.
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

    public void tambahBuku(Buku buku) {
        daftarBuku.add(buku);
    }
}

class MenuPerpustakaan extends KomponenPerpustakaan {
    private final Scanner in;
    private final PengelolaanPeminjaman pengelolaan;

    public MenuPerpustakaan() {
        super();
        in = new Scanner(System.in);
        pengelolaan = new PengelolaanPeminjaman();
    }

    // FUNCTION AND PARAMETER: jalankan() adalah function tanpa parameter.
    public void jalankan() {
        Anggota anggota = new Anggota("A001", "Rafli", "08123456789");
        Buku buku = new Buku("Belajar Java", "Pemrograman", 3);
        Peminjaman peminjaman = new Peminjaman(
            anggota,
            buku,
            LocalDate.now()
        );

        System.out.println(
            "Anggota: " + anggota.getNama()
            + " | " + anggota.getNomorTelepon()
            + " | aktif: " + anggota.isAktif()
        );
        System.out.println(
            "Peminjaman: " + peminjaman.getBuku().getJudul()
            + " pada " + peminjaman.getTanggalPinjam()
            + " | jatuh tempo: " + peminjaman.getTanggalJatuhTempo()
        );
        System.out.println(
            "Buku: " + buku.getJudul()
            + " | penulis: " + buku.getPenulis()
            + " | ISBN: " + buku.getIsbn()
            + " | kategori: " + buku.getKategori()
            + " | stok: " + buku.getStok()
        );
        buku.pinjam();
        buku.kembalikan();

        prosesTambahBuku();
    }

    // FUNCTION AND PARAMETER: bacaAngka menerima label dan mengembalikan integer.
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

    // FUNCTION AND PARAMETER: memanggil pengelolaan dengan parameter dari input.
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

    public void tutup() {
        in.close();
    }
}