import java.util.Scanner;

public class PemesananKafe19 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Masukkan jumlah pesanan: ");
        int n = sc.nextInt();
        sc.nextLine(); // buang newline

        String[] namaPesanan = new String[n];
        double[] hargaPesanan = new double[n];
        double total = 0;

        // input pesanan
        for (int i = 0; i < n; i++) {
            System.out.print("Masukkan nama makanan/minuman ke-" + (i + 1) + ": ");
            namaPesanan[i] = sc.nextLine();
            System.out.print("Masukkan harga " + namaPesanan[i] + ": ");
            hargaPesanan[i] = sc.nextDouble();
            sc.nextLine(); // buang newline

            total += hargaPesanan[i];
            System.out.println();
        }

        // tampilkan daftar pesanan
        System.out.println("\n===== DAFTAR PESANAN =====");
        for (int i = 0; i < n; i++) {
            System.out.println((i + 1) + ". " + namaPesanan[i] + " - Rp " + hargaPesanan[i]);
        }

        System.out.println("===========================");
        System.out.println("Total biaya pesanan: Rp " + total);

        sc.close();
    }
}
