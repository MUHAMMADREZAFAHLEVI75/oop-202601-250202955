# Catatan Minggu 09: Exception Handling

## Yang saya kerjakan
- Mengisi pesan pada `PeminjamanBentrokException`, `KuotaHabisException`, dan `StatusTidakSahException`.
- Melengkapi `Peminjaman.ubahStatus` sesuai daftar perpindahan status pada `docs/aturan-bisnis.md`.
- Melengkapi `JadwalPeminjaman.ajukan` agar memeriksa bentrok dan kuota laptop sebelum menambah data.
- Menambahkan tes keputusan minggu 9 di `core/src/test/java/id/ac/upb/asetpinjam/mahasiswa/KuotaJadwalTest.java` dan mencatat keputusannya di `docs/asumsi.md` (A-04 dan A-05).

## Keputusan desain
- Status hanya diubah setelah perpindahan dinyatakan sah. Jika tidak sah, `StatusTidakSahException` dilempar sebelum field `status` disentuh, sehingga status lama tetap konsisten.
- `ajukan` memeriksa bentrok lebih dulu, lalu kuota, dan baru menambahkan peminjaman. Jika salah satu pemeriksaan gagal, daftar tidak berubah.
- DIAJUKAN tidak dihitung dalam kuota karena pengajuan belum tentu disetujui. Kuota hanya menghitung laptop berstatus DISETUJUI atau DIPINJAM milik peminjam yang sama.
- DITOLAK dan DIBATALKAN tidak lagi menempati jadwal, karena peminjaman tersebut tidak akan dilaksanakan. Status lain tetap menempati jadwal agar aset tidak dipesan ganda.

## Kendala
- Memastikan pemeriksaan kuota hanya berlaku untuk laptop dan hanya menghitung status aktif yang benar. Saya memisahkan perhitungan ini ke metode `jumlahLaptopAktif` agar mudah dibaca dan diuji.
- Menjaga agar kegagalan validasi tidak meninggalkan perubahan sebagian pada objek atau jadwal. Semua pemeriksaan dilakukan sebelum data ditambahkan atau status diubah.

## Penggunaan AI
- Alat yang dipakai: anti gravity
- Bagian yang dibantu AI: membantu menyusun implementasi exception, `ubahStatus`, `ajukan`, dan tes keputusan.
- Prompt utama: "membantu menyusun implementasi dan tes Minggu 9 tentang exception handling."
- Yang saya ubah atau tolak dari saran AI, dan alasannya: saya menetapkan sendiri keputusan DIAJUKAN tidak dihitung kuota serta DITOLAK/DIBATALKAN tidak menempati jadwal, lalu menyesuaikannya dengan tes dan catatan asumsi.
- Satu hal yang saya pahami lebih baik sekarang: validasi harus dilakukan sebelum mengubah keadaan agar objek tetap konsisten ketika terjadi kegagalan.
