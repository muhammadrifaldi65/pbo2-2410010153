package id.ac.uniska.pbo2.siperpus.dao.memori;

import id.ac.uniska.pbo2.siperpus.dao.PeminjamanDao;
import id.ac.uniska.pbo2.siperpus.model.Peminjaman;
import java.util.ArrayList;
import java.util.List;

/** Implementasi PeminjamanDao di memori, dipakai untuk demo dan unit test tanpa database. */
public class PeminjamanDaoMemori implements PeminjamanDao {

    private final List<Peminjaman> daftar = new ArrayList<>();
    private int idTerakhir = 0;

    @Override
    public Peminjaman tambah(Peminjaman peminjaman) {
        idTerakhir++;
        Peminjaman baru = peminjaman.denganId(idTerakhir);
        daftar.add(baru);
        return baru;
    }

    @Override
    public Peminjaman cariId(int id) {
        for (Peminjaman p : daftar) {
            if (p.id() == id) {
                return p;
            }
        }
        return null;
    }

    @Override
    public void ubah(Peminjaman peminjaman) {
        for (int i = 0; i < daftar.size(); i++) {
            if (daftar.get(i).id() == peminjaman.id()) {
                daftar.set(i, peminjaman);
                return;
            }
        }
    }

    @Override
    public int jumlahAktif(int anggotaId) {
        return (int) daftar.stream()
                .filter(p -> p.anggotaId() == anggotaId && !p.sudahKembali())
                .count();
    }
}
