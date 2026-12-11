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