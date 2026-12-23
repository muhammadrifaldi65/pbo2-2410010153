package id.ac.uniska.pbo2.siperpus.view;

import id.ac.uniska.pbo2.siperpus.model.RekapBuku;
import java.util.List;
import javax.swing.table.AbstractTableModel;

/** Tabel rekap jumlah peminjaman dan total denda per buku. */
public class RekapBukuTableModel extends AbstractTableModel {

    private static final String[] KOLOM = {"Kode", "Judul", "Jumlah Dipinjam", "Total Denda"};
    private List<RekapBuku> data = List.of();

    public void setData(List<RekapBuku> dataBaru) {
        data = List.copyOf(dataBaru);
        fireTableDataChanged();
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
            case 2 -> Integer.class;
            case 3 -> Long.class;
            default -> String.class;
        };
    }

    @Override
    public Object getValueAt(int baris, int kolom) {
        RekapBuku r = data.get(baris);
        return switch (kolom) {
            case 0 -> r.kode();
            case 1 -> r.judul();
            case 2 -> r.jumlahPinjam();
            default -> r.totalDenda();
        };
    }
}
