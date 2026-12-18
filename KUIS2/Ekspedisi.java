package KUIS2;

import java.util.InputMismatchException;
import java.util.Scanner;

abstract class Pengiriman {
    private final String namaLayanan;
    private final int tarifPerKg;
    private int berat;

    protected Pengiriman(String namaLayanan, int tarifPerKg) {
        this.namaLayanan = namaLayanan;
        this.tarifPerKg = tarifPerKg;
    }

    public String getNamaLayanan() {
        return namaLayanan;
    }

    public int getTarifPerKg() {
        return tarifPerKg;
    }

    public int getBerat() {
        return berat;
    }

    public int getBiayaTambahan() {
        return 0;
    }

    protected void validasiBerat(int berat) throws Exception {
        if (berat < 1) {
            throw new Exception("Berat barang harus minimal 1 kg.");
        }
        if (berat > 50) {
            throw new Exception("Berat barang tidak boleh lebih dari 50 kg.");
        }
        this.berat = berat;
    }

    public abstract int hitungBiaya(int berat) throws Exception;
}

class Reguler extends Pengiriman {
    public Reguler() {
        super("Reguler", 10000);
    }

    @Override
    public int hitungBiaya(int berat) throws Exception {
        validasiBerat(berat);
        return getTarifPerKg() * berat;
    }
}

class Express extends Pengiriman {
    public Express() {
        super("Express", 20000);
    }

    @Override
    public int getBiayaTambahan() {
        return 5000;
    }

    @Override
    public int hitungBiaya(int berat) throws Exception {
        validasiBerat(berat);
        return getTarifPerKg() * berat + 5000;
    }
}

class ExpressPremium extends Express {
    public ExpressPremium() {
        super();
    }

    @Override
    public String getNamaLayanan() {
        return "Express Premium";
    }

    @Override
    public int getBiayaTambahan() {
        return 15000;
    }

    @Override
    public int hitungBiaya(int berat) throws Exception {
        return super.hitungBiaya(berat) + 10000;
    }
}

public class Ekspedisi {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        Pengiriman[] layanan = {
            new Reguler(),
            new Express(),
            new ExpressPremium()
        };
        int jumlahTransaksi = 0;
        long totalPendapatan = 0;
        boolean keluar = false;

        while (!keluar) {
            System.out.println("1. Reguler  2. Express");
            System.out.println("3. Express Premium  0. Keluar");
            System.out.print("Pilih layanan : ");

            boolean transaksiDimulai = true;
            boolean membacaBerat = false;
            try {
                int pilihan = input.nextInt();
                if (pilihan == 0) {
                    keluar = true;
                    transaksiDimulai = false;
                    continue;
                }

                Pengiriman pengiriman = layanan[pilihan - 1];
                input.nextLine();
                System.out.print("Nama pelanggan : ");
                String namaPelanggan = input.nextLine();
                System.out.print("Berat barang : ");
                membacaBerat = true;
                int berat = input.nextInt();
                int biaya = pengiriman.hitungBiaya(berat);

                System.out.println();
                System.out.println("===== STRUK PENGIRIMAN =====");
                System.out.println("Nama pelanggan : " + namaPelanggan);
                System.out.println("Jenis layanan : " + pengiriman.getNamaLayanan());
                System.out.println("Berat barang : " + pengiriman.getBerat() + " kg");
                System.out.println("Tarif per kg : Rp" + pengiriman.getTarifPerKg());
                System.out.println("Biaya tambahan : Rp" + pengiriman.getBiayaTambahan());
                System.out.println("Total biaya : Rp" + biaya);
                System.out.println("Transaksi berhasil.");

                jumlahTransaksi++;
                totalPendapatan += biaya;
            } catch (InputMismatchException e) {
                if (membacaBerat) {
                    System.out.println("Berat barang harus berupa bilangan bulat.");
                } else {
                    System.out.println("Pilihan layanan harus berupa bilangan bulat.");
                }
                input.nextLine();
                System.out.println("Transaksi gagal.");
            } catch (ArrayIndexOutOfBoundsException e) {
                System.out.println("Pilihan layanan tidak tersedia.");
                System.out.println("Transaksi gagal.");
            } catch (Exception e) {
                System.out.println(e.getMessage());
                System.out.println("Transaksi gagal.");
            } finally {
                if (transaksiDimulai) {
                    System.out.println("Proses transaksi selesai.");
                }
            }
        }

        input.close();
        System.out.println("Jumlah transaksi berhasil : " + jumlahTransaksi);
        System.out.println("Total pendapatan : Rp" + totalPendapatan);
        System.out.println("Terima kasih. Program selesai.");
    }
}