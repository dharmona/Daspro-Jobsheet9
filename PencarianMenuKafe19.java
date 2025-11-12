import java.util.Scanner;

public class PencarianMenuKafe19 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // daftar menu yang sudah tersedia di kafe
        String[] menu = {
            "Nasi Goreng",
            "Mie Goreng",
            "Roti Bakar",
            "Kentang Goreng",
            "Teh Tarik",
            "Cappucino",
            "Chocolate Ice"
        };

        // tampilkan daftar menu
        System.out.println("=== Daftar Menu Kafe ===");
        for (int i = 0; i < menu.length; i++) {
            System.out.println((i + 1) + ". " + menu[i]);
        }

        // input nama makanan yang ingin dicari
        System.out.print("\nMasukkan nama makanan yang ingin dicari: ");
        String cari = sc.nextLine();

        // linear search
        boolean ditemukan = false;
        int posisi = -1;

        for (int i = 0; i < menu.length; i++) {
            if (menu[i].equalsIgnoreCase(cari)) { // abaikan huruf besar/kecil
                ditemukan = true;
                posisi = i;
                break;
            }
        }

        // hasil pencarian
        if (ditemukan) {
            System.out.println("\n" + menu[posisi] + " tersedia di menu (urutan ke-" + (posisi + 1) + ").");
        } else {
            System.out.println("\nMaaf, " + cari + " tidak ada di menu kafe.");
        }

        sc.close();
    }
}
