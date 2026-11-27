import java.util.Scanner;

public class Bilangan {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int bilangan1, bilangan2;

        System.out.print("Masukkan bilangan pertama: ");
        bilangan1 = input.nextInt();

        System.out.print("Masukkan bilangan kedua: ");
        bilangan2 = input.nextInt();

        if (bilangan1 > bilangan2) {
            System.out.println("Bilangan terbesar adalah: " + bilangan1);
        } else if (bilangan2 > bilangan1) {
            System.out.println("Bilangan terbesar adalah: " + bilangan2);
        } else {
            System.out.println("Kedua bilangan sama besar.");
        }

        input.close();
    }
}