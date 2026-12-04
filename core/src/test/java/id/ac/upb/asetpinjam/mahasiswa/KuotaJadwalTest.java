package id.ac.upb.asetpinjam.mahasiswa;

import static id.ac.upb.asetpinjam.TestSupport.pinjam;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatCode;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import id.ac.upb.asetpinjam.TestSupport;
import id.ac.upb.asetpinjam.config.Varian;
import id.ac.upb.asetpinjam.exception.PeminjamanBentrokException;
import id.ac.upb.asetpinjam.jadwal.JadwalPeminjaman;
import id.ac.upb.asetpinjam.model.Peminjam;
import id.ac.upb.asetpinjam.model.Peminjaman;
import id.ac.upb.asetpinjam.model.StatusPeminjaman;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

/**
 * Tes keputusan pribadi minggu 9 (lihat docs/asumsi.md A-04 dan A-05).
 *
 * <p>DIAJUKAN tidak dihitung dalam kuota, sedangkan DITOLAK dan DIBATALKAN tidak lagi menempati
 * jadwal aset.
 */
@Tag("week9")
class KuotaJadwalTest {

    @Test
    void pengajuanBerstatusDiajukanTidakMenghitungKuota() {
        int kuota = Varian.aktif().kuotaLaptop;
        JadwalPeminjaman jadwal = new JadwalPeminjaman(kuota);
        Peminjam budi = TestSupport.peminjam("P-BUDI");

        for (int i = 1; i <= kuota; i++) {
            jadwal.tambah(pinjam("d" + i, budi, TestSupport.laptop("L-D" + i), 8, 9));
        }

        Peminjaman lagi = pinjam("d-lebih", budi, TestSupport.laptop("L-D-LEBIH"), 10, 11);

        assertThatCode(() -> jadwal.ajukan(lagi)).doesNotThrowAnyException();
        assertThat(jadwal.semuaUrutMulai()).hasSize(kuota + 1);
    }

    @Test
    void peminjamanDitolakTidakMenempatiJadwal() {
        JadwalPeminjaman jadwal = new JadwalPeminjaman(Varian.aktif().kuotaLaptop);
        Peminjaman lama = pinjam("1", TestSupport.peminjam("P1"), TestSupport.ruang("R-1"), 9, 11);
        lama.ubahStatus(StatusPeminjaman.DITOLAK);
        jadwal.tambah(lama);

        Peminjaman baru = pinjam("2", TestSupport.peminjam("P2"), TestSupport.ruang("R-1"), 10, 12);

        assertThatCode(() -> jadwal.ajukan(baru)).doesNotThrowAnyException();
        assertThat(jadwal.semuaUrutMulai()).hasSize(2);
    }

    @Test
    void peminjamanDibatalkanTidakMenempatiJadwal() {
        JadwalPeminjaman jadwal = new JadwalPeminjaman(Varian.aktif().kuotaLaptop);
        Peminjaman lama = pinjam("1", TestSupport.peminjam("P1"), TestSupport.ruang("R-1"), 9, 11);
        lama.ubahStatus(StatusPeminjaman.DISETUJUI);
        lama.ubahStatus(StatusPeminjaman.DIBATALKAN);
        jadwal.tambah(lama);

        Peminjaman baru = pinjam("2", TestSupport.peminjam("P2"), TestSupport.ruang("R-1"), 10, 12);

        assertThatCode(() -> jadwal.ajukan(baru)).doesNotThrowAnyException();
        assertThat(jadwal.semuaUrutMulai()).hasSize(2);
    }

    @Test
    void peminjamanDisetujuiMasihMenempatiJadwal() {
        JadwalPeminjaman jadwal = new JadwalPeminjaman(Varian.aktif().kuotaLaptop);
        Peminjaman lama = pinjam("1", TestSupport.peminjam("P1"), TestSupport.ruang("R-1"), 9, 11);
        lama.ubahStatus(StatusPeminjaman.DISETUJUI);
        jadwal.tambah(lama);

        Peminjaman baru = pinjam("2", TestSupport.peminjam("P2"), TestSupport.ruang("R-1"), 10, 12);

        assertThatThrownBy(() -> jadwal.ajukan(baru)).isInstanceOf(PeminjamanBentrokException.class);
        assertThat(jadwal.semuaUrutMulai()).hasSize(1);
    }
}
