public class EWallet extends MetodePembayaran {

    public EWallet(String namaPengguna) {
        super(namaPengguna);
    }

    @Override
    public void prosesPembayaran(double jumlah) {
        System.out.println("Metode: E-Wallet");
        System.out.println("Provider: DANA");
        System.out.println("Jumlah Pembayaran: " + formatJumlah(jumlah));
        System.out.println("Status: Pembayaran berhasil!");
    }
}
