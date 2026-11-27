import java.util.Scanner;

public class quiz {

    // ATTRIBUTE
    double alas;
    double tinggi;
    double panjang;
    double lebar;
    double jariJari;

    // CONSTRUCTOR
    public quiz() {
        alas = 0;
        tinggi = 0;
        panjang = 0;
        lebar = 0;
        jariJari = 0;
    }

    // METHOD
    public double luasSegitiga() {
        return 0.5 * alas * tinggi;
    }

    public double luasPersegiPanjang() {
        return panjang * lebar;
    }

    public double kelilingLingkaran() {
        return 2 * Math.PI * jariJari;
    }

    // MAIN METHOD
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        // OBJECT
        quiz bangun = new quiz();

        System.out.print("Masukkan alas segitiga: ");
        bangun.alas = input.nextDouble();

        System.out.print("Masukkan tinggi segitiga: ");
        bangun.tinggi = input.nextDouble();

        System.out.println("Luas Segitiga = "
                + bangun.luasSegitiga());

        System.out.print("\nMasukkan panjang persegi panjang: ");
        bangun.panjang = input.nextDouble();

        System.out.print("Masukkan lebar persegi panjang: ");
        bangun.lebar = input.nextDouble();

        System.out.println("Luas Persegi Panjang = "
                + bangun.luasPersegiPanjang());

        System.out.print("\nMasukkan jari-jari lingkaran: ");
        bangun.jariJari = input.nextDouble();

        System.out.println("Keliling Lingkaran = "
                + bangun.kelilingLingkaran());

        input.close();
    }
}