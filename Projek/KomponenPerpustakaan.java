package Projek;

/**
 * Kelas perantara untuk komponen aplikasi perpustakaan.
 */
// INHERITANCE: kelas perantara yang mewarisi Perpustakaan.
public abstract class KomponenPerpustakaan extends Perpustakaan {

    protected KomponenPerpustakaan() {
        // Memanggil konstruktor kelas induk Perpustakaan.
        super("Perpustakaan");
    }
}
