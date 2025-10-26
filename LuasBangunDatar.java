import java.util.Scanner;

public class LuasBangunDatar {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int pilih;
        double luas;

        System.out.println("=== MENU LUAS BANGUN DATAR ===");
        System.out.println("1. Persegi");
        System.out.println("2. Segitiga");
        System.out.println("3. Lingkaran");
        System.out.println("4. Trapesium");
        System.out.println("5. Layang-layang");
        System.out.print("Pilih menu: ");
        pilih = input.nextInt();

        switch (pilih) {
            case 1:
                System.out.print("Sisi: ");
                double s = input.nextDouble();
                luas = s * s;
                break;
            case 2:
                System.out.print("Alas: ");
                double a = input.nextDouble();
                System.out.print("Tinggi: ");
                double t = input.nextDouble();
                luas = 0.5 * a * t;
                break;
            case 3:
                System.out.print("Jari-jari: ");
                double r = input.nextDouble();
                luas = 3.14 * r * r;
                break;
            case 4:
                System.out.print("Sisi Atas: ");
                double sa = input.nextDouble();
                System.out.print("Sisi Bawah: ");
                double sb = input.nextDouble();
                System.out.print("Tinggi: ");
                double tinggi = input.nextDouble();
                luas = 0.5 * (sa + sb) * tinggi;
                break;
            case 5:
                System.out.print("Diagonal 1: ");
                double d1 = input.nextDouble();
                System.out.print("Diagonal 2: ");
                double d2 = input.nextDouble();
                luas = 0.5 * d1 * d2;
                break;
            default:
                System.out.println("Pilihan tidak ada!");
                return;
        }

        System.out.println("Luas = " + luas);
    }
}
