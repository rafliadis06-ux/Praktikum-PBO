import java.util.Scanner;

// Class untuk menyimpan dan mengelola data mahasiswa.
public class Mahasiswa {
    // Atribut private untuk menyimpan identitas dan nilai mahasiswa.
    private String nim;
    private String nama;
    private String jurusan;
    private String fakultas;
    private double nilaiTugas;
    private double nilaiKuis;
    private double nilaiProjek;
    private double nilaiUTS;
    private double nilaiUAS;

    // Constructor: menginisialisasi data mahasiswa.
    public Mahasiswa(String nim, String nama, String jurusan, String fakultas,
                     double nilaiTugas, double nilaiKuis, double nilaiProjek,
                     double nilaiUTS, double nilaiUAS) {
        this.nim = nim;
        this.nama = nama;
        this.jurusan = jurusan;
        this.fakultas = fakultas;
        setNilaiTugas(nilaiTugas);
        setNilaiKuis(nilaiKuis);
        setNilaiProjek(nilaiProjek);
        setNilaiUTS(nilaiUTS);
        setNilaiUAS(nilaiUAS);
    }

    // Constructor lama tetap tersedia untuk menjaga kompatibilitas.
    public Mahasiswa(String nim, String nama, double nilaiTugas, double nilaiUTS, double nilaiUAS) {
        this(nim, nama, "Keperawatan", "Ilmu Kesehatan",
             nilaiTugas, 0, 0, nilaiUTS, nilaiUAS);
    }

    // Getter: mengambil NIM mahasiswa.
    public String getNim() {
        return nim;
    }

    // Getter: mengambil nama mahasiswa.
    public String getNama() {
        return nama;
    }

    // Getter: mengambil jurusan mahasiswa.
    public String getJurusan() {
        return jurusan;
    }

    // Getter: mengambil fakultas mahasiswa.
    public String getFakultas() {
        return fakultas;
    }

    // Getter: mengambil nilai tugas.
    public double getNilaiTugas() {
        return nilaiTugas;
    }

    // Getter: mengambil nilai kuis.
    public double getNilaiKuis() {
        return nilaiKuis;
    }

    // Getter: mengambil nilai projek.
    public double getNilaiProjek() {
        return nilaiProjek;
    }

    // Getter: mengambil nilai UTS.
    public double getNilaiUTS() {
        return nilaiUTS;
    }

    // Getter: mengambil nilai UAS.
    public double getNilaiUAS() {
        return nilaiUAS;
    }

    // Setter: memvalidasi dan mengubah nilai tugas.
    public void setNilaiTugas(double nilaiTugas) {
        validasiNilai(nilaiTugas);
        this.nilaiTugas = nilaiTugas;
    }

    // Setter: memvalidasi dan mengubah nilai kuis.
    public void setNilaiKuis(double nilaiKuis) {
        validasiNilai(nilaiKuis);
        this.nilaiKuis = nilaiKuis;
    }

    // Setter: memvalidasi dan mengubah nilai projek.
    public void setNilaiProjek(double nilaiProjek) {
        validasiNilai(nilaiProjek);
        this.nilaiProjek = nilaiProjek;
    }

    // Setter: memvalidasi dan mengubah nilai UTS.
    public void setNilaiUTS(double nilaiUTS) {
        validasiNilai(nilaiUTS);
        this.nilaiUTS = nilaiUTS;
    }

    // Setter: memvalidasi dan mengubah nilai UAS.
    public void setNilaiUAS(double nilaiUAS) {
        validasiNilai(nilaiUAS);
        this.nilaiUAS = nilaiUAS;
    }

    // Method private untuk memvalidasi rentang nilai.
    private void validasiNilai(double nilai) {
        if (Double.isNaN(nilai) || Double.isInfinite(nilai) || nilai < 0 || nilai > 100) {
            throw new IllegalArgumentException("Nilai harus berada di antara 0 dan 100.");
        }
    }

    // Method perhitungan: menghitung nilai akhir berbobot.
    public double hitungNilaiAkhir() {
        return (nilaiTugas * 0.30) + (nilaiUTS * 0.30) + (nilaiUAS * 0.40);
    }

    // Method penentu status: menentukan kelulusan mahasiswa.
    public String tentukanStatus() {
        return hitungNilaiAkhir() >= 60 ? "LULUS" : "TIDAK LULUS";
    }

    // Method tampilan: mencetak data dan hasil mahasiswa.
    public void tampilkanData() {
        System.out.println("NIM          : " + nim);
        System.out.println("Nama         : " + nama);
        System.out.println("Jurusan      : " + jurusan);
        System.out.println("Fakultas     : " + fakultas);
        System.out.println("Nilai Tugas  : " + nilaiTugas);
        System.out.println("Nilai Kuis   : " + nilaiKuis);
        System.out.println("Nilai Projek : " + nilaiProjek);
        System.out.println("Nilai UTS    : " + nilaiUTS);
        System.out.println("Nilai UAS    : " + nilaiUAS);
        System.out.printf("Nilai Akhir  : %.2f%n", hitungNilaiAkhir());
        System.out.println("Status       : " + tentukanStatus());
    }

    // Method utama: menerima input dan menjalankan program.
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            System.out.print("Masukkan NIM: ");
            String nim = scanner.nextLine();

            System.out.print("Masukkan nama: ");
            String nama = scanner.nextLine();

            System.out.print("Masukkan jurusan: ");
            String jurusan = scanner.nextLine();

            System.out.print("Masukkan fakultas: ");
            String fakultas = scanner.nextLine();

            System.out.print("Masukkan nilai tugas: ");
            double nilaiTugas = scanner.nextDouble();

            System.out.print("Masukkan nilai kuis: ");
            double nilaiKuis = scanner.nextDouble();

            System.out.print("Masukkan nilai projek: ");
            double nilaiProjek = scanner.nextDouble();

            System.out.print("Masukkan nilai UTS: ");
            double nilaiUTS = scanner.nextDouble();

            System.out.print("Masukkan nilai UAS: ");
            double nilaiUAS = scanner.nextDouble();

            Mahasiswa mahasiswa = new Mahasiswa(nim, nama, jurusan, fakultas,
                    nilaiTugas, nilaiKuis, nilaiProjek, nilaiUTS, nilaiUAS);
            mahasiswa.tampilkanData();
        }
    }
}
