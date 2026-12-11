Soal 1 — Tebak Output (try, catch, finally)
Jawaban:

Berdasarkan potongan kode program yang diberikan, output yang akan ditampilkan pada console adalah sebagai berikut:
A
C
D
E
Penjelasan:

Pada awal program, terdapat sebuah array bernama angka yang berisi tiga elemen, yaitu 10, 20, dan 30. Dalam Java, indeks array dimulai dari angka 0 sehingga ketiga elemen tersebut masing-masing berada pada indeks 0, 1, dan 2.
Ketika program menjalankan perintah System.out.println("A");, karakter A akan langsung ditampilkan pada console. Selanjutnya, program mencoba mengakses elemen array menggunakan angka[3]. Namun, indeks tersebut tidak tersedia karena array hanya memiliki indeks 0 sampai 2.
Kondisi tersebut menyebabkan terjadinya exception dengan jenis ArrayIndexOutOfBoundsException. Ketika exception terjadi, proses eksekusi pada blok try akan langsung dihentikan dan program berpindah menuju blok catch yang sesuai untuk menangani kesalahan tersebut. Oleh karena itu, perintah yang mencetak karakter B tidak sempat dijalankan.
Setelah exception berhasil ditangani oleh blok catch, program tetap menjalankan blok finally dan menampilkan karakter D. Hal ini karena blok finally digunakan untuk menjalankan perintah yang tetap dieksekusi setelah proses try-catch selesai.
Terakhir, setelah seluruh blok exception handling selesai dijalankan, program melanjutkan eksekusi ke perintah berikutnya di luar blok tersebut dan menampilkan karakter E.

Soal 2 — Identifikasi Jenis Exception
Jawaban:

Berdasarkan empat potongan kode yang diberikan, terdapat beberapa jenis exception yang dapat terjadi ketika program Java dijalankan. Setiap exception mempunyai penyebab yang berbeda, bergantung pada kesalahan yang dilakukan dalam proses eksekusi program.
No.	Potongan kode	Jenis Exception
1	int hasil = 15 / 0;	ArithmeticException
2	String nama = null; System.out.println(nama.length());	NullPointerException
3	int nilai = Integer.parseInt("sepuluh");	NumberFormatException
4	int[] data = {1, 2}; System.out.println(data[5]);	ArrayIndexOutOfBoundsException

Penjelasan:
1. ArithmeticException
Exception ini terjadi ketika program melakukan operasi aritmatika yang tidak diperbolehkan. Pada potongan kode pertama, terdapat operasi pembagian bilangan bulat dengan angka nol, yaitu 15 / 0. Dalam Java, pembagian bilangan bulat dengan nol tidak diperbolehkan sehingga menghasilkan ArithmeticException.
2. NullPointerException
Exception ini terjadi ketika program mencoba mengakses method atau properti dari sebuah variabel yang tidak menunjuk pada objek apa pun atau bernilai null. Pada potongan kode kedua, variabel nama diberikan nilai null, tetapi program tetap mencoba memanggil method length(). Akibatnya, Java menghasilkan NullPointerException.
3. NumberFormatException
Exception ini terjadi ketika program mencoba mengonversi sebuah teks menjadi tipe data angka, tetapi teks tersebut tidak memiliki format angka yang valid. Pada potongan kode ketiga, method Integer.parseInt("sepuluh") digunakan untuk mengubah teks menjadi bilangan bulat. Karena kata "sepuluh" bukan representasi angka yang dapat dikonversi secara langsung, program menghasilkan NumberFormatException.
4. ArrayIndexOutOfBoundsException
Exception ini terjadi ketika program mencoba mengakses indeks array yang berada di luar batas ukuran array. Pada potongan kode keempat, array data hanya memiliki dua elemen dengan indeks 0 dan 1. Namun, program mencoba mengakses indeks 5 sehingga menghasilkan ArrayIndexOutOfBoundsException.

Soal 3 — Cari dan Perbaiki Bug (Debugging)
Jawaban:

Berdasarkan kode program yang diberikan, terdapat dua kesalahan yang perlu diperbaiki agar program dapat berjalan sesuai dengan tujuan yang diharapkan. Program tersebut sebenarnya bertujuan untuk meminta pengguna memasukkan umur dalam bentuk angka secara berulang sampai mendapatkan input yang valid. Namun, terdapat kesalahan pada urutan penanganan exception dan proses pembersihan input ketika terjadi kesalahan.
Penjelasan kesalahan:
1. Urutan penggunaan blok catch tidak tepat.
Pada kode awal, catch (Exception e) diletakkan sebelum catch (InputMismatchException e). Hal tersebut menyebabkan kesalahan karena InputMismatchException merupakan turunan dari class Exception.
Dalam Java, exception yang lebih spesifik harus ditangani terlebih dahulu sebelum exception yang lebih umum. Jika catch (Exception e) diletakkan di awal, seluruh exception yang merupakan turunannya akan ditangkap oleh blok tersebut. Akibatnya, blok catch (InputMismatchException e) menjadi tidak dapat dijangkau (unreachable code) dan program tidak dapat dikompilasi.

2. Input yang tidak valid tidak dibersihkan dari Scanner.
Pada kode awal, ketika pengguna memasukkan input berupa teks seperti abc, program akan mengalami InputMismatchException karena method nextInt() hanya dapat membaca input berupa bilangan bulat.
Namun, input yang salah tersebut masih tertinggal di dalam buffer Scanner. Apabila program kembali mengulang proses input tanpa membersihkan input sebelumnya, kesalahan yang sama akan terus terjadi.
Untuk mengatasi masalah tersebut, perlu ditambahkan perintah sc.nextLine() di dalam blok catch. Perintah tersebut digunakan untuk membaca dan membuang sisa input yang tidak valid sehingga pengguna dapat memasukkan data baru pada percobaan berikutnya.
Kode program setelah diperbaiki:

import java.util.Scanner;
import java.util.InputMismatchException;

public class soal3 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        while (true) {
            try {
                System.out.print("Masukkan umur: ");
                int umur = sc.nextInt();

                System.out.println("Umur: " + umur);

                break;

            } catch (InputMismatchException e) {
                System.out.println("Harus berupa angka!");

                sc.nextLine();
            }
        }

        sc.close();
    }
}
Hasil/Output:

Masukkan umur: abc
Harus berupa angka!
Masukkan umur: 20
Umur: 20

Pada program yang telah diperbaiki, terdapat perulangan while (true) yang digunakan agar pengguna dapat memasukkan umur secara berulang sampai input berhasil diproses.
Ketika program dijalankan, pengguna diminta memasukkan umur melalui Scanner dengan menggunakan method nextInt(). Apabila pengguna memasukkan angka yang valid, nilai tersebut akan disimpan ke dalam variabel umur dan ditampilkan melalui console.
Setelah umur berhasil dimasukkan, perintah break digunakan untuk menghentikan perulangan karena proses input sudah berhasil dilakukan.
Sebaliknya, apabila pengguna memasukkan teks atau karakter yang bukan angka, program akan menghasilkan InputMismatchException. Exception tersebut kemudian ditangani oleh blok catch yang menampilkan pesan "Harus berupa angka!". Selanjutnya, sc.nextLine() digunakan untuk membersihkan input yang sebelumnya tidak valid agar pengguna dapat mencoba kembali.

Soal 4 — Penggunaan throw dan throws
Jawaban:

Pada soal ini, diminta untuk membuat sebuah method bernama tarikSaldo() yang berfungsi untuk melakukan proses penarikan saldo. Method tersebut memiliki dua parameter, yaitu saldo sebagai jumlah saldo yang tersedia dan jumlah sebagai nominal uang yang ingin ditarik.
Dalam proses penarikan saldo, terdapat beberapa kondisi yang harus diperiksa terlebih dahulu. Apabila jumlah penarikan kurang dari atau sama dengan nol, program harus menghasilkan exception dengan pesan "Jumlah penarikan harus lebih dari 0". Selanjutnya, apabila jumlah penarikan lebih besar daripada saldo yang tersedia, program harus menghasilkan exception dengan pesan "Saldo tidak mencukupi".
Namun, apabila jumlah penarikan memenuhi kedua ketentuan tersebut, program akan menampilkan pesan bahwa penarikan berhasil beserta sisa saldo setelah transaksi dilakukan.

Kode program:
public class soal4 {

    public static void tarikSaldo(int saldo, int jumlah)
            throws Exception {

        if (jumlah <= 0) {

            throw new Exception(
                "Jumlah penarikan harus lebih dari 0"
            );

        } else if (jumlah > saldo) {

            throw new Exception(
                "Saldo tidak mencukupi"
            );

        } else {

            System.out.println(
                "Penarikan berhasil. Sisa saldo: "
                + (saldo - jumlah)
            );

        }
    }

    public static void main(String[] args) {

        try {

            tarikSaldo(50000, 100000);

        } catch (Exception e) {

            System.out.println(
                "Error: " + e.getMessage()
            );

        }
    }
}

Hasil/Output:
Error: Saldo tidak mencukupi

Penjelasan program:
Pada program tersebut, terdapat method tarikSaldo() yang menggunakan parameter saldo dan jumlah dengan tipe data integer. Method tersebut juga menggunakan keyword throws Exception untuk mendeklarasikan bahwa method dapat menghasilkan exception yang perlu ditangani oleh bagian pemanggilnya.
Di dalam method tarikSaldo(), terdapat percabangan if-else yang digunakan untuk memeriksa kondisi penarikan saldo. Kondisi pertama memeriksa apakah jumlah penarikan kurang dari atau sama dengan nol. Jika kondisi tersebut terpenuhi, program akan menjalankan throw new Exception() dengan pesan kesalahan yang telah ditentukan.
Selanjutnya, kondisi kedua memeriksa apakah jumlah penarikan lebih besar daripada saldo yang tersedia. Jika kondisi tersebut terpenuhi, program kembali melempar exception dengan pesan "Saldo tidak mencukupi".
Apabila kedua kondisi tersebut tidak terpenuhi, berarti jumlah penarikan dapat dilakukan. Program kemudian menghitung sisa saldo dengan mengurangi saldo awal menggunakan jumlah penarikan dan menampilkan hasilnya melalui System.out.println().
Pada bagian main(), method tarikSaldo() dipanggil menggunakan nilai saldo sebesar 50.000 dan jumlah penarikan sebesar 100.000. Karena jumlah penarikan lebih besar daripada saldo yang tersedia, program menghasilkan exception.
Exception tersebut kemudian ditangani oleh blok catch (Exception e). Di dalam blok tersebut, digunakan method e.getMessage() untuk mengambil dan menampilkan pesan kesalahan yang sebelumnya diberikan melalui throw.

Perbedaan throw dan throws:
Dalam Java, throw dan throws memiliki fungsi yang berbeda meskipun keduanya berkaitan dengan exception handling.
Penjelasan:
throw:	Digunakan untuk melempar exception secara langsung ketika suatu kondisi tertentu terpenuhi.
throws:	Digunakan pada deklarasi method untuk memberitahukan bahwa method tersebut dapat menghasilkan exception.

Soal 5 — Praktik Ngoding (Multi-catch + Loop + finally)
Jawaban:

Pada soal ini, diminta untuk membuat program Java sederhana yang dapat melakukan operasi pembagian terhadap dua bilangan bulat yang dimasukkan oleh pengguna melalui Scanner.
Program harus mampu menangani dua jenis kesalahan, yaitu ketika pengguna memasukkan input yang bukan berupa angka dan ketika pengguna mencoba melakukan pembagian dengan angka nol.
Untuk menangani kedua kesalahan tersebut, digunakan exception handling dengan blok try-catch. Selain itu, program juga menggunakan perulangan while (true) agar pengguna dapat mengulangi proses input sampai operasi pembagian berhasil dilakukan.
Selanjutnya, blok finally digunakan untuk menampilkan pesan "--- Proses pengecekan selesai ---" pada setiap percobaan, baik ketika terjadi kesalahan maupun ketika proses pembagian berhasil.

Kode program:

import java.util.Scanner;
import java.util.InputMismatchException;

public class soal5 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        while (true) {

            try {

                System.out.print("Masukkan bilangan a: ");
                int a = sc.nextInt();

                System.out.print("Masukkan bilangan b: ");
                int b = sc.nextInt();

                int hasil = a / b;

                System.out.println(
                    "Hasil pembagian: " + hasil
                );

                break;

            } catch (InputMismatchException e) {

                System.out.println(
                    "Error: Input harus berupa angka!"
                );

                sc.nextLine();

            } catch (ArithmeticException e) {

                System.out.println(
                    "Error: Tidak dapat membagi dengan nol!"
                );

            } finally {

                System.out.println(
                    "--- Proses pengecekan selesai ---"
                );

            }
        }

        sc.close();
    }
}

Contoh pengujian program:

Untuk memastikan bahwa program dapat menangani berbagai kondisi kesalahan, dilakukan beberapa pengujian dengan memasukkan input yang berbeda.
1. Pengujian dengan input bukan angka
Masukkan bilangan a: abc
Error: Input harus berupa angka!
--- Proses pengecekan selesai ---

Pada pengujian pertama, pengguna memasukkan teks abc ketika program meminta bilangan pertama. Karena program menggunakan method nextInt(), input tersebut tidak dapat dikonversi menjadi bilangan bulat sehingga menghasilkan InputMismatchException.
Exception tersebut kemudian ditangani oleh blok catch (InputMismatchException e) yang menampilkan pesan bahwa input harus berupa angka. Setelah itu, sc.nextLine() digunakan untuk membersihkan input yang tidak valid sehingga pengguna dapat melakukan percobaan kembali.

2. Pengujian dengan pembagi bernilai nol
Masukkan bilangan a: 20
Masukkan bilangan b: 0
Error: Tidak dapat membagi dengan nol!
--- Proses pengecekan selesai ---

Pada pengujian kedua, pengguna memasukkan bilangan pertama sebesar 20 dan bilangan kedua sebesar 0. Ketika program menjalankan operasi pembagian a / b, terjadi ArithmeticException karena pembagian bilangan bulat dengan nol tidak diperbolehkan dalam Java.
Kesalahan tersebut kemudian ditangani oleh blok catch (ArithmeticException e) yang menampilkan pesan bahwa program tidak dapat melakukan pembagian dengan nol.

3. Pengujian dengan input yang valid
Masukkan bilangan a: 20
Masukkan bilangan b: 5
Hasil pembagian: 4
--- Proses pengecekan selesai ---

Pada pengujian ketiga, pengguna memasukkan bilangan pertama sebesar 20 dan bilangan kedua sebesar 5. Karena kedua input merupakan bilangan bulat yang valid dan pembagi tidak bernilai nol, program dapat melakukan operasi pembagian dengan benar.
Hasil pembagian kemudian ditampilkan melalui console dengan nilai 4. Setelah itu, perintah break dijalankan untuk menghentikan perulangan karena proses pembagian telah berhasil dilakukan.

Penjelasan komponen program:
Scanner:	Digunakan untuk menerima input bilangan dari pengguna.
while (true):	Membuat program terus mengulang proses input sampai pembagian berhasil.
try:	Menjalankan proses input dan operasi pembagian yang berpotensi menghasilkan exception.
catch (InputMismatchException e):	Menangani kesalahan ketika pengguna memasukkan data yang bukan berupa angka.
catch (ArithmeticException e):	Menangani kesalahan ketika pengguna melakukan pembagian dengan angka nol.
finally:	Menampilkan pesan bahwa proses pengecekan telah selesai pada setiap percobaan.
break:	Menghentikan perulangan ketika operasi pembagian berhasil dilakukan.
sc.close():	Menutup Scanner setelah proses input selesai.

Kesimpulan:

Berdasarkan program yang telah dibuat, dapat diketahui bahwa exception handling sangat membantu dalam menangani berbagai kesalahan yang mungkin terjadi ketika program dijalankan. Dengan menggunakan try-catch, program dapat memberikan pesan kesalahan yang sesuai dengan kondisi yang terjadi, sehingga tidak langsung berhenti ketika pengguna memasukkan data yang tidak valid.
Selain itu, penggunaan while (true) memungkinkan pengguna untuk mencoba kembali sampai mendapatkan hasil pembagian yang benar. Sementara itu, blok finally memastikan bahwa pesan pengecekan tetap ditampilkan pada setiap percobaan, baik ketika program mengalami exception maupun ketika proses pembagian berhasil.
