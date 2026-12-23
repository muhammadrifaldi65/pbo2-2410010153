package id.ac.uniska.pbo2.siperpus.dao;

/**
 * Kegagalan saat membaca atau menyimpan data, misalnya MySQL mati atau query salah.
 * Dibuat unchecked agar interface DAO tidak bergantung pada SQLException milik JDBC.
 */
public class DataAksesException extends RuntimeException {

    public DataAksesException(String pesan, Throwable penyebab) {
        super(pesan, penyebab);
    }
}
