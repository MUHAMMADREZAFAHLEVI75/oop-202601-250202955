package id.ac.upb.asetpinjam.exception;

import id.ac.upb.asetpinjam.model.Peminjam;

/** Minggu 9: kuota peminjaman peminjam sudah habis. Pesan harus menyebut peminjam dan kuotanya. */
public class KuotaHabisException extends AsetPinjamException {

    public KuotaHabisException(String idPeminjam, int kuota) {
        super("Kuota laptop habis untuk peminjam " + idPeminjam + " (kuota " + kuota + ")");
    }

    public KuotaHabisException(Peminjam peminjam, int kuota) {
        this(peminjam == null ? "tidak diketahui" : peminjam.id(), kuota);
    }

    public KuotaHabisException() {
        super("Kuota laptop peminjam sudah habis");
    }
}
