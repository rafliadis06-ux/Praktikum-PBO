package KUIS2;

import java.util.InputMismatchException;
import java.util.Scanner;

abstract class Hewan {
    public abstract String suara();
}

class Kucing extends Hewan {
    @Override
    public String suara() {
        return "Meong meong";
    }
}

class Anjing extends Hewan {
    @Override
    public String suara() {
        return "Guk guk";
    }
}

public class SuaraHewan {
    public static void main(String[] args) {
        try (Scanner input = new Scanner(System.in)) {
            System.out.println("1. Kucing");
            System.out.println("2. Anjing");
            System.out.print("Masukkan pilihan : ");

            try {
                int pilihan = input.nextInt();
                Hewan hewan;
                String namaHewan;

                if (pilihan == 1) {
                    hewan = new Kucing();
                    namaHewan = "Kucing";
                } else if (pilihan == 2) {
                    hewan = new Anjing();
                    namaHewan = "Anjing";
                } else {
                    System.out.println("Pilihan hewan tidak tersedia.");
                    return;
                }

                System.out.println("Hewan yang dipilih : " + namaHewan);
                System.out.println("Suara hewan : " + hewan.suara());
            } catch (InputMismatchException e) {
                System.out.println("Terjadi kesalahan!");
                System.out.println("Input harus berupa angka.");
            }
        }
    }
}