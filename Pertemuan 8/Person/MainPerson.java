// Super Class
class Person {
    String nama;
    int umur;

    public void perkenalan() {
        System.out.println("Halo, nama saya " + nama + " dan umur saya " + umur + " tahun.");
    }
}

// Sub Class 1
class Student extends Person {
    String nim = "20250803003";
    String jurusan = "Sistem Informasi";

    public void infoMahasiswa() {
        System.out.println("Status  : Mahasiswa");
        System.out.println("NIM     : " + nim);
        System.out.println("Jurusan : " + jurusan);
    }
}

// Sub Class 2
class Teacher extends Person {
    String nidn = "224081103";
    String mataKuliah = "Database";

    public void infoDosen() {
        System.out.println("Status      : Dosen");
        System.out.println("NIDN        : " + nidn);
        System.out.println("Mata Kuliah : " + mataKuliah);
    }
}

// Main Class
public class MainPerson {
    public static void main(String[] args) {
        Student mhs = new Student();
        mhs.nama = "Rafli Adi Saputra";
        mhs.umur = 20;
        mhs.perkenalan();
        mhs.infoMahasiswa();

        System.out.println("--------------------------------");

        Teacher dsn = new Teacher();
        dsn.nama = "Ibu Ranny Meilisa, S.Kom., M.Pd.T";
        dsn.umur = 36;
        dsn.perkenalan();
        dsn.infoDosen();
    }
}