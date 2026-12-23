package id.ac.uniska.pbo2.siperpus.util;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import javax.swing.table.TableModel;

/** Menyimpan isi TableModel ke file CSV yang dapat dibuka dengan Excel. */
public final class EksporCsv {

    /** Excel dengan pengaturan wilayah Indonesia memakai titik koma sebagai pemisah kolom. */
    static final String PEMISAH = ";";

    /** Penanda UTF-8 di awal file agar huruf dibaca dengan benar oleh Excel. */
    private static final String BOM = "\uFEFF";

    private EksporCsv() {
        // kelas utilitas, tidak perlu dibuat object-nya
    }

    public static void tulis(TableModel model, Path file) throws IOException {
        List<String> baris = new ArrayList<>();

        List<String> judul = new ArrayList<>();
        for (int k = 0; k < model.getColumnCount(); k++) {
            judul.add(sel(model.getColumnName(k)));
        }
        baris.add(String.join(PEMISAH, judul));

        for (int b = 0; b < model.getRowCount(); b++) {
            List<String> isi = new ArrayList<>();
            for (int k = 0; k < model.getColumnCount(); k++) {
                isi.add(sel(model.getValueAt(b, k)));
            }
            baris.add(String.join(PEMISAH, isi));
        }

        Files.writeString(file, BOM + String.join("\r\n", baris) + "\r\n",
                StandardCharsets.UTF_8);
    }

    /** Nilai yang berisi pemisah, tanda petik, atau baris baru dibungkus tanda petik. */
    static String sel(Object nilai) {
        String teks = nilai == null ? "" : nilai.toString();
        if (teks.contains(PEMISAH) || teks.contains("\"") || teks.contains("\n")) {
            return "\"" + teks.replace("\"", "\"\"") + "\"";
        }
        return teks;
    }
}
