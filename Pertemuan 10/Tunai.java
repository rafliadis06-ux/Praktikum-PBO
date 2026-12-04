public class Tunai extends MetodePembayaran {

    public Tunai(String namaPengguna) {
        super(namaPengguna);
    }

    @Override
    public void prosesPembayaran(double jumlah) {
        System.out.println("Metode: Tunai");
        System.out.println("Jumlah Pembayaran: " + formatJumlah(jumlah));
        System.out.println("Status: Pembayaran berhasil!");
    }
}

