package Projek;

/**
 * Exception untuk data atau input tidak valid pada aplikasi perpustakaan.
 */
public class ValidasiPerpustakaanException extends RuntimeException {

    public ValidasiPerpustakaanException(String pesan) {
        super(pesan);
    }
}
