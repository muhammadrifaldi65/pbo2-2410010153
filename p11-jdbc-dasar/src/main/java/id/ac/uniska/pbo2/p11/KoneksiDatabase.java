/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package id.ac.uniska.pbo2.p11;

/**
 *
 * @author FERDY
 */
import java.io.IOException;
import java.io.Reader;
import java.nio.file.Files;
import java.nio.file.Path;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;

/**
 * Konfigurasi koneksi terpusat. Alamat, user, dan kata sandi dibaca dari
 * config.properties sehingga tidak ditulis di dalam kode dan tidak ikut
 * terunggah ke GitHub.
 */
public final class KoneksiDatabase {

    private static final Path FILE_KONFIGURASI = Path.of("config.properties");

    private KoneksiDatabase() {
// kelas utilitas, tidak perlu dibuat object-nya
    }

    /**
     * Membuka koneksi baru. Pemanggil wajib menutupnya, sebaiknya dengan
     * try-with-resources.
     */
    public static Connection buka() throws SQLException {
        Properties konfigurasi = bacaKonfigurasi();
        return DriverManager.getConnection(
                konfigurasi.getProperty("db.url"),
                konfigurasi.getProperty("db.user"),
                konfigurasi.getProperty("db.password", ""));
    }

    private static Properties bacaKonfigurasi() {
        if (!Files.exists(FILE_KONFIGURASI)) {
            throw new IllegalStateException("File config.properties tidak ditemukan. "
                    + "Salin config.example.properties menjadi config.properties.");
        }
        Properties konfigurasi = new Properties();
        try (Reader reader = Files.newBufferedReader(FILE_KONFIGURASI)) {
            konfigurasi.load(reader);
        } catch (IOException e) {
            throw new IllegalStateException("Gagal membaca config.properties", e);
        }
        return konfigurasi;
    }
}
