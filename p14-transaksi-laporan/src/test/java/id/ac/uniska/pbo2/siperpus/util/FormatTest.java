package id.ac.uniska.pbo2.siperpus.util;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

class FormatTest {

    @Test
    void tanggalDitampilkanHariBulanTahun() {
        assertEquals("01/12/2026", Format.tanggal(LocalDate.of(2026, 12, 1)));
        assertEquals("", Format.tanggal(null));
    }

    @Test
    void tanggalDibacaDariTeks() {
        assertEquals(LocalDate.of(2026, 12, 1), Format.parseTanggal(" 01/12/2026 "));
    }

    @ParameterizedTest
    @ValueSource(strings = {"31/02/2026", "2026-12-01", "1/12/2026", ""})
    void tanggalTidakValidDitolak(String teks) {
        assertThrows(DateTimeParseException.class, () -> Format.parseTanggal(teks));
    }

    @Test
    void rupiahMemakaiTitikRibuan() {
        assertEquals("Rp125.000", Format.rupiah(125_000));
        assertEquals("Rp0", Format.rupiah(0));
    }
}
