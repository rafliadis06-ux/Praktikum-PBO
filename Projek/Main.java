package Projek;

import Projek.Main;

/**
 * Titik awal aplikasi perpustakaan.
 */
// INHERITANCE: Main mewarisi KomponenPerpustakaan, yang mewarisi Perpustakaan.
public class Main extends KomponenPerpustakaan {

    // FUNCTION AND PARAMETER: konstruktor tanpa parameter memanggil konstruktor induk.
    public Main() {
        // Memanggil konstruktor kelas induk.
        super();
    }

    // FUNCTION AND PARAMETER: main menerima argumen command-line sebagai parameter String[].
    // MEMORY MANAGEMENT: MenuPerpustakaan dan objek pendukungnya dialokasikan di heap.
    public static void main(String[] args) {

        MenuPerpustakaan menu = new MenuPerpustakaan();

        try {
            menu.jalankan();
        } finally {
            menu.tutup();
        }
    }
}
