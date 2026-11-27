// Super Class
class Fruits {
    String kategori = "Buah Segar";

    public void infoVitamin() {
        System.out.println("Mengandung banyak vitamin dan serat yang baik untuk tubuh.");
    }
}

// Sub Class 1
class Apple extends Fruits {
    String warna = "Merah";
    String rasa = "Manis sedikit asam";

    public void tampilkanApel() {
        System.out.println("Nama Buah : Apel");
        System.out.println("Kategori  : " + kategori);
        System.out.println("Warna     : " + warna);
        System.out.println("Rasa      : " + rasa);
    }
}

// Sub Class 2
class Banana extends Fruits {
    String warna = "Kuning";
    String rasa = "Manis legit";

    public void tampilkanPisang() {
        System.out.println("Nama Buah : Pisang");
        System.out.println("Kategori  : " + kategori);
        System.out.println("Warna     : " + warna);
        System.out.println("Rasa      : " + rasa);
    }
}

// Main Class
public class MainFruits {
    public static void main(String[] args) {
        Apple apel = new Apple();
        apel.tampilkanApel();
        apel.infoVitamin();
        
        System.out.println("--------------------------------");

        Banana pisang = new Banana();
        pisang.tampilkanPisang();
        pisang.infoVitamin();
    }
}