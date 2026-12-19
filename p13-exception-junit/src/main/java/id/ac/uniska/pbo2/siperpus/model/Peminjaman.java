package id.ac.uniska.pbo2.siperpus.model;

import java.time.LocalDate;

/** Satu transaksi peminjaman. tanggalKembali bernilai null selama buku belum dikembalikan. */
public record Peminjaman(int id, int anggotaId, int bukuId, LocalDate tanggalPinjam,
        LocalDate jatuhTempo, LocalDate tanggalKembali, long denda) {

    public boolean sudahKembali() {
        return tanggalKembali != null;
    }

    public Peminjaman denganId(int idBaru) {
        return new Peminjaman(idBaru, anggotaId, bukuId, tanggalPinjam, jatuhTempo,
                tanggalKembali, denda);
    }

    /** Salinan peminjaman yang sudah selesai pada tanggal tertentu dengan denda tertentu. */
    public Peminjaman selesai(LocalDate tanggal, long dendaAkhir) {
        return new Peminjaman(id, anggotaId, bukuId, tanggalPinjam, jatuhTempo, tanggal,
                dendaAkhir);
    }
}
