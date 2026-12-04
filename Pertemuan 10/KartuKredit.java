public class KartuKredit extends MetodePembayaran {

    public KartuKredit(String namaPengguna) {
        super(namaPengguna);
    }

    @Override
    public void prosesPembayaran(double jumlah) {
        System.out.println("Metode: Kartu Kredit");
        System.out.println("Provider: VISA");
        System.out.println("Jumlah Pembayaran: " + formatJumlah(jumlah));
        System.out.println("Status: Pembayaran berhasil!");
    }
}

