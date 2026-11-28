import java.util.Scanner;

public class HitungPrismaSegitiga {
    public static void main(String[] args) {
        // --- DEKLARASI & INISIALISASI OBJEK SCANNER ---
        Scanner input = new Scanner(System.in);
        
        System.out.println("=== PROGRAM MENGHITUNG PRISMA SEGITIGA ===");
        
        // --- DEKLARASI VARIABEL & INPUT DATA ---
        System.out.print("Masukkan alas segitiga (a): ");
        double alasSegitiga = input.nextDouble();
        
        System.out.print("Masukkan tinggi segitiga (t): ");
        double tinggiSegitiga = input.nextDouble();
        
        System.out.print("Masukkan sisi miring segitiga (s): ");
        double sisiMiring = input.nextDouble();
        
        System.out.print("Masukkan tinggi prisma (tp): ");
        double tinggiPrisma = input.nextDouble();
        
        // --- EKSPRESI & OPERATOR ---
        // 1. Menghitung luas alas segitiga (0.5 * alas * tinggi)
        double luasAlas = 0.5 * alasSegitiga * tinggiSegitiga;
        
        // 2. Menghitung keliling alas segitiga (alas + alas + sisi miring, asumsi segitiga sama kaki/siku-siku)
        // Atau kita pakai Math method untuk menjumlahkan
        double kelilingAlas = alasSegitiga + alasSegitiga + sisiMiring;
        
        // 3. Menghitung Luas Permukaan Prisma: (2 * luas alas) + (keliling alas * tinggi prisma)
        double luasPermukaan = (2 * luasAlas) + (kelilingAlas * tinggiPrisma);
        
        // 4. Menghitung Volume Prisma: luas alas * tinggi prisma
        // Menggunakan Math.multiplyExact() atau operasi kali standar
        double volume = luasAlas * tinggiPrisma;
        
        // --- MENAMPILKAN HASIL ---
        System.out.println("\n----------------------------------------");
        System.out.printf("Luas Alas Prisma    : %.2f\n", luasAlas);
        System.out.printf("Keliling Alas Prisma: %.2f\n", kelilingAlas);
        System.out.printf("Luas Permukaan      : %.2f\n", luasPermukaan);
        System.out.printf("Volume Prisma       : %.2f\n", volume);
        System.out.println("----------------------------------------");
        
        input.close();
    }
}