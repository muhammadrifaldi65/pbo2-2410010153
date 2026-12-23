package id.ac.uniska.pbo2.siperpus.util;

import java.text.NumberFormat;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.ResolverStyle;
import java.util.Locale;

/** Format tampilan tanggal dan rupiah yang dipakai di seluruh aplikasi. */
public final class Format {

    /** STRICT menolak tanggal yang tidak ada, misalnya 31/02/2026. */
    private static final DateTimeFormatter TANGGAL =
            DateTimeFormatter.ofPattern("dd/MM/uuuu").withResolverStyle(ResolverStyle.STRICT);
    private static final NumberFormat ANGKA =
            NumberFormat.getIntegerInstance(Locale.forLanguageTag("id-ID"));

    private Format() {
        // kelas utilitas, tidak perlu dibuat object-nya
    }

    /** Contoh: 2026-12-01 menjadi 01/12/2026. Tanggal null menjadi teks kosong. */
    public static String tanggal(LocalDate tanggal) {
        return tanggal == null ? "" : TANGGAL.format(tanggal);
    }

    /** Membaca tanggal dd/mm/yyyy. Melempar DateTimeParseException jika tidak valid. */
    public static LocalDate parseTanggal(String teks) {
        return LocalDate.parse(teks.trim(), TANGGAL);
    }

    /** Contoh: 125000 menjadi Rp125.000 */
    public static String rupiah(long nilai) {
        return "Rp" + ANGKA.format(nilai);
    }
}
