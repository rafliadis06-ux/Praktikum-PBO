# Kesimpulan Program KUIS2

## Soal 1 — Suara Hewan (`SuaraHewan.java`)

Program ini menampilkan suara hewan berdasarkan pilihan pengguna, yaitu kucing atau anjing. Kelas abstrak `Hewan` menjadi dasar bagi kedua jenis hewan, dan masing-masing kelas memberikan implementasi suara yang berbeda melalui overriding metode `suara()`. Program ini menerapkan abstraksi dan polimorfisme, serta menangani pilihan yang tidak tersedia dan input yang bukan angka.

## Soal 2 — Tarif Parkir (`TarifParkir.java`)

Program ini menghitung biaya parkir berdasarkan jenis kendaraan dan lama parkir. Kelas `Motor`, `Mobil`, dan `Bus` mewarisi kelas abstrak `Kendaraan`, yang menyimpan jenis kendaraan dan tarif per jam. Tarif tiap kendaraan digunakan untuk menghitung total biaya, lalu hasilnya ditampilkan sebagai struk. Program juga memvalidasi pilihan kendaraan dan lama parkir serta meminta pengguna memasukkan ulang data jika transaksi belum berhasil.

## Soal 3 — Ekspedisi (`Ekspedisi.java`)

Program ini mengelola transaksi pengiriman dengan layanan Reguler, Express, dan Express Premium. Kelas layanan mewarisi kelas abstrak `Pengiriman` dan menerapkan perhitungan biaya sesuai tarif per kilogram serta biaya tambahan masing-masing layanan. Berat barang dibatasi dari 1 hingga 50 kg. Program menampilkan struk untuk transaksi yang berhasil, menangani input atau pilihan layanan yang tidak valid, serta merangkum jumlah transaksi berhasil dan total pendapatan saat pengguna keluar.
