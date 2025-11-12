1. Ubah statement pada langkah nomor 5 menjadi seperti berikut ini:
Jalankan program. Apakah terjadi perubahan? Mengapa demikian?
2. Apa yang dimaksud dengan kondisi: i < nilaiAkhir.length?
3. Ubah statement pada langkah nomor 6 menjadi seperti berikut ini, sehingga program
hanya menampilkan nilai Mahasiswa yang lulus saja (yaitu mahasiswa yang memiliki nilai > 70):
4. Jalankan program dan jelaskan alur program!
Modifikasi program agar menampilkan status kelulusan semua mahasiswa berdasarkan nilai, yaitu dengan menampilkan status mana mahasiswa yang lulus dan tidak lulus, seperti ilustrasi output berikut

Jawaban:
1. Tidak ada perubahan berarti, karena cuma cara penulisan atau tampilan saja yang diubah — logika dasarnya tetap sama.
2. i < nilaiAkhir.length artinya perulangan berjalan selama i masih lebih kecil dari jumlah elemen array nilaiAkhir.
3. if (nilai[i] > 70) {
    System.out.println("Nilai akhir ke-" + i + " adalah " + nilai[i]);
}
Maka hanya nilai > 70 yang ditampilkan.