package id.ac.uniska.pbo2.siperpus.controller;

import id.ac.uniska.pbo2.siperpus.dao.AnggotaDao;
import id.ac.uniska.pbo2.siperpus.dao.BukuDao;
import id.ac.uniska.pbo2.siperpus.dao.DataAksesException;
import id.ac.uniska.pbo2.siperpus.dao.LaporanDao;
import id.ac.uniska.pbo2.siperpus.model.Anggota;
import id.ac.uniska.pbo2.siperpus.model.BarisLaporan;
import id.ac.uniska.pbo2.siperpus.model.Buku;
import id.ac.uniska.pbo2.siperpus.model.Peminjaman;
import id.ac.uniska.pbo2.siperpus.service.AturanPeminjamanException;
import id.ac.uniska.pbo2.siperpus.service.PeminjamanService;
import id.ac.uniska.pbo2.siperpus.util.Format;
import id.ac.uniska.pbo2.siperpus.view.PanelPeminjaman;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;

/**
 * Menangani transaksi. Aturan bisnis diserahkan ke PeminjamanService,
 * sedangkan controller hanya membaca isian, memanggil service, dan menampilkan hasil.
 */
public class PeminjamanController {

    private final PeminjamanService service;
    private final AnggotaDao anggotaDao;
    private final BukuDao bukuDao;
    private final LaporanDao laporanDao;
    private final PanelPeminjaman view;

    public PeminjamanController(PeminjamanService service, AnggotaDao anggotaDao,
            BukuDao bukuDao, LaporanDao laporanDao, PanelPeminjaman view) {
        this.service = service;
        this.anggotaDao = anggotaDao;
        this.bukuDao = bukuDao;
        this.laporanDao = laporanDao;
        this.view = view;

        view.setTanggal(Format.tanggal(LocalDate.now()));
        view.getPinjamButton().addActionListener(e -> jalankan(this::pinjam));
        view.getKembalikanButton().addActionListener(e -> jalankan(this::kembalikan));
    }

    public void segarkan() {
        jalankan(this::muatData);
    }

    private void jalankan(Runnable aksi) {
        try {
            aksi.run();
        } catch (DataAksesException e) {
            String detail = e.getCause() == null ? "" : "\n\nDetail: " + e.getCause().getMessage();
            view.tampilkanKesalahan(e.getMessage() + detail);
        }
    }

    private void muatData() {
        view.tampilkanPilihan(anggotaDao.semua(), bukuDao.semua());
        view.tampilkanPeminjamanAktif(laporanDao.peminjamanAktif(), LocalDate.now());
    }

    private void pinjam() {
        Anggota anggota = view.getAnggotaTerpilih();
        Buku buku = view.getBukuTerpilih();
        if (anggota == null || buku == null) {
            view.tampilkanPeringatan("Pilih anggota dan buku terlebih dahulu.");
            return;
        }
        LocalDate tanggal = bacaTanggal(view.getTanggalPinjam(), "Tanggal pinjam");
        if (tanggal == null) {
            return;
        }
        try {
            Peminjaman p = service.pinjam(anggota.id(), buku.id(), tanggal);
            muatData();
            view.tampilkanInfo(anggota.nama() + " meminjam \"" + buku.judul()
                    + "\". Jatuh tempo " + Format.tanggal(p.jatuhTempo()) + ".");
        } catch (AturanPeminjamanException e) {
            view.tampilkanPeringatan(e.getMessage());
        }
    }

    private void kembalikan() {
        BarisLaporan baris = view.getPeminjamanTerpilih();
        if (baris == null) {
            view.tampilkanPeringatan("Pilih peminjaman pada tabel terlebih dahulu.");
            return;
        }
        LocalDate tanggal = bacaTanggal(view.getTanggalKembali(), "Tanggal kembali");
        if (tanggal == null) {
            return;
        }
        if (!view.konfirmasi("Catat pengembalian \"" + baris.judulBuku() + "\" oleh "
                + baris.namaAnggota() + "?")) {
            return;
        }
        try {
            long denda = service.kembalikan(baris.idPeminjaman(), tanggal);
            muatData();
            String keterangan = denda == 0 ? "tanpa denda" : "denda " + Format.rupiah(denda);
            view.tampilkanInfo("\"" + baris.judulBuku() + "\" dikembalikan, " + keterangan + ".");
        } catch (AturanPeminjamanException e) {
            view.tampilkanPeringatan(e.getMessage());
        }
    }

    /** Mengembalikan null dan menampilkan peringatan jika format tanggal salah. */
    private LocalDate bacaTanggal(String teks, String namaIsian) {
        try {
            return Format.parseTanggal(teks);
        } catch (DateTimeParseException e) {
            view.tampilkanPeringatan(namaIsian + " harus berformat dd/mm/yyyy, contoh 01/12/2026.");
            return null;
        }
    }
}
