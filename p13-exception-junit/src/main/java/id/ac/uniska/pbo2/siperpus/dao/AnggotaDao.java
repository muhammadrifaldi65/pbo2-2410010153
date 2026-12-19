package id.ac.uniska.pbo2.siperpus.dao;

import id.ac.uniska.pbo2.siperpus.model.Anggota;
import java.util.List;

/** Kontrak akses data anggota. */
public interface AnggotaDao {

    List<Anggota> semua();

    /** Anggota yang NPM atau namanya mengandung kata kunci. */
    List<Anggota> cari(String kataKunci);

    /** Mengembalikan null jika tidak ditemukan. */
    Anggota cariId(int id);

    /** Mengembalikan null jika tidak ditemukan. */
    Anggota cariNpm(String npm);

    /** Menyimpan anggota baru dan mengembalikan anggota dengan id yang sudah terisi. */
    Anggota tambah(Anggota anggota);

    void ubah(Anggota anggota);

    void hapus(int id);
}
