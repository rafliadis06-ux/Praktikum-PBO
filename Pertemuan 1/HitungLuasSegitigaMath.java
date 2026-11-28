import java.util.Scanner;

public class HitungLuasSegitigaMath {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        System.out.println("=== PROGRAM LUAS SEGITIGA ===");
        System.out.print("Masukkan panjang sisi A: ");
        double a = input.nextDouble();
        
        System.out.print("Masukkan panjang sisi B: ");
        double b = input.nextDouble();
        
        System.out.print("Masukkan panjang sisi C: ");
        double c = input.nextDouble();
        
        // Menghitung setengah keliling (s)
        double s = (a + b + c) / 2.0;
        
        // Menggunakan Math.sqrt() untuk menghitung akar kuadrat dari hasil perkalian s*(s-a)*(s-b)*(s-c)
        double luas = Math.sqrt(s * (s - a) * (s - b) * (s - c));
        
        // Menampilkan hasil
        System.out.println("\n----------------------------------------");
        System.out.printf("Setengah keliling (s) : %.2f\n", s);
        System.out.printf("Luas segitiga         : %.2f\n", luas);
        System.out.println("----------------------------------------");
        
        input.close();
    }
}
