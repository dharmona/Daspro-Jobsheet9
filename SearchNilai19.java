public class SearchNilai19 {
    public static void main(String[] args) {
        int arrNilai[] = {78, 89, 45, 23, 67, 90, 88, 76, 55, 99};
        int key = 67;
        int hasil = 0;

        for (int i = 0; i < arrNilai.length; i++) {
            if (arrNilai[i] == key) {
                hasil = i;
                break;
            }
        }

        System.out.println();
        System.out.println("Nilai " + key + " ditemukan pada index ke-" + hasil);
        System.out.println();
    }
}
