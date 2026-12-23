package id.ac.uniska.pbo2.siperpus.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import id.ac.uniska.pbo2.siperpus.dao.memori.AnggotaDaoMemori;
import id.ac.uniska.pbo2.siperpus.dao.memori.BukuDaoMemori;
import id.ac.uniska.pbo2.siperpus.dao.memori.PeminjamanDaoMemori;
import id.ac.uniska.pbo2.siperpus.model.Anggota;
import id.ac.uniska.pbo2.siperpus.model.Buku;
import id.ac.uniska.pbo2.siperpus.model.Peminjaman;
import java.time.LocalDate;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

/**
 * Test untuk latihan mandiri Pertemuan 13. Salin ke src/test/java, lalu tulis method
 * perpanjang(int peminjamanId, LocalDate tanggal) di PeminjamanService sampai semua test lulus.
 */
class PerpanjanganTest {

    private static final LocalDate TANGGAL_PINJAM = LocalDate.of(2026, 12, 1);

    private PeminjamanDaoMemori peminjamanDao;
    private PeminjamanService service;
    private Peminjaman peminjaman;

    @BeforeEach
    void siapkanData() throws AturanPeminjamanException {
        BukuDaoMemori bukuDao = new BukuDaoMemori();
        AnggotaDaoMemori anggotaDao = new AnggotaDaoMemori();
        peminjamanDao = new PeminjamanDaoMemori();
        service = new PeminjamanService(bukuDao, anggotaDao, peminjamanDao);

        Buku buku = bukuDao.tambah(
                new Buku(0, "PBO-001", "Core Java", "Cay S. Horstmann", 2024, 2));
        Anggota anggota = anggotaDao.tambah(
                new Anggota(0, "2410010001", "Siti Rahmah", "Teknik Informatika", null));
        peminjaman = service.pinjam(anggota.id(), buku.id(), TANGGAL_PINJAM);
    }

    @Test
    @DisplayName("Perpanjangan menambah 7 hari pada jatuh tempo")
    void perpanjanganMenambahTujuhHari() throws AturanPeminjamanException {
        Peminjaman hasil = service.perpanjang(peminjaman.id(), LocalDate.of(2026, 12, 7));

        assertEquals(LocalDate.of(2026, 12, 15), hasil.jatuhTempo());
        assertEquals(hasil.jatuhTempo(), peminjamanDao.cariId(peminjaman.id()).jatuhTempo());
    }

    @Test
    @DisplayName("Perpanjangan hanya boleh satu kali")
    void perpanjanganHanyaSekali() throws AturanPeminjamanException {
        service.perpanjang(peminjaman.id(), LocalDate.of(2026, 12, 4));

        assertThrows(AturanPeminjamanException.class,
                () -> service.perpanjang(peminjaman.id(), LocalDate.of(2026, 12, 5)));
    }

    @Test
    @DisplayName("Peminjaman yang sudah terlambat tidak dapat diperpanjang")
    void perpanjanganDitolakJikaTerlambat() {
        assertThrows(AturanPeminjamanException.class,
                () -> service.perpanjang(peminjaman.id(), LocalDate.of(2026, 12, 9)));
    }

    @Test
    @DisplayName("Peminjaman yang sudah selesai tidak dapat diperpanjang")
    void perpanjanganDitolakJikaSudahKembali() throws AturanPeminjamanException {
        service.kembalikan(peminjaman.id(), LocalDate.of(2026, 12, 5));

        assertThrows(AturanPeminjamanException.class,
                () -> service.perpanjang(peminjaman.id(), LocalDate.of(2026, 12, 6)));
    }
}
