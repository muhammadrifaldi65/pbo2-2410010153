package id.ac.uniska.pbo2.siperpus.util;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;

class ValidatorTest {

    @ParameterizedTest
    @ValueSource(strings = {"2410010001", " 2410010001 "})
    void npmSepuluhDigitDiterima(String npm) {
        assertNull(Validator.npm(npm));
    }

    @ParameterizedTest
    @ValueSource(strings = {"241001000", "24100100011", "24100100AB"})
    void npmSelainSepuluhDigitDitolak(String npm) {
        assertEquals("NPM harus berisi 10 digit angka", Validator.npm(npm));
    }

    @Test
    void npmBerisiSpasiDianggapKosong() {
        assertEquals("NPM wajib diisi", Validator.npm("   "));
    }

    @Test
    void emailBolehKosong() {
        assertNull(Validator.email(""));
        assertNull(Validator.email(null));
    }

    @ParameterizedTest
    @CsvSource({"siti@contoh.com, true", "siti.rahmah@uniska.ac.id, true",
        "siti@contoh, false", "siti.contoh.com, false"})
    void formatEmail(String email, boolean valid) {
        assertEquals(valid, Validator.email(email) == null);
    }

    @ParameterizedTest
    @CsvSource({"1899, false", "1900, true", "2026, true", "2027, false", "dua ribu, false"})
    void tahunTerbitDalamRentang(String teks, boolean valid) {
        assertEquals(valid, Validator.tahunTerbit(teks, 2026) == null);
    }

    @Test
    void kodeBukuTidakMembedakanHurufBesarKecil() {
        assertNull(Validator.kodeBuku("pbo-001"));
        assertNotNull(Validator.kodeBuku("PBO001"));
        assertNotNull(Validator.kodeBuku("PBO-1"));
    }
}
