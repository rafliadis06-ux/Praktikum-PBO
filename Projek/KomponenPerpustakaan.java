package Projek;

/**
 * Kelas perantara untuk komponen aplikasi perpustakaan.
 */
// INHERITANCE: kelas perantara yang mewarisi Perpustakaan.
public abstract class KomponenPerpustakaan extends Perpustakaan {

    // FUNCTION AND PARAMETER: konstruktor tanpa parameter yang memanggil konstruktor induk.
    protected KomponenPerpustakaan() {
        // Memanggil konstruktor kelas induk Perpustakaan.
        super("Perpustakaan");
    }
}
