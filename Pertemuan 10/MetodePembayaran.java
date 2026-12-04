import java.text.NumberFormat;
import java.util.Locale;

public abstract class MetodePembayaran {

    protected String namaPengguna;

    public MetodePembayaran(String namaPengguna) {
        this.namaPengguna = namaPengguna;
    }

    public abstract void prosesPembayaran(double jumlah);

    protected String formatJumlah(double jumlah) {
        NumberFormat format = NumberFormat.getNumberInstance(Locale.forLanguageTag("id-ID"));
        format.setMinimumFractionDigits(0);
        format.setMaximumFractionDigits(2);
        return "Rp" + format.format(jumlah);
    }

    public void tampilkanPengguna() {
        System.out.println("Nama Pengguna: " + namaPengguna);
    }
}

