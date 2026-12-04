public class TransferBank extends MetodePembayaran {

    public TransferBank(String namaPengguna) {
        super(namaPengguna);
    }

    @Override
    public void prosesPembayaran(double jumlah) {
        System.out.println("Metode: Transfer Bank");
        System.out.println("Bank: BCA");
        System.out.println("Jumlah Pembayaran: " + formatJumlah(jumlah));
        System.out.println("Status: Pembayaran berhasil!");
    }
}
