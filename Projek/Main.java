package Projek;

import Projek.Main;

/**
 * Titik awal aplikasi perpustakaan.
 */
// INHERITANCE: Main mewarisi KomponenPerpustakaan, yang mewarisi Perpustakaan.
public class Main extends KomponenPerpustakaan {

    public Main() {
        // Memanggil konstruktor kelas induk.
        super();
    }

    public static void main(String[] args) {

        MenuPerpustakaan menu = new MenuPerpustakaan();

        try {
            menu.jalankan();
        } finally {
            menu.tutup();
        }
    }
}
