# Catatan Minggu 12: REST API Dasar dengan Spring Boot

## Yang saya kerjakan
- Mengimplementasikan `AsetService` untuk membuat, mengambil, menampilkan daftar, dan menghapus aset melalui `AsetRepository` (InMemory).
- Mengimplementasikan `AsetController` agar endpoint `POST/GET/GET/{kode}/DELETE /api/aset` mengembalikan status HTTP sesuai kontrak (201, 200, 404, 204) tanpa logika bisnis di controller.
- Memetakan `AsetRequest` ke pembuatan objek domain menggunakan `AsetFactory` dari modul core, lalu mengembalikan respons JSON lewat `AsetResponse`.
- Menambahkan handler `AsetTidakDitemukanException -> 404` di `GlobalExceptionHandler` agar kasus aset tidak ditemukan menghasilkan respons error yang sesuai.

## Keputusan desain
- Pemetaan atribut `AsetRequest` ke `AsetFactory` dibuat berdasarkan `jenis`: `RUANG` memakai `kapasitas` (dikonversi ke string; jika null tetap diteruskan), `LAPTOP` memakai `spesifikasi` dan `nomorInventaris`, `ALAT_LAB` memakai `laboratorium` dan `tingkatRisiko`.
- Validasi/penolakan input tidak valid (mis. atribut null/salah) tidak ditangani manual di service, tetapi dibiarkan mengikuti aturan `AsetFactory` agar pembuatan objek tetap satu pintu.
- Controller hanya mendelegasikan ke service; pengecekan "ada/tidak ada" aset dilakukan di service agar pemetaan HTTP tetap tipis.

## Kendala
- `GlobalExceptionHandler` masih kosong sehingga exception "tidak ditemukan" perlu dipetakan eksplisit ke HTTP 404 agar kontrak endpoint terpenuhi.
- Saat menjalankan uji di lokal, tes Minggu 11 ter-skip karena `DB_URL` tidak diset; ini sesuai kondisi environment (`@EnabledIfEnvironmentVariable`) dan bukan kegagalan implementasi Minggu 12.

## Penggunaan AI
- Alat yang dipakai: anti gravity
- Bagian yang dibantu AI: `AsetService`, `AsetController`, dan `GlobalExceptionHandler` (menjelaskan).
- Prompt utama: (1) "bantu saya pahami. ... Minggu 12 REST API Dasar dengan Spring Boot" beserta aturan pasti/tes; (2) "lihat panduan docs\\panduan\\05-setting-postgresql-docker-dan-jdbc-minggu-11.md" (sebagai konteks repositori); (3).
- Yang saya ubah atau tolak dari saran AI, dan alasannya: Saya memverifikasi kode terhadap `Minggu12AsetApiTest` dan menjalankan `.\scripts\uji.ps1 -Minggu 12` untuk memastikan status HTTP/JSON sesuai kontrak; tidak ada commit yang dibuat sesuai permintaan.
- Satu hal yang saya pahami lebih baik sekarang: Pemisahan controller-service-repository membuat controller fokus pada kontrak HTTP, sementara aturan pembuatan objek domain tetap terpusat di factory/service.
