package id.ac.uniska.pbo2.siperpus.dao;

import id.ac.uniska.pbo2.siperpus.model.Peminjaman;

/** Kontrak akses data peminjaman yang dibutuhkan PeminjamanService. */
public interface PeminjamanDao {

    /** Menyimpan peminjaman baru dan mengembalikan peminjaman dengan id yang sudah terisi. */
    Peminjaman tambah(Peminjaman peminjaman);

    /** Mengembalikan null jika tidak ditemukan. */
    Peminjaman cariId(int id);

    void ubah(Peminjaman peminjaman);

    /** Jumlah buku yang sedang dipinjam anggota dan belum dikembalikan. */
    int jumlahAktif(int anggotaId);
}
