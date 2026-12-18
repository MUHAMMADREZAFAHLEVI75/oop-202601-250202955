# Asumsi dan Keputusan Desain

Isi bagian ini sendiri. Satu entri per keputusan. Dinilai dari kejelasan alasan dan konsistensi dengan kode dan tes Anda,
bukan dari jawaban "benar".

Format tiap entri:

```
## A-NN: judul singkat
- Pertanyaan: ...
- Keputusan: ...
- Alasan: ...
- Dampak ke kode: ... (kelas/metode)
- Tes yang membuktikan: ... (nama tes di folder mahasiswa/)
```

## Aturan ambigu dari docs/aturan-bisnis.md

Salin setiap pertanyaan ambigu (nomor 1 sampai 7) ke sini dan jawab. Contoh:

## A-01: batas waktu bentrok
- Pertanyaan: 09:00-11:00 dan 11:00-13:00 pada aset yang sama bentrok atau tidak?
- Keputusan: (isi)
- Alasan: (isi)
- Dampak ke kode: (isi)
- Tes yang membuktikan: (isi)

## Asumsi lain

Tambahkan di sini keputusan lain yang Anda ambil: rumus denda progresif, perubahan skema database, format error API, dan seterusnya.

## A-01: normalisasi kode dan nama aset
- Pertanyaan: Apakah kode dan nama aset di-trim dan/atau diubah menjadi huruf besar?
- Keputusan: Kode dan nama di-trim (spasi awal/akhir dibuang), tetapi huruf besar/kecil tidak diubah.
- Alasan: Spasi di awal/akhir hampir pasti kesalahan input dan dapat membuat kode yang sama terlihat berbeda. Kapitalisasi dipertahankan agar kode seperti `LP-01` tetap sama dengan data sumber.
- Dampak ke kode: `Aset.validasiTeks` dipakai oleh konstruktor `Aset` dan `Aset.setNama`.
- Tes yang membuktikan: `AsetNormalisasiTest` di `core/src/test/java/id/ac/upb/asetpinjam/mahasiswa/`.

## A-02: rumus denda progresif
- Pertanyaan: Bagaimana denda progresif dihitung untuk keterlambatan lebih dari satu minggu?
- Keputusan: Denda = denda flat + (denda flat x 25% x jumlah blok 7 hari penuh), dengan blok dihitung memakai pembagian bulat `hariTerlambat / 7`.
- Alasan: Tambahan per minggu mudah dijelaskan, tetap 0 pada hari ke-0, tidak pernah lebih murah dari denda flat, dan tidak pernah turun saat hari bertambah. Pada hari ke-30 (4 blok penuh) denda menjadi 2x denda flat sehingga keterlambatan panjang benar-benar lebih berat.
- Dampak ke kode: `DendaProgresif.hitung` memakai `aset.hitungDenda(hariTerlambat)` sebagai denda flat.
- Tes yang membuktikan: `DendaProgresifTest` di `core/src/test/java/id/ac/upb/asetpinjam/mahasiswa/`.

## A-03: batas waktu bentrok
- Pertanyaan: 09:00-11:00 dan 11:00-13:00 pada aset yang sama bentrok atau tidak?
- Keputusan: Tidak bentrok. Rentang peminjaman diperlakukan setengah terbuka `[mulai, selesai)`, sehingga waktu selesai boleh sama dengan waktu mulai peminjaman berikutnya.
- Alasan: Aset langsung tersedia lagi tepat saat peminjaman sebelumnya selesai. Aturan ini konsisten untuk kedua arah (selesai lama = mulai baru maupun selesai baru = mulai lama), mudah dijelaskan, dan mencegah bentrok palsu pada jadwal yang bersambung.
- Dampak ke kode: `JadwalPeminjaman.bentrok` memakai syarat tumpang tindih `baru.mulai < lama.selesai && lama.mulai < baru.selesai`.
- Tes yang membuktikan: `BatasBentrokTest` di `core/src/test/java/id/ac/upb/asetpinjam/mahasiswa/`.

## A-04: DIAJUKAN dalam kuota laptop
- Pertanyaan: Apakah peminjaman berstatus DIAJUKAN dihitung dalam kuota laptop?
- Keputusan: Tidak. Kuota hanya menghitung laptop berstatus DISETUJUI atau DIPINJAM milik peminjam yang sama.
- Alasan: DIAJUKAN belum tentu disetujui, sehingga belum dianggap memegang laptop. Aturan ini juga konsisten dengan aturan pasti yang hanya menyebut DISETUJUI dan DIPINJAM. Pengajuan yang belum disetujui tetap dicegah bentrok pada aset yang sama.
- Dampak ke kode: `JadwalPeminjaman.jumlahLaptopAktif` memfilter status DISETUJUI atau DIPINJAM.
- Tes yang membuktikan: `KuotaJadwalTest.pengajuanBerstatusDiajukanTidakMenghitungKuota`.

## A-05: DITOLAK dan DIBATALKAN terhadap jadwal
- Pertanyaan: Apakah peminjaman berstatus DITOLAK atau DIBATALKAN masih menempati jadwal?
- Keputusan: Tidak. Keduanya tidak lagi dianggap menempati jadwal aset, sehingga pengajuan lain pada aset dan waktu yang sama boleh dilakukan.
- Alasan: Peminjaman yang ditolak atau dibatalkan tidak akan dilaksanakan, jadi tidak masuk akal jika terus memblokir aset. Status aktif lain (DIAJUKAN, DISETUJUI, DIPINJAM, TERLAMBAT, DIKEMBALIKAN) tetap menempati jadwal.
- Dampak ke kode: `JadwalPeminjaman.bentrok` melewati peminjaman yang tidak lolos `menempatiJadwal`.
- Tes yang membuktikan: `KuotaJadwalTest.peminjamanDitolakTidakMenempatiJadwal`, `KuotaJadwalTest.peminjamanDibatalkanTidakMenempatiJadwal`, dan `KuotaJadwalTest.peminjamanDisetujuiMasihMenempatiJadwal`.

## A-06: pemetaan hierarki aset ke satu tabel
- Pertanyaan: Bagaimana `Ruang`, `Laptop`, dan `AlatLab` disimpan dalam satu tabel `aset`?
- Keputusan: Skema tidak diubah. Kolom `jenis` menyimpan nama enum, kolom `kapasitas` dipakai `Ruang`, `spesifikasi` dan `nomor_inventaris` dipakai `Laptop`, serta `laboratorium` dan `tingkat_risiko` dipakai `AlatLab`; kolom yang tidak relevan diisi `NULL`. Saat dibaca, `jenis` menentukan urutan atribut untuk `AsetFactory`, lalu `status` dan `kondisi` diisi setelah objek terbentuk.
- Alasan: Satu tabel dengan kolom opsional menghindari join tambahan dan tetap kompatibel dengan kunci asing di tabel `peminjaman`. `AsetFactory` tetap menjadi satu-satunya tempat pembuatan objek, sehingga aturan minggu 10 tidak diduplikasi di DAO.
- Dampak ke kode: `JdbcAsetDAO.simpan` mengisi kolom sesuai `instanceof` subclass; `JdbcAsetDAO.dariBaris` memilih atribut berdasarkan `JenisAset` sebelum memanggil `AsetFactory.buat`.
- Tes yang membuktikan: `Minggu11DaoTest.simpanLaluCariRuang`, `Minggu11DaoTest.simpanLaluCariLaptop`, dan `Minggu11DaoTest.semuaMengembalikanSemuaAset`.

## A-07: peminjam dan aset pada peminjaman
- Pertanyaan: Apakah `JdbcPeminjamanDAO` boleh membuat data peminjam atau aset baru saat menyimpan peminjaman?
- Keputusan: Tidak. DAO hanya menyisipkan baris `peminjaman`; peminjam diambil dari tabel `peminjam` melalui JOIN, sedangkan aset dimuat lewat `AsetDAO` yang diberikan lewat konstruktor.
- Alasan: Kontrak `PeminjamanDAO.simpan` menyatakan peminjam dan aset harus sudah ada. DAO tidak boleh diam-diam mengubah master data atau membangun objek aset dengan cara selain factory.
- Dampak ke kode: `JdbcPeminjamanDAO.simpan`, `JdbcPeminjamanDAO.cariById`, dan penggunaan `setStatusDariPenyimpanan` saat memuat status.
- Tes yang membuktikan: `Minggu11DaoTest.peminjamanDisimpanDanDibacaKembali` dan `Minggu11DaoTest.perbaruiStatusPeminjaman`.

## A-08: kode aset ganda
- Pertanyaan: Bagaimana cara menolak kode aset ganda tanpa kondisi race antara pengecekan dan penyimpanan?
- Keputusan: Tidak melakukan `SELECT` pendahulu; `PRIMARY KEY` pada `aset.kode` yang menolak duplikat, dan `SQLException` yang dihasilkan dibungkus menjadi `DataAksesException`.
- Alasan: Pengecekan terpisah tetap bisa tertimpa transaksi lain, sedangkan constraint database bersifat atomik dan berlaku juga untuk akses di luar DAO.
- Dampak ke kode: blok `catch (SQLException e)` pada `JdbcAsetDAO.simpan`.
- Tes yang membuktikan: `Minggu11DaoTest.kodeGandaMelemparDataAksesException`.
