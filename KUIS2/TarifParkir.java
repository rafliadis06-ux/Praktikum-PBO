package KUIS2;

import java.util.InputMismatchException;
import java.util.Scanner;

abstract class Kendaraan {
    private final String jenisKendaraan;
    private final int tarifPerJam;

    protected Kendaraan(String jenisKendaraan, int tarifPerJam) {
        this.jenisKendaraan = jenisKendaraan;
        this.tarifPerJam = tarifPerJam;
    }

    public String getJenisKendaraan() {
        return jenisKendaraan;
    }

    public int getTarifPerJam() {
        return tarifPerJam;
    }

    public abstract int hitungBiaya(int jam);
}

class Motor extends Kendaraan {
    public Motor() {
        super("Motor", 2000);
    }

    @Override
    public int hitungBiaya(int jam) {
        return getTarifPerJam() * jam;
    }
}

class Mobil extends Kendaraan {
    public Mobil() {
        super("Mobil", 5000);
    }

    @Override
    public int hitungBiaya(int jam) {
        return getTarifPerJam() * jam;
    }
}

class Bus extends Kendaraan {
    public Bus() {
        super("Bus", 10000);
    }

    @Override
    public int hitungBiaya(int jam) {
        return getTarifPerJam() * jam;
    }
}

public class TarifParkir {
    public static void main(String[] args) {
        try (Scanner input = new Scanner(System.in)) {
            boolean transaksiBerhasil = false;

            while (!transaksiBerhasil) {
                try {
                System.out.println("1. Motor");
                System.out.println("2. Mobil");
                System.out.println("3. Bus");
                System.out.print("Pilih jenis kendaraan : ");
                int pilihan = input.nextInt();

                Kendaraan kendaraan;
                if (pilihan == 1) {
                    kendaraan = new Motor();
                } else if (pilihan == 2) {
                    kendaraan = new Mobil();
                } else if (pilihan == 3) {
                    kendaraan = new Bus();
                } else {
                    throw new IllegalArgumentException("Pilihan tidak tersedia.");
                }

                System.out.print("Masukkan lama parkir : ");
                int jam = input.nextInt();
                if (jam <= 0) {
                    throw new IllegalArgumentException("Lama parkir harus lebih dari 0.");
                }

                int totalBiaya = kendaraan.hitungBiaya(jam);
                System.out.println();
                System.out.println("===== STRUK PARKIR =====");
                System.out.println("Jenis kendaraan : " + kendaraan.getJenisKendaraan());
                System.out.println("Tarif per jam : Rp" + kendaraan.getTarifPerJam());
                System.out.println("Lama parkir : " + jam + " jam");
                System.out.println("Total biaya : Rp" + totalBiaya);
                transaksiBerhasil = true;
            } catch (InputMismatchException e) {
                System.out.println("Input harus berupa angka.");
                input.nextLine();
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
            } finally {
                System.out.println("Proses pengecekan parkir selesai.");
            }

            if (!transaksiBerhasil) {
                System.out.println("Silakan masukkan kembali data.");
            }
        }
    }
}
}