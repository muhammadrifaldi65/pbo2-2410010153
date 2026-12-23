package id.ac.uniska.pbo2.siperpus.view;

import id.ac.uniska.pbo2.siperpus.model.Anggota;
import java.util.List;
import javax.swing.table.AbstractTableModel;

/** Menampilkan daftar Anggota di JTable. */
public class AnggotaTableModel extends AbstractTableModel {

    private static final String[] KOLOM = {"NPM", "Nama", "Program Studi", "Email"};
    private List<Anggota> data = List.of();

    public void setData(List<Anggota> dataBaru) {
        data = List.copyOf(dataBaru);
        fireTableDataChanged();
    }

    public Anggota get(int baris) {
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
    public Object getValueAt(int baris, int kolom) {
        Anggota a = data.get(baris);
        return switch (kolom) {
            case 0 -> a.npm();
            case 1 -> a.nama();
            case 2 -> a.prodi();
            default -> a.email() == null ? "" : a.email();
        };
    }
}
