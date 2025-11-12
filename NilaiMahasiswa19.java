import java.util.Scanner;

public class NilaiMahasiswa19 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Masukkan banyaknya nilai mahasiswa: ");
        int n = sc.nextInt();

        int[] nilai = new int[n];
        int total = 0;
        int max, min;

        // input nilai
        for (int i = 0; i < n; i++) {
            System.out.print("Masukkan nilai mahasiswa ke-" + (i + 1) + ": ");
            nilai[i] = sc.nextInt();
            total += nilai[i];
        }

        // tampilkan semua nilai
        System.out.println("\nDaftar nilai yang dimasukkan:");
        for (int i = 0; i < n; i++) {
            System.out.println("Nilai mahasiswa ke-" + (i + 1) + ": " + nilai[i]);
        }

        // inisialisasi awal
        max = nilai[0];
        min = nilai[0];

        // cari nilai tertinggi dan terendah
        for (int i = 1; i < n; i++) {
            if (nilai[i] > max) max = nilai[i];
            if (nilai[i] < min) min = nilai[i];
        }

        double rata2 = (double) total / n;

        System.out.println("\nRata-rata nilai mahasiswa: " + rata2);
        System.out.println("Nilai tertinggi: " + max);
        System.out.println("Nilai terendah: " + min);

        sc.close();
    }
}
