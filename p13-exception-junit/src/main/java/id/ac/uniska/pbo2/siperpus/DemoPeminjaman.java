package id.ac.uniska.pbo2.siperpus;

import id.ac.uniska.pbo2.siperpus.dao.memori.AnggotaDaoMemori;
import id.ac.uniska.pbo2.siperpus.dao.memori.BukuDaoMemori;
import id.ac.uniska.pbo2.siperpus.dao.memori.PeminjamanDaoMemori;
import id.ac.uniska.pbo2.siperpus.model.Anggota;
import id.ac.uniska.pbo2.siperpus.model.Buku;
import id.ac.uniska.pbo2.siperpus.model.Peminjaman;
import id.ac.uniska.pbo2.siperpus.service.AturanPeminjamanException;
import id.ac.uniska.pbo2.siperpus.service.PeminjamanService;
import java.time.LocalDate;

/** Menjalankan beberapa skenario peminjaman untuk melihat exception dan logging. */
public class DemoPeminjaman {

    /** Aksi yang dapat melempar checked exception, sehingga tidak dapat memakai Supplier. */
    interface Aksi {
        String jalankan() throws AturanPeminjamanException;
    }

    public static void main(String[] args) {
        BukuDaoMemori bukuDao = new BukuDaoMemori();
        AnggotaDaoMemori anggotaDao = new AnggotaDaoMemori();
        PeminjamanDaoMemori peminjamanDao = new PeminjamanDaoMemori();
        PeminjamanService service = new PeminjamanService(bukuDao, anggotaDao, peminjamanDao);

        Buku buku = bukuDao.tambah(
                new Buku(0, "HCI-001", "Don't Make Me Think", "Steve Krug", 2014, 1));
        Anggota siti = anggotaDao.tambah(
                new Anggota(0, "2410010001", "Siti Rahmah", "Teknik Informatika", null));
        Anggota budi = anggotaDao.tambah(
                new Anggota(0, "2410010002", "Budi Santoso", "Sistem Informasi", null));
        LocalDate hariIni = LocalDate.of(2026, 12, 1);

        coba("Siti meminjam buku", () -> {
            Peminjaman p = service.pinjam(siti.id(), buku.id(), hariIni);
            return "jatuh tempo " + p.jatuhTempo();
        });
        coba("Budi meminjam buku yang sama",
                () -> "id " + service.pinjam(budi.id(), buku.id(), hariIni).id());
        coba("Siti mengembalikan pada 11 Desember",
                () -> "denda Rp" + service.kembalikan(1, LocalDate.of(2026, 12, 11)));
        coba("Siti mengembalikan sekali lagi",
                () -> "denda Rp" + service.kembalikan(1, LocalDate.of(2026, 12, 12)));
    }

    private static void coba(String skenario, Aksi aksi) {
        try {
            System.out.println(skenario + ": berhasil, " + aksi.jalankan());
        } catch (AturanPeminjamanException e) {
            System.out.println(skenario + ": ditolak, " + e.getMessage());
        }
    }
}
