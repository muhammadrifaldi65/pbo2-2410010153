package id.ac.uniska.pbo2.siperpus;

import com.formdev.flatlaf.FlatLightLaf;
import id.ac.uniska.pbo2.siperpus.controller.AnggotaController;
import id.ac.uniska.pbo2.siperpus.controller.BukuController;
import id.ac.uniska.pbo2.siperpus.controller.LaporanController;
import id.ac.uniska.pbo2.siperpus.controller.PeminjamanController;
import id.ac.uniska.pbo2.siperpus.dao.AnggotaDao;
import id.ac.uniska.pbo2.siperpus.dao.BukuDao;
import id.ac.uniska.pbo2.siperpus.dao.LaporanDao;
import id.ac.uniska.pbo2.siperpus.dao.PeminjamanDao;
import id.ac.uniska.pbo2.siperpus.dao.jdbc.AnggotaDaoJdbc;
import id.ac.uniska.pbo2.siperpus.dao.jdbc.BukuDaoJdbc;
import id.ac.uniska.pbo2.siperpus.dao.jdbc.LaporanDaoJdbc;
import id.ac.uniska.pbo2.siperpus.dao.jdbc.PeminjamanDaoJdbc;
import id.ac.uniska.pbo2.siperpus.service.PeminjamanService;
import id.ac.uniska.pbo2.siperpus.view.JendelaUtama;
import id.ac.uniska.pbo2.siperpus.view.PanelAnggota;
import id.ac.uniska.pbo2.siperpus.view.PanelBuku;
import id.ac.uniska.pbo2.siperpus.view.PanelLaporan;
import id.ac.uniska.pbo2.siperpus.view.PanelPeminjaman;
import javax.swing.SwingUtilities;

/** Titik awal aplikasi: merakit DAO, service, view, dan controller untuk semua halaman. */
public class AplikasiSiPerpus {

    public static void main(String[] args) {
        FlatLightLaf.setup();
        SwingUtilities.invokeLater(() -> bukaJendelaUtama("SiPerpus"));
    }

    static void bukaJendelaUtama(String judul) {
        BukuDao bukuDao = new BukuDaoJdbc();
        AnggotaDao anggotaDao = new AnggotaDaoJdbc();
        PeminjamanDao peminjamanDao = new PeminjamanDaoJdbc();
        LaporanDao laporanDao = new LaporanDaoJdbc();
        PeminjamanService service = new PeminjamanService(bukuDao, anggotaDao, peminjamanDao);

        PanelBuku panelBuku = new PanelBuku();
        PanelAnggota panelAnggota = new PanelAnggota();
        PanelPeminjaman panelPeminjaman = new PanelPeminjaman();
        PanelLaporan panelLaporan = new PanelLaporan();

        BukuController bukuController = new BukuController(bukuDao, panelBuku);
        AnggotaController anggotaController = new AnggotaController(anggotaDao, panelAnggota);
        PeminjamanController peminjamanController = new PeminjamanController(service,
                anggotaDao, bukuDao, laporanDao, panelPeminjaman);
        LaporanController laporanController = new LaporanController(laporanDao, panelLaporan);

        JendelaUtama jendela = new JendelaUtama(judul);
        jendela.tambahHalaman("Buku", panelBuku, bukuController::segarkan);
        jendela.tambahHalaman("Anggota", panelAnggota, anggotaController::segarkan);
        jendela.tambahHalaman("Peminjaman", panelPeminjaman, peminjamanController::segarkan);
        jendela.tambahHalaman("Laporan", panelLaporan, laporanController::segarkan);
        jendela.setVisible(true);
    }
}
