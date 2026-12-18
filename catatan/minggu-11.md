# Catatan Minggu 11: Persistensi Data: DAO dan JDBC

## Yang saya kerjakan
- Melengkapi `JdbcAsetDAO` dengan operasi `simpan`, `cariByKode`, `semua`, `perbarui`, dan `hapus` memakai `PreparedStatement` serta try-with-resources.
- Melengkapi `JdbcPeminjamanDAO` untuk menyimpan peminjaman, membaca kembali lewat JOIN tabel `peminjam`, memuat aset melalui `AsetDAO`, dan memperbarui status.
- Memetakan baris tabel `aset` menjadi `Ruang`, `Laptop`, atau `AlatLab` lewat `AsetFactory`, lalu mengisi status dan kondisi dari kolom database.
- Menjalankan seluruh tes sampai minggu 11 dan memverifikasi perilaku DAO dengan harness H2 sementara di luar repo karena PostgreSQL/Docker tidak tersedia di mesin lokal.

## Keputusan desain
- Hierarki aset tetap disimpan dalam satu tabel `aset` (skema tidak diubah): kolom `jenis` memilih subclass, kolom khusus yang tidak dipakai diisi `NULL`. Detail alasannya ada di `docs/asumsi.md` A-06.
- `JdbcPeminjamanDAO` tidak menambah data `peminjam`; peminjam sudah harus ada dan diambil dengan JOIN, sedangkan aset dimuat lewat `AsetDAO` yang disuntikkan. Lihat A-07.
- Kode aset ganda tidak dicek dengan query terpisah, melainkan ditolak oleh `PRIMARY KEY` database; `SQLException` yang dihasilkan dibungkus `DataAksesException`. Lihat A-08.
- Semua SQL ditulis sebagai konstanta di dalam kelas DAO menggunakan placeholder `?`; tidak ada penggabungan string dengan input pengguna.

## Kendala
- Docker tidak terpasang dan variabel `DB_URL` tidak diatur, sehingga 10 tes `Minggu11DaoTest` otomatis dilewati di lokal. Sebagai gantinya, saya menjalankan harness Java sementara memakai H2 in-memory (tidak ditambahkan ke `pom.xml` dan tidak masuk repo) untuk menguji simpan-baca, duplikat, injeksi SQL, pembaruan, penghapusan, dan peminjaman; semuanya lulus.
- Perlu memastikan kolom yang tidak relevan untuk suatu jenis aset dikirim sebagai `NULL` eksplisit dengan tipe JDBC yang benar agar skema tetap konsisten.

## Penggunaan AI
- Alat yang dipakai: anti gravity
- Bagian yang dibantu AI: draf kedua kelas DAO, penjelasan pemetaan baris database ke `AsetFactory`.
- Prompt utama:
  1. "bantu saya pahami # Minggu 11: Persistensi Data: DAO dan JDBC ..." (teks tugas lengkap yang diberikan).
  2. "Implementasikan `JdbcAsetDAO` dan `JdbcPeminjamanDAO` dengan PreparedStatement, try-with-resources, AsetFactory, dan bungkus SQLException dengan DataAksesException."
  3. "Bantu verifikasi logika DAO tanpa PostgreSQL memakai harness H2 sementara di luar repo."
- Yang saya ubah atau tolak dari saran AI, dan alasannya:
  - Menolak `Statement` atau penggabungan string SQL karena aturan pasti dan risiko injeksi; semua query memakai placeholder `?`.
  - Menolak menambahkan dependensi H2 ke `pom.xml` karena skema produksi memakai PostgreSQL dan CI sudah menyediakan database; harness hanya dipakai untuk verifikasi lokal.
  - Menolak `INSERT` otomatis ke tabel `peminjam` meski itu membuat DAO lebih longgar, karena kontrak menyatakan peminjam dan aset harus sudah ada.
  - Menolak membangun objek aset langsung di `JdbcPeminjamanDAO`; aset tetap dimuat lewat `AsetDAO` agar aturan pembuatan objek tidak diduplikasi.
- Satu hal yang saya pahami lebih baik sekarang: try-with-resources menutup `Connection`, `PreparedStatement`, dan `ResultSet` bahkan saat exception, sementara `AsetFactory` memisahkan cara membaca baris database dari cara memilih subclass aset.
