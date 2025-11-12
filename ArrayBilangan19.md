1. Jika isi masing-masing elemen array bil diubah dengan angka 5.0, 12867, 7.5, 2000000. Apa yang terjadi? Mengapa bisa demikian?
2. Modifikasi kode program di atas dengan melakukan inisialisasi elemen array sekaligus pada saat deklarasi array. 
3. Ubah statement pada langkah No 4 menjadi seperti berikut
Apa keluaran dari program? Jelaskan maksud dari statement tersebut.
4. Jika kondisi pada statement for-loop di atas diubah menjadi: i <= 4, apa keluaran
dari program? Mengapa demikian?

Jawaban:
1. Error, karena ada nilai desimal (5.0, 7.5) dan angka terlalu besar (2000000 masih bisa, tapi 12867 juga oke). Tipe int nggak bisa simpan desimal.
2. int[] bil = {19, 29, 39, 49};
3. Maksudnya program mencetak tiap elemen array satu per satu.
4. Kalau i <= 4, akan error (ArrayIndexOutOfBoundsException), karena array cuma punya indeks 0–3, tapi program mencoba akses bil[4].