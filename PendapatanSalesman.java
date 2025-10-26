import java.util.Scanner;

public class PendapatanSalesman {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan total penjualan hari ini: Rp ");
        double jual = input.nextDouble();

        double jasa = 0, komisi = 0;

        if (jual <= 2000000) {
            jasa = 100000;
            komisi = 0.10 * jual;
        } else if (jual <= 5000000) {
            jasa = 200000;
            komisi = 0.15 * jual;
        } else {
            jasa = 300000;
            komisi = 0.20 * jual;
        }

        System.out.println("Jasa: Rp " + jasa);
        System.out.println("Komisi: Rp " + komisi);
        System.out.println("Total Pendapatan: Rp " + (jasa + komisi));
    }
}
