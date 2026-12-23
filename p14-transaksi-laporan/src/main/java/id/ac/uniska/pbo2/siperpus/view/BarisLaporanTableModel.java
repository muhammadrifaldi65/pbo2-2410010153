package id.ac.uniska.pbo2.siperpus.view;

import id.ac.uniska.pbo2.siperpus.model.BarisLaporan;
import id.ac.uniska.pbo2.siperpus.util.Format;
import java.time.LocalDate;
import java.util.List;
import javax.swing.table.AbstractTableModel;

/** Menampilkan daftar baris laporan peminjaman di JTable. */
public class BarisLaporanTableModel extends AbstractTableModel {

    private static final String[] KOLOM = {
        "No", "NPM", "Nama", "Kode", "Judul",
        "Tgl Pinjam", "Jatuh Tempo", "Tgl Kembali", "Denda", "Status"
    };

    private List<BarisLaporan> data = List.of();
    private LocalDate acuan = LocalDate.now();

    public void setData(List<BarisLaporan> dataBaru, LocalDate tanggalAcuan) {
        data = List.copyOf(dataBaru);
        acuan = tanggalAcuan;
        fireTableDataChanged();
    }

    public BarisLaporan get(int baris) {
        return data.get(baris);
    }

    @Override
    public int getRowCount() {
        return data.size();
    }

    @Override
    public int getColumnCount() {
        return KOLOM.length;
    }

    @Override
    public String getColumnName(int kolom) {
        return KOLOM[kolom];
    }

    @Override
    public Class<?> getColumnClass(int kolom) {
        return switch (kolom) {
            case 0 -> Integer.class;
            case 8 -> Long.class;
            default -> String.class;
        };
    }

    @Override
    public Object getValueAt(int baris, int kolom) {
        BarisLaporan b = data.get(baris);
        return switch (kolom) {
            case 0 -> b.idPeminjaman();
            case 1 -> b.npm();
            case 2 -> b.namaAnggota();
            case 3 -> b.kodeBuku();
            case 4 -> b.judulBuku();
            case 5 -> Format.tanggal(b.tanggalPinjam());
            case 6 -> Format.tanggal(b.jatuhTempo());
            case 7 -> Format.tanggal(b.tanggalKembali());
            case 8 -> b.denda();
            default -> b.status(acuan);
        };
    }
}
