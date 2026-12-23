package id.ac.uniska.pbo2.siperpus.dao;

import id.ac.uniska.pbo2.siperpus.model.BarisLaporan;
import id.ac.uniska.pbo2.siperpus.model.RekapBuku;
import id.ac.uniska.pbo2.siperpus.model.StatusPeminjaman;
import java.time.LocalDate;
import java.util.List;

/** Kontrak query laporan peminjaman dan rekap per buku. */
public interface LaporanDao {

    List<BarisLaporan> peminjamanAktif();

    List<BarisLaporan> peminjaman(LocalDate dari, LocalDate sampai,
            StatusPeminjaman status, LocalDate acuan);

    List<RekapBuku> rekapBuku(LocalDate dari, LocalDate sampai);
}
