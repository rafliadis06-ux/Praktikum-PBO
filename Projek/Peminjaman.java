package Projek;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

/**
 * Transaksi peminjaman yang menghubungkan anggota dengan buku.
 */
// INHERITANCE: Peminjaman mewarisi KomponenPerpustakaan, yang mewarisi Perpustakaan.
public class Peminjaman extends KomponenPerpustakaan {

    private final Anggota anggota;
    private final Buku buku;
    private final LocalDate tanggalPinjam;
    private final LocalDate tanggalJatuhTempo;
    private LocalDate tanggalKembali;
    private long denda;

    public Peminjaman(Anggota anggota, Buku buku, LocalDate tanggalPinjam) {
        // Memanggil konstruktor kelas induk.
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

    public LocalDate getTanggalKembali() {
        return tanggalKembali;
    }

    public boolean isBelumKembali() {
        return tanggalKembali == null;
    }

    public long hitungDenda(LocalDate tanggalPengembalian) {
        long terlambat = ChronoUnit.DAYS.between(
            tanggalJatuhTempo,
            tanggalPengembalian
        );

        return terlambat > 0 ? terlambat * DENDA_PER_HARI : 0;
    }

    public long kembalikan(LocalDate tanggalPengembalian) {
        if (tanggalKembali != null) {
            return denda;
        }

        tanggalKembali = tanggalPengembalian;
        denda = hitungDenda(tanggalPengembalian);
        return denda;
    }

    public long getDenda() {
        return denda;
    }
}
