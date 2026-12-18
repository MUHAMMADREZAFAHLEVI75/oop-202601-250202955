package id.ac.upb.asetpinjam.api.aset;

import id.ac.upb.asetpinjam.factory.AsetFactory;
import id.ac.upb.asetpinjam.model.Aset;
import id.ac.upb.asetpinjam.model.JenisAset;
import java.util.List;
import org.springframework.stereotype.Service;

/**
 * Minggu 12: logika aplikasi di antara controller dan repository.
 * Gunakan AsetFactory dari modul core untuk membuat objek aset (jangan membuat sendiri per jenis di sini).
 */
@Service
public class AsetService {

    private final AsetRepository repository;

    public AsetService(AsetRepository repository) {
        this.repository = repository;
    }

    /**
     * TODO minggu 12: buat aset dari permintaan lalu simpan.
     * Minggu 13: kode yang sudah ada melempar AsetSudahAdaException.
     */
    public AsetResponse buat(AsetRequest permintaan) {
        Aset aset = buatDariRequest(permintaan);
        repository.simpan(aset);
        return AsetResponse.dari(aset);
    }

    /** TODO minggu 12: tidak ketemu melempar AsetTidakDitemukanException. */
    public AsetResponse cari(String kode) {
        Aset aset = repository.cariByKode(kode)
                .orElseThrow(() -> new AsetTidakDitemukanException(kode));
        return AsetResponse.dari(aset);
    }

    /** TODO minggu 12. */
    public List<AsetResponse> semua() {
        return repository.semua().stream()
                .map(AsetResponse::dari)
                .toList();
    }

    /** TODO minggu 12: tidak ketemu melempar AsetTidakDitemukanException. */
    public void hapus(String kode) {
        boolean terhapus = repository.hapus(kode);
        if (!terhapus) {
            throw new AsetTidakDitemukanException(kode);
        }
    }

    private Aset buatDariRequest(AsetRequest permintaan) {
        JenisAset jenis = permintaan.jenis();
        String kode = permintaan.kode();
        String nama = permintaan.nama();

        if (jenis == JenisAset.RUANG) {
            String kapasitas = permintaan.kapasitas() == null ? null : String.valueOf(permintaan.kapasitas());
            return AsetFactory.buat(jenis, kode, nama, kapasitas);
        }
        if (jenis == JenisAset.LAPTOP) {
            return AsetFactory.buat(jenis, kode, nama, permintaan.spesifikasi(), permintaan.nomorInventaris());
        }
        if (jenis == JenisAset.ALAT_LAB) {
            return AsetFactory.buat(jenis, kode, nama, permintaan.laboratorium(), permintaan.tingkatRisiko());
        }
        return AsetFactory.buat(jenis, kode, nama);
    }
}
