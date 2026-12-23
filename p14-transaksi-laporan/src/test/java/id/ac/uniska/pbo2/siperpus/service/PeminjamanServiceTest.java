package id.ac.uniska.pbo2.siperpus.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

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
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

class PeminjamanServiceTest {

    private static final LocalDate TANGGAL_PINJAM = LocalDate.of(2026, 12, 1);

    private BukuDaoMemori bukuDao;
    private PeminjamanDaoMemori peminjamanDao;
    private PeminjamanService service;
    private Buku buku;
    private Anggota anggota;

    /** Dijalankan sebelum setiap test agar setiap test mulai dari data yang sama. */
    @BeforeEach
    void siapkanData() {
        bukuDao = new BukuDaoMemori();
        AnggotaDaoMemori anggotaDao = new AnggotaDaoMemori();
        peminjamanDao = new PeminjamanDaoMemori();
        service = new PeminjamanService(bukuDao, anggotaDao, peminjamanDao);

        buku = bukuDao.tambah(new Buku(0, "PBO-001", "Core Java", "Cay S. Horstmann", 2024, 2));
        anggota = anggotaDao.tambah(
                new Anggota(0, "2410010001", "Siti Rahmah", "Teknik Informatika", null));
    }

    @Test
    @DisplayName("Pinjam berhasil: stok berkurang dan jatuh tempo 7 hari")
    void pinjamMengurangiStokDanMenetapkanJatuhTempo() throws AturanPeminjamanException {
        Peminjaman p = service.pinjam(anggota.id(), buku.id(), TANGGAL_PINJAM);

        assertEquals(LocalDate.of(2026, 12, 8), p.jatuhTempo());
        assertEquals(1, bukuDao.cariId(buku.id()).stok());
        assertFalse(p.sudahKembali());
    }

    @Test
    @DisplayName("Pinjam ditolak jika stok habis")
    void pinjamDitolakJikaStokHabis() {
        bukuDao.ubah(buku.denganStok(0));

        AturanPeminjamanException e = assertThrows(AturanPeminjamanException.class,
                () -> service.pinjam(anggota.id(), buku.id(), TANGGAL_PINJAM));
        assertTrue(e.getMessage().contains("habis"));
    }

    @Test
    @DisplayName("Pinjam ditolak jika anggota sudah meminjam 3 buku")
    void pinjamDitolakJikaMencapaiBatas() throws AturanPeminjamanException {
        Buku stokBanyak = bukuDao.tambah(new Buku(0, "PBO-002", "Java", "Paul Deitel", 2017, 10));
        for (int i = 0; i < PeminjamanService.BATAS_PINJAM; i++) {
            service.pinjam(anggota.id(), stokBanyak.id(), TANGGAL_PINJAM);
        }

        assertThrows(AturanPeminjamanException.class,
                () -> service.pinjam(anggota.id(), stokBanyak.id(), TANGGAL_PINJAM));
    }

    @Test
    @DisplayName("Pinjam ditolak jika anggota tidak ditemukan")
    void pinjamDitolakJikaAnggotaTidakAda() {
        assertThrows(AturanPeminjamanException.class,
                () -> service.pinjam(99, buku.id(), TANGGAL_PINJAM));
    }

    @Test
    @DisplayName("Kembali tepat waktu: tanpa denda dan stok bertambah")
    void kembaliTepatWaktu() throws AturanPeminjamanException {
        Peminjaman p = service.pinjam(anggota.id(), buku.id(), TANGGAL_PINJAM);

        long denda = service.kembalikan(p.id(), p.jatuhTempo());

        assertEquals(0, denda);
        assertEquals(2, bukuDao.cariId(buku.id()).stok());
        assertTrue(peminjamanDao.cariId(p.id()).sudahKembali());
    }

    @Test
    @DisplayName("Kembali terlambat 3 hari: denda Rp3.000")
    void kembaliTerlambatDikenaiDenda() throws AturanPeminjamanException {
        Peminjaman p = service.pinjam(anggota.id(), buku.id(), TANGGAL_PINJAM);

        long denda = service.kembalikan(p.id(), p.jatuhTempo().plusDays(3));

        assertEquals(3000, denda);
        assertEquals(3000, peminjamanDao.cariId(p.id()).denda());
    }

    @Test
    @DisplayName("Mengembalikan dua kali ditolak")
    void kembalikanDuaKaliDitolak() throws AturanPeminjamanException {
        Peminjaman p = service.pinjam(anggota.id(), buku.id(), TANGGAL_PINJAM);
        service.kembalikan(p.id(), p.jatuhTempo());

        assertThrows(AturanPeminjamanException.class,
                () -> service.kembalikan(p.id(), p.jatuhTempo()));
        assertEquals(2, bukuDao.cariId(buku.id()).stok(), "stok tidak boleh bertambah dua kali");
    }

    @Test
    @DisplayName("Tanggal kembali sebelum tanggal pinjam ditolak")
    void tanggalKembaliSebelumPinjamDitolak() throws AturanPeminjamanException {
        Peminjaman p = service.pinjam(anggota.id(), buku.id(), TANGGAL_PINJAM);

        assertThrows(AturanPeminjamanException.class,
                () -> service.kembalikan(p.id(), TANGGAL_PINJAM.minusDays(1)));
    }

    @ParameterizedTest(name = "kembali {0} hari setelah jatuh tempo, denda {1}")
    @CsvSource({"-2, 0", "0, 0", "1, 1000", "5, 5000"})
    void hitungDendaSesuaiHariTerlambat(int selisihHari, long dendaHarapan) {
        LocalDate jatuhTempo = LocalDate.of(2026, 12, 8);

        long denda = PeminjamanService.hitungDenda(jatuhTempo, jatuhTempo.plusDays(selisihHari));

        assertEquals(dendaHarapan, denda);
    }
}
