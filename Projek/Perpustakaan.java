package Projek;

/**
 * Class dasar untuk komponen aplikasi perpustakaan.
 */
// INHERITANCE: Perpustakaan adalah kelas induk pada rantai pewarisan proyek.
public abstract class Perpustakaan {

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
