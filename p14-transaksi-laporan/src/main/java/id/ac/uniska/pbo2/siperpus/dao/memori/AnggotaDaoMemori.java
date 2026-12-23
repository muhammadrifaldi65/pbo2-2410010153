package id.ac.uniska.pbo2.siperpus.dao.memori;

import id.ac.uniska.pbo2.siperpus.dao.AnggotaDao;
import id.ac.uniska.pbo2.siperpus.model.Anggota;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

/** Implementasi AnggotaDao di memori, dipakai untuk demo dan unit test tanpa database. */
public class AnggotaDaoMemori implements AnggotaDao {

    private final List<Anggota> daftar = new ArrayList<>();
    private int idTerakhir = 0;

    @Override
    public List<Anggota> semua() {
        return daftar.stream().sorted(Comparator.comparing(Anggota::npm)).toList();
    }

    @Override
    public List<Anggota> cari(String kataKunci) {
        String kata = kataKunci.toLowerCase();
        return daftar.stream()
                .filter(a -> a.npm().contains(kata) || a.nama().toLowerCase().contains(kata))
                .sorted(Comparator.comparing(Anggota::npm))
                .toList();
    }

    @Override
    public Anggota cariId(int id) {
        for (Anggota a : daftar) {
            if (a.id() == id) {
                return a;
            }
        }
        return null;
    }

    @Override
    public Anggota cariNpm(String npm) {
        for (Anggota a : daftar) {
            if (a.npm().equals(npm)) {
                return a;
            }
        }
        return null;
    }

    @Override
    public Anggota tambah(Anggota anggota) {
        idTerakhir++;
        Anggota baru = anggota.denganId(idTerakhir);
        daftar.add(baru);
        return baru;
    }

    @Override
    public void ubah(Anggota anggota) {
        for (int i = 0; i < daftar.size(); i++) {
            if (daftar.get(i).id() == anggota.id()) {
                daftar.set(i, anggota);
                return;
            }
        }
    }

    @Override
    public void hapus(int id) {
        daftar.removeIf(a -> a.id() == id);
    }
}
