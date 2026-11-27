// Class untuk merepresentasikan data buku.
public class Buku {
    // Atribut untuk menyimpan informasi buku.
    String judul;
    String penulis;
    int tahunTerbit;

    // Constructor untuk mengisi atribut saat objek dibuat.
    public Buku(String judul, String penulis, int tahunTerbit) {
        this.judul = judul;
        this.penulis = penulis;
        this.tahunTerbit = tahunTerbit;
    }

    // Method instance untuk menampilkan informasi buku.
    public void tampilkanInfo() {
        System.out.println("=== Informasi Data Buku ===");
        System.out.println("Judul       : " + judul);
        System.out.println("Penulis     : " + penulis);
        System.out.println("Tahun Terbit: " + tahunTerbit);
    }

    // Method utama (static) sebagai titik awal program.
    public static void main(String[] args) {
        Buku buku1 = new Buku("Basis Data dengan PostgreSQL", "Suwanto Raharjo dan Ema Utami", 2025);
        Buku buku2 = new Buku("KKN di Desa Penari", "Simpleman", 2019);
        Buku buku3 = new Buku("Manajemen Sistem Informasi", "Agus Mulyanto", 2023);
        Buku buku4 = new Buku("Analisis dan Perancangan Sistem Informasi", "Jogiyanto", 2021);
        Buku buku5 = new Buku("Pengantar Bisnis", "Rudianto", 2021);

        buku1.tampilkanInfo();
        buku2.tampilkanInfo();
        buku3.tampilkanInfo();
        buku4.tampilkanInfo();
        buku5.tampilkanInfo();
    }
}
