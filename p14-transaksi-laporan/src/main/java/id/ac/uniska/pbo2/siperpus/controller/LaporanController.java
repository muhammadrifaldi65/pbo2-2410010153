package id.ac.uniska.pbo2.siperpus.controller;

import id.ac.uniska.pbo2.siperpus.dao.DataAksesException;
import id.ac.uniska.pbo2.siperpus.dao.LaporanDao;
import id.ac.uniska.pbo2.siperpus.model.BarisLaporan;
import id.ac.uniska.pbo2.siperpus.util.EksporCsv;
import id.ac.uniska.pbo2.siperpus.util.Format;
import id.ac.uniska.pbo2.siperpus.view.PanelLaporan;
import java.awt.print.PrinterException;
import java.io.IOException;
import java.nio.file.Path;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.List;

/** Menampilkan laporan sesuai penyaring, lalu mengekspor atau mencetaknya. */
public class LaporanController {

    private final LaporanDao dao;
    private final PanelLaporan view;

    public LaporanController(LaporanDao dao, PanelLaporan view) {
        this.dao = dao;
        this.view = view;

        LocalDate hariIni = LocalDate.now();
        view.setRentang(Format.tanggal(hariIni.withDayOfMonth(1)), Format.tanggal(hariIni));
        view.getTampilkanButton().addActionListener(e -> segarkan());
        view.getEksporButton().addActionListener(e -> ekspor());
        view.getCetakButton().addActionListener(e -> cetak());
    }

    public void segarkan() {
        try {
            tampilkan();
        } catch (DataAksesException e) {
            view.tampilkanKesalahan(e.getMessage());
        }
    }

    private void tampilkan() {
        LocalDate dari;
        LocalDate sampai;
        try {
            dari = Format.parseTanggal(view.getDari());
            sampai = Format.parseTanggal(view.getSampai());
        } catch (DateTimeParseException e) {
            view.tampilkanPeringatan("Tanggal harus berformat dd/mm/yyyy, contoh 01/12/2026.");
            return;
        }
        if (dari.isAfter(sampai)) {
            view.tampilkanPeringatan("Tanggal awal tidak boleh setelah tanggal akhir.");
            return;
        }

        LocalDate hariIni = LocalDate.now();
        List<BarisLaporan> peminjaman = dao.peminjaman(dari, sampai, view.getStatus(), hariIni);
        view.tampilkanLaporan(peminjaman, dao.rekapBuku(dari, sampai), hariIni);

        long totalDenda = peminjaman.stream().mapToLong(BarisLaporan::denda).sum();
        view.tampilkanRingkasan(peminjaman.size() + " transaksi, total denda "
                + Format.rupiah(totalDenda));
    }

    private void ekspor() {
        String namaAwal = view.getJudulLaporanAktif().toLowerCase().replace(' ', '_') + ".csv";
        Path file = view.pilihFileCsv(namaAwal);
        if (file == null) {
            return;
        }
        try {
            EksporCsv.tulis(view.getModelAktif(), file);
            view.tampilkanInfo("Laporan disimpan ke " + file.getFileName() + ".");
        } catch (IOException e) {
            view.tampilkanKesalahan("Laporan gagal disimpan: " + e.getMessage());
        }
    }

    private void cetak() {
        String judul = "SiPerpus, " + view.getJudulLaporanAktif() + " " + view.getDari().trim()
                + " sampai " + view.getSampai().trim();
        try {
            if (!view.cetakTabelAktif(judul)) {
                view.tampilkanInfo("Pencetakan dibatalkan.");
            }
        } catch (PrinterException e) {
            view.tampilkanKesalahan("Laporan gagal dicetak: " + e.getMessage());
        }
    }
}
