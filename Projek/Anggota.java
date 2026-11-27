package Projek;

/**
 * Data anggota yang berhak melakukan peminjaman.
 */
// INHERITANCE: Anggota mewarisi KomponenPerpustakaan, yang mewarisi Perpustakaan.
public class Anggota extends KomponenPerpustakaan {

    private final String id;
    private final String nama;
    private final String nomorTelepon;
    private boolean aktif;

    public Anggota(String id, String nama, String nomorTelepon) {
        // Memanggil konstruktor kelas induk.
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
