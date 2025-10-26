import java.util.Scanner;

public class ProgramKasir {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        double totalBelanja, bayar, diskon = 0;

        System.out.print("Apakah memiliki kartu member? (y/n): ");
        char member = in.next().charAt(0);

        System.out.print("Masukkan total belanja: Rp ");
        totalBelanja = in.nextDouble();

        if (member == 'y' || member == 'Y') {
            if (totalBelanja > 500000) diskon = 50000;
            else if (totalBelanja > 100000) diskon = 15000;
        } else {
            if (totalBelanja > 100000) diskon = 10000;
        }

        bayar = totalBelanja - diskon;

        System.out.print("Masukkan uang pembayaran: Rp ");
        double uang = in.nextDouble();

        double kembalian = uang - bayar;

        System.out.println("\nTotal Belanja : Rp " + totalBelanja);
        System.out.println("Diskon        : Rp " + diskon);
        System.out.println("Total Bayar   : Rp " + bayar);
        System.out.println("Kembalian     : Rp " + kembalian);
    }
}