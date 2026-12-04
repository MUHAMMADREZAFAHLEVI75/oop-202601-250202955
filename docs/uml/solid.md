# Penerapan Prinsip SOLID

## 1. Single Responsibility Principle (SRP)
Setiap kelas punya tanggung jawab yang terpisah dan jelas.
- `Aset` dan turunannya (`Ruang`, `Laptop`, `AlatLab`) di paket `id.ac.upb.asetpinjam.model` bertanggung jawab menyimpan data aset, validasi dasar, serta perhitungan denda sesuai jenis.
- `KatalogAset` di `id.ac.upb.asetpinjam.katalog` hanya mengelola koleksi aset di memori (tambah, lihat semua, dan pencarian).
- `JadwalPeminjaman` di `id.ac.upb.asetpinjam.jadwal` berfokus pada pengelolaan jadwal/pengajuan peminjaman.
- `DendaFlat` dan `DendaProgresif` di `id.ac.upb.asetpinjam.denda` hanya menghitung denda sesuai strateginya masing-masing.
Pemisahan ini membuat perubahan pada pencarian aset, jadwal, atau aturan denda tidak saling bercampur.

## 2. Open/Closed Principle (OCP)
Kode terbuka untuk penambahan, tetapi tertutup untuk modifikasi pada bagian yang sudah stabil.
- Hierarki `Aset` (abstrak) dengan subclass `Ruang`, `Laptop`, dan `AlatLab` memungkinkan penambahan jenis aset baru dengan membuat subclass baru dan mengimplementasikan `getJenis()` serta `hitungDenda()`, tanpa mengubah kontrak dasar `Aset`.
- Interface `AturanDenda` di `id.ac.upb.asetpinjam.kontrak` memungkinkan penambahan cara hitung denda baru (misalnya strategi lain selain `DendaFlat` dan `DendaProgresif`) dengan membuat implementasi baru, tanpa mengubah kelas-kelas pemakai aturan denda.

## 3. Liskov Substitution Principle (LSP)
Objek subclass dapat digunakan menggantikan superclass-nya tanpa merusak perilaku program.
- `Ruang`, `Laptop`, dan `AlatLab` adalah turunan `Aset` dan mengimplementasikan `DapatDipinjam` melalui `Aset`. Kode yang bekerja dengan tipe `Aset` (misalnya `KatalogAset`, `Peminjaman`, atau `AturanDenda.hitung(Aset, int)`) dapat menerima objek dari ketiga subclass tersebut dengan aman karena mereka memenuhi kontrak `bisaDipinjam()`, `getJenis()`, dan `hitungDenda()`.
