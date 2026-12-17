package Projek;

/**
 * Menyimpan data buku dan mengelola stoknya.
 */
// INHERITANCE: Buku mewarisi KomponenPerpustakaan, yang mewarisi Perpustakaan.
public class Buku extends KomponenPerpustakaan {

    // ENCAPSULATION: atribut buku disembunyikan dengan modifier private.
    private final String judul;
    private final String penulis;
    private final String isbn;
    private final String kategori;
    private int stok;
    private int jumlahDipinjam;

    /**
     * Membuat objek buku dengan judul dan stok awal.
     */
    // FUNCTION AND PARAMETER: overload konstruktor menerima parameter judul dan stok.
    public Buku(String judul, int stok) {
        this(judul, "Tidak diketahui", "-", "Umum", stok);
    }

    // FUNCTION AND PARAMETER: overload konstruktor menerima judul, kategori, dan stok.
    public Buku(String judul, String kategori, int stok) {
        this(judul, "Tidak diketahui", "-", kategori, stok);
    }

    // FUNCTION AND PARAMETER: konstruktor lengkap menerima lima parameter data buku.
    // MEMORY MANAGEMENT: nilai parameter disalin ke field milik objek Buku di heap.
    public Buku(String judul, String penulis, String isbn, String kategori, int stok) {
        // Memanggil konstruktor kelas induk.
        super();
        if (judul == null || judul.trim().isEmpty()) {
            throw new ValidasiPerpustakaanException("Judul buku tidak boleh kosong!");
        }
        if (penulis == null || penulis.trim().isEmpty()) {
            throw new ValidasiPerpustakaanException("Penulis buku tidak boleh kosong!");
        }
        if (stok < 0) {
            throw new ValidasiPerpustakaanException("Stok buku tidak boleh negatif!");
        }
        this.judul = judul;
        this.penulis = penulis;
        this.isbn = isbn;
        this.kategori = kategori;
        this.stok = stok;
        this.jumlahDipinjam = 0;
    }

    @Override
    public String getDeskripsi() {
        return "Buku: " + judul + " | Stok: " + stok;
    }

    @Override
    public String toString() {
        return getDeskripsi();
    }

    /**
     * Mengembalikan judul buku.
     */
    // ENCAPSULATION: akses judul dilakukan melalui getter.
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

    /**
     * Mengembalikan stok buku yang tersedia.
     */
    public int getStok() {
        return stok;
    }

    /**
     * Meminjam buku jika stok tersedia.
     */
    public boolean pinjam() {
        if (stok <= 0) {
            return false;
        }

        stok--;
        jumlahDipinjam++;

        return true;
    }

    /**
     * Mengembalikan buku jika ada pinjaman.
     */
    public boolean kembalikan() {
        if (jumlahDipinjam <= 0) {
            return false;
        }

        stok++;
        jumlahDipinjam--;

        return true;
    }
}
