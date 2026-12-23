package id.ac.uniska.pbo2.siperpus.controller;

import id.ac.uniska.pbo2.siperpus.dao.AnggotaDao;
import id.ac.uniska.pbo2.siperpus.dao.DataAksesException;
import id.ac.uniska.pbo2.siperpus.model.Anggota;
import id.ac.uniska.pbo2.siperpus.view.PanelAnggota;
import java.util.List;

/** Menghubungkan PanelAnggota dengan AnggotaDao. Polanya sama dengan BukuController. */
public class AnggotaController {

    private final AnggotaDao dao;
    private final PanelAnggota view;

    public AnggotaController(AnggotaDao dao, PanelAnggota view) {
        this.dao = dao;
        this.view = view;

        view.getTambahButton().addActionListener(e -> jalankan(this::tambah));
        view.getUbahButton().addActionListener(e -> jalankan(this::ubah));
        view.getHapusButton().addActionListener(e -> jalankan(this::hapus));
        view.getCariButton().addActionListener(e -> segarkan());
        view.getCariField().addActionListener(e -> segarkan());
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
        String kata = view.getKataKunci();
        List<Anggota> data = kata.isEmpty() ? dao.semua() : dao.cari(kata);
        view.tampilkanData(data);
    }

    private void tambah() {
        Anggota isian = null;
        while (true) {
            isian = view.tampilkanDialog("Tambah Anggota", isian);
            if (isian == null) {
                return;
            }
            if (dao.cariNpm(isian.npm()) == null) {
                break;
            }
            view.tampilkanKesalahan("NPM " + isian.npm() + " sudah terdaftar.");
        }
        dao.tambah(isian);
        muatData();
        view.tampilkanInfo("Anggota " + isian.nama() + " berhasil ditambahkan.");
    }

    private void ubah() {
        Anggota lama = view.getAnggotaTerpilih();
        if (lama == null) {
            return;
        }
        Anggota isian = lama;
        while (true) {
            isian = view.tampilkanDialog("Ubah Anggota", isian);
            if (isian == null) {
                return;
            }
            Anggota pemilikNpm = dao.cariNpm(isian.npm());
            if (pemilikNpm == null || pemilikNpm.id() == lama.id()) {
                break;
            }
            view.tampilkanKesalahan("NPM " + isian.npm() + " sudah terdaftar.");
        }
        dao.ubah(isian);
        muatData();
        view.tampilkanInfo("Anggota " + isian.nama() + " berhasil diubah.");
    }

    private void hapus() {
        Anggota anggota = view.getAnggotaTerpilih();
        if (anggota == null) {
            return;
        }
        if (view.konfirmasi("Hapus anggota " + anggota.nama() + "?")) {
            dao.hapus(anggota.id());
            muatData();
            view.tampilkanInfo("Anggota " + anggota.nama() + " berhasil dihapus.");
        }
    }
}
