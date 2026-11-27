import java.util.Scanner;

public class Diskon {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        double pembelian;
        double diskon;
        double totalBayar;

        System.out.print("Masukkan jumlah pembelian: Rp ");
        pembelian = input.nextDouble();

        if (pembelian >= 500000) {
            diskon = 0.10;
        } else if (pembelian >= 250000) {
            diskon = 0.05;
        } else {
            diskon = 0;
        }

        totalBayar = pembelian - (pembelian * diskon);

        System.out.println("Jumlah pembelian: Rp" + pembelian);
        System.out.println("Diskon: " + (diskon * 100) + "%");
        System.out.println("Total pembayaran: Rp" + totalBayar);

        input.close();
    }
}