package Projek;

/**
 * Data anggota yang berhak melakukan peminjaman.
 */
// INHERITANCE: Anggota mewarisi KomponenPerpustakaan, yang mewarisi Perpustakaan.
public class Anggota extends KomponenPerpustakaan {

    // ENCAPSULATION: seluruh atribut Anggota bersifat private dan dilindungi dari akses langsung.
    private final String id;
    private final String nama;
    private final String nomorTelepon;
    private boolean aktif;

    // FUNCTION AND PARAMETER: konstruktor menerima id, nama, dan nomorTelepon sebagai parameter.
    // MEMORY MANAGEMENT: this menunjuk ke objek Anggota yang dialokasikan di heap.
    public Anggota(String id, String nama, String nomorTelepon) {
        // Memanggil konstruktor kelas induk.
        super();
        if (id == null || id.trim().isEmpty()) {
            throw new ValidasiPerpustakaanException("ID anggota tidak boleh kosong!");
        }
        if (nama == null || nama.trim().isEmpty()) {
            throw new ValidasiPerpustakaanException("Nama anggota tidak boleh kosong!");
        }
        this.id = id;
        this.nama = nama;
        this.nomorTelepon = nomorTelepon;
        this.aktif = true;
    }

    @Override
    public String getDeskripsi() {
        return "Anggota: " + nama + " (" + id + ")";
    }

    @Override
    public String toString() {
        return getDeskripsi();
    }

    // ENCAPSULATION: getter untuk mengakses data anggota secara terkontrol.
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
