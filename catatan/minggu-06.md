# Catatan Minggu 06: UML dan SOLID

## Yang saya kerjakan
- Membuat Class Diagram di `docs/uml/class-diagram.puml` berdasarkan struktur kode pada paket `model`, `kontrak`, `katalog`, `jadwal`, `denda`, dan `exception`, termasuk atribut, method, visibilitas, relasi, dan multiplicity.
- Membuat Sequence Diagram pengajuan peminjaman di `docs/uml/sequence-pengajuan.puml` dengan skenario sukses dan skenario bentrok/kuota habis menggunakan fragmen `alt`, sesuai alur `JadwalPeminjaman.ajukan(...)`.
- Menulis penjelasan penerapan prinsip SOLID di `docs/uml/solid.md` dengan contoh kelas nyata pada kode.

## Keputusan desain
- Prinsip SOLID yang saya sorot: SRP (pemisahan tanggung jawab antar `Aset`/`KatalogAset`/`JadwalPeminjaman`/kelas denda), OCP (hierarki `Aset` dan interface `AturanDenda` untuk penambahan perilaku), dan LSP (subclass `Ruang`, `Laptop`, `AlatLab` dapat menggantikan `Aset`).
- Diagram dibuat konsisten dengan kondisi kode saat ini, termasuk method yang masih berupa TODO (misalnya `JadwalPeminjaman.ajukan` dan `bentrok`) karena struktur dan kontraknya sudah ada di kode.

## Kendala
- Menyesuaikan sequence diagram dengan implementasi yang belum lengkap cukup tricky, jadi saya menggambarkan alur berdasarkan signature method dan komentar TODO pada `JadwalPeminjaman` agar tetap sesuai kode dan kebutuhan pengajuan peminjaman.
- Memastikan relasi dan visibilitas di class diagram akurat perlu pengecekan ulang ke tiap kelas.

## Penggunaan AI
- Alat yang dipakai: chat gpt
- Bagian yang dibantu AI: membuat diagram ai
- Prompt utama: bantu saya susun diagram pada (ctrl+v) ini 
- Yang saya ubah atau tolak dari saran AI, dan alasannya: -tidak cuma membuat diagram
- Satu hal yang saya pahami lebih baik sekarang: diagram yang baik harus mengikuti kode yang ada, bukan desain ideal yang belum diimplementasikan.
