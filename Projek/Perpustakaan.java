package Projek;

/**
 * Class dasar untuk komponen aplikasi perpustakaan.
 */
// INHERITANCE: Perpustakaan adalah kelas induk pada rantai pewarisan proyek.
public abstract class Perpustakaan {

    // ENCAPSULATION: data nama disimpan sebagai field private dan diakses lewat getter.
    private final String nama;
    public static final int BATAS_PINJAM_HARI = 7;
    public static final long DENDA_PER_HARI = 2000;

    // FUNCTION AND PARAMETER: konstruktor menerima parameter nama untuk menginisialisasi field.
    // MEMORY MANAGEMENT: constructor menginisialisasi satu instance Perpustakaan di heap.
    protected Perpustakaan(String nama) {
        this.nama = nama;
    }

    // FUNCTION AND PARAMETER: getter tanpa parameter; mengembalikan nilai nama.
    public String getNama() {
        return nama;
    }

    /**
     * Dapat dioverride oleh komponen untuk menghasilkan deskripsi yang spesifik.
     */
    public String getDeskripsi() {
        return "Komponen " + nama;
    }
}
