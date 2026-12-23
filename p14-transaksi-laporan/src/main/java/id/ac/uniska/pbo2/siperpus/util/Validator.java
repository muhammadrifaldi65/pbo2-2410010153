package id.ac.uniska.pbo2.siperpus.util;

/**
 * Aturan format isian form. Setiap method mengembalikan pesan kesalahan,
 * atau null jika nilai sudah benar. Tidak bergantung pada Swing sehingga mudah diuji.
 */
public final class Validator {

    private Validator() {
        // kelas utilitas, tidak perlu dibuat object-nya
    }

    public static String wajibDiisi(String nilai, String namaIsian) {
        if (nilai == null || nilai.isBlank()) {
            return namaIsian + " wajib diisi";
        }
        return null;
    }

    public static String npm(String npm) {
        String kosong = wajibDiisi(npm, "NPM");
        if (kosong != null) {
            return kosong;
        }
        return npm.trim().matches("\\d{10}") ? null : "NPM harus berisi 10 digit angka";
    }

    /** Email boleh kosong. Jika diisi, formatnya harus benar. */
    public static String email(String email) {
        if (email == null || email.isBlank()) {
            return null;
        }
        return email.trim().matches("[\\w.+-]+@[\\w-]+(\\.[\\w-]+)+")
                ? null : "Format email belum benar, contoh: nama@contoh.com";
    }

    public static String kodeBuku(String kode) {
        String kosong = wajibDiisi(kode, "Kode");
        if (kosong != null) {
            return kosong;
        }
        return kode.trim().toUpperCase().matches("[A-Z]{2,4}-\\d{3}")
                ? null : "Kode berisi 2 sampai 4 huruf, tanda minus, dan 3 angka";
    }

    public static String tahunTerbit(String teks, int tahunIni) {
        String pesan = "Tahun terbit berupa angka 1900 sampai " + tahunIni;
        try {
            int tahun = Integer.parseInt(teks.trim());
            return (tahun >= 1900 && tahun <= tahunIni) ? null : pesan;
        } catch (NumberFormatException | NullPointerException e) {
            return pesan;
        }
    }
}
