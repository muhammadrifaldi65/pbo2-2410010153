package id.ac.uniska.pbo2.siperpus.model;

/** Ringkasan jumlah peminjaman dan total denda untuk satu buku. */
public record RekapBuku(String kode, String judul, int jumlahPinjam, long totalDenda) {
}
