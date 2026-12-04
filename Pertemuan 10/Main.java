public class Main {

    public static void main(String[] args) {

        // Membuat objek transaksi
        MetodePembayaran pembayaran1 =
            new TransferBank("Rafli");

        MetodePembayaran pembayaran2 =
            new EWallet("Rafli");

        MetodePembayaran pembayaran3 =
            new KartuKredit("Rafli");

        // Menampilkan transaksi pertama
        System.out.println("================================");
        System.out.println("   SISTEM PEMBAYARAN E-COMMERCE");
        System.out.println("================================");

        pembayaran1.tampilkanPengguna();
        pembayaran1.prosesPembayaran(250000);

        System.out.println("--------------------------------");

        pembayaran2.tampilkanPengguna();
        pembayaran2.prosesPembayaran(150000);

        System.out.println("--------------------------------");

        pembayaran3.tampilkanPengguna();
        pembayaran3.prosesPembayaran(500000);

        System.out.println("================================");
        System.out.println("   SEMUA TRANSAKSI SELESAI");
        System.out.println("================================");
    }
}

