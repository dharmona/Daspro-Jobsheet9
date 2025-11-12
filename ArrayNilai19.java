import java.util.Scanner;

public class ArrayNilai19 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] nilai = new int[10];

        for (int i = 0; i < 10; i++) {
            System.out.print("Masukkan nilai akhir ke-" + i + ": ");
            nilai[i] = sc.nextInt();
        }

        for (int i = 0; i < 10; i++) {
            if (nilai[i] > 70) {
                System.out.println("Nilai ke-" + i + " = " + nilai[i] + " (Lulus)");
            } else {
                System.out.println("Nilai ke-" + i + " = " + nilai[i] + " (Tidak Lulus)");
            }
        }

        sc.close();
    }
}
