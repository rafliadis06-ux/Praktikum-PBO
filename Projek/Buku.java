package Projek;

/**
 * Menyimpan data buku dan mengelola stoknya.
 */
// INHERITANCE: Buku mewarisi KomponenPerpustakaan, yang mewarisi Perpustakaan.
public class Buku extends KomponenPerpustakaan {

    private final String judul;
    private final String penulis;
    private final String isbn;
    private final String kategori;
    private int stok;
    private int jumlahDipinjam;

    /**
     * Membuat objek buku dengan judul dan stok awal.
     */
    public Buku(String judul, int stok) {
        this(judul, "Tidak diketahui", "-", "Umum", stok);
    }

    public Buku(String judul, String kategori, int stok) {
        this(judul, "Tidak diketahui", "-", kategori, stok);
    }

    public Buku(String judul, String penulis, String isbn, String kategori, int stok) {
        // Memanggil konstruktor kelas induk.
        super();
        this.judul = judul;
        this.penulis = penulis;
        this.isbn = isbn;
        this.kategori = kategori;
        this.stok = stok;
        this.jumlahDipinjam = 0;
    }

    /**
     * Mengembalikan judul buku.
     */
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
