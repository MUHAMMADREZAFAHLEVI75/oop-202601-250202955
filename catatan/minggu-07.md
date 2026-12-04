# Catatan Minggu 07: Koleksi

## Yang saya kerjakan
- Melengkapi `JadwalPeminjaman.bentrok`, `semuaUrutMulai`, `perAset`, dan `hapus`.
- Menambahkan tes keputusan batas waktu di `core/src/test/java/id/ac/upb/asetpinjam/mahasiswa/BatasBentrokTest.java`.
- Mencatat keputusan batas waktu dan struktur data di `docs/asumsi.md` (A-03).

## Keputusan desain
- Batas waktu memakai rentang setengah terbuka `[mulai, selesai)`. Jadi peminjaman 09:00-11:00 dan 11:00-13:00 pada aset yang sama tidak bentrok, karena aset sudah bebas tepat pukul 11:00. Keputusan ini berlaku untuk kedua arah dan diuji di `BatasBentrokTest`.
- Struktur data internal tetap `List<Peminjaman>` saja, sama seperti field yang disediakan. Jumlah jadwal di memori tidak besar, sehingga pencarian linear pada `bentrok` dan `hapus` masih sederhana dan cukup cepat. Saya tidak menambah `Map`/`Set` indeks karena harus selalu disinkronkan dengan daftar utama; `Map` hanya dibentuk sementara di `perAset`, sedangkan `semuaUrutMulai` menyalin daftar lalu mengurutkannya dengan `Comparator.comparing(Peminjaman::getMulai)`. Dengan begitu hanya ada satu sumber data dan tidak ada indeks yang bisa basi.
- Perbandingan aset memakai `getKode()`, bukan identitas objek, karena dua objek aset berbeda bisa merujuk kode aset yang sama.

## Kendala
- Menentukan arti "bentrok" saat waktu selesai sama dengan waktu mulai. Saya memilih rentang setengah terbuka agar jadwal bersambung tidak dianggap bentrok, lalu menuliskannya di tes dan catatan asumsi supaya konsisten.
- Memastikan `perAset` mempertahankan urutan kemunculan kelompok dan isi daftar. Saya memakai `LinkedHashMap` dan `computeIfAbsent` agar hasilnya deterministik.

## Penggunaan AI
- Alat yang dipakai: cuma menggunakan chat gpt
- Bagian yang dibantu AI: simulasi implementasi `bentrok`, `semuaUrutMulai`, `perAset`, `hapus`, tes `BatasBentrokTest`, dan draf catatan.
- Prompt utama: "bantu saya memahami minggu-07" dengan lampiran tugas Minggu 7 tentang koleksi dan `JadwalPeminjaman`.
- Yang saya ubah atau tolak dari saran AI, dan alasannya: saya menetapkan sendiri batas waktu sebagai rentang setengah terbuka agar jadwal bersambung tidak bentrok, dan mempertahankan `List` sebagai satu-satunya sumber data daripada menambah indeks `Map`/`Set` yang berisiko basi.
- Satu hal yang saya pahami lebih baik sekarang: pemilihan struktur data harus mempertimbangkan kebutuhan sinkronisasi; `Map` sementara untuk pengelompokan lebih aman daripada indeks permanen yang harus dijaga konsisten.
