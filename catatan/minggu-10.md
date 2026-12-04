# Catatan Minggu 10: Design Pattern dan Testing

## Yang saya kerjakan
- Mengimplementasikan `AsetFactory.buat` agar membuat `Ruang`, `Laptop`, atau `AlatLab` sesuai `JenisAset` dan urutan atribut yang ditentukan.
- Menambahkan validasi pada factory untuk `jenis`/`atribut` null, jumlah atribut yang salah, kapasitas yang bukan angka valid, dan `tingkatRisiko` enum yang tidak valid dengan `IllegalArgumentException`.
- Melengkapi `LayananDenda` agar menerima `AturanDenda` lewat konstruktor (dependency injection), menolak strategi null, dan mendelegasikan perhitungan denda ke strategi tersebut.
- Memastikan tes mahasiswa yang sudah ada mencukupi syarat minimal 8 tes dan mencakup keputusan bentrok batas waktu di `docs/asumsi.md` (A-03).

## Keputusan desain
- `AsetFactory` dijadikan satu pintu pembuatan aset dengan `switch` pada `JenisAset`, supaya pemilihan subclass tidak tersebar di kode pemanggil.
- Validasi bentuk input (jumlah/format atribut) dilakukan di factory, sedangkan validasi domain tetap dipertahankan di konstruktor model (`Ruang`, `Laptop`, `AlatLab`, `Aset`) agar aturan tetap konsisten dari jalur mana pun objek dibuat.
- `LayananDenda` menyimpan strategi sebagai field `final` dan tidak membuat strategi sendiri, sehingga aturan denda bisa diganti (flat/progresif/lambda) tanpa mengubah kelas konteks.

## Kendala
- Perlu membedakan validasi yang menjadi tanggung jawab factory dan yang sudah ditangani model agar tidak duplikatif tetapi tetap memenuhi aturan tes.
- Memastikan pesan/jenis exception tetap `IllegalArgumentException` untuk semua masukan tidak valid sesuai spesifikasi tugas.

## Penggunaan AI
- Alat yang dipakai: anti gravity
- Bagian yang dibantu AI: membantu menjelaskan `AsetFactory` dan `LayananDenda`, lalu menjalankan verifikasi tes minggu 10.
- Prompt utama: "bnatu saya pahami # Minggu 10: Design Pattern dan Testing ..." (instruksi tugas minggu 10).
- Yang saya ubah atau tolak dari saran AI, dan alasannya: saya memeriksa ulang bahwa tes mahasiswa yang sudah ada sudah memenuhi syarat minimal 8 dan sudah mencakup keputusan bentrok A-03, jadi tidak menambah tes duplikat.
- Satu hal yang saya pahami lebih baik sekarang: Factory memusatkan pembuatan objek, sedangkan Strategy memungkinkan perilaku (aturan denda) diganti lewat injeksi tanpa mengubah kelas pemakai.
