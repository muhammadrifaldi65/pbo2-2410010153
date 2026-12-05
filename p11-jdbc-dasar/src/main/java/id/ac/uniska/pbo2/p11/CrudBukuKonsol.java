/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package id.ac.uniska.pbo2.p11;

/**
 *
 * @author FERDY
 */
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

/**
 * Operasi CRUD tabel buku dengan PreparedStatement dan try-with-resources. Buku
 * contoh ditambahkan lalu dihapus lagi, sehingga program dapat dijalankan
 * berulang kali.
 */
public class CrudBukuKonsol {

    public static void main(String[] args) throws SQLException {
        tampilkanSemua();
        int id = tambah("PBO-101", "Pemrograman Java Dasar", "Rina Wati", 2024, 3);
        System.out.println("Buku baru disimpan dengan id " + id);
        ubahStok(id, 5);
        cariJudul("java");
        hapus(id);
        tampilkanSemua();
    }

    /**
     * CREATE: menyimpan buku baru dan mengembalikan id yang dibuat MySQL.
     */
    static int tambah(String kode, String judul, String penulis, int tahun, int stok)
            throws SQLException {
        String sql = "INSERT INTO buku (kode, judul, penulis, tahun, stok) "
                + "VALUES (?, ?, ?, ?, ?)";

      

try (Connection conn = KoneksiDatabase.buka(); PreparedStatement ps = conn.prepareStatement(sql,
                Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, kode);
            ps.setString(2, judul);
            ps.setString(3, penulis);
            ps.setInt(4, tahun);
            ps.setInt(5, stok);
            ps.executeUpdate();
            try (ResultSet kunci = ps.getGeneratedKeys()) {
                kunci.next();
                return kunci.getInt(1);

            }
        }
    }

    /**
     * READ: menampilkan semua buku.
     */
    static void tampilkanSemua() throws SQLException {
        String sql = "SELECT id, kode, judul, stok FROM buku ORDER BY kode";
        try (Connection conn = KoneksiDatabase.buka(); PreparedStatement ps = conn.prepareStatement(sql); ResultSet rs = ps.executeQuery()) {
            System.out.println("\nDaftar buku:");
            while (rs.next()) {
                System.out.printf("%3d %-8s %-28s stok %d%n", rs.getInt("id"),
                        rs.getString("kode"), rs.getString("judul"), rs.getInt("stok"));
            }
        }
    }

    /**
     * READ dengan parameter: mencari judul yang mengandung kata tertentu.
     */
    static void cariJudul(String kata) throws SQLException {
        String sql = "SELECT kode, judul FROM buku WHERE judul LIKE ? ORDER BY judul";
        try (Connection conn = KoneksiDatabase.buka(); PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, "%" + kata + "%");
            try (ResultSet rs = ps.executeQuery()) {
                System.out.println("\nHasil pencarian \"" + kata + "\":");
                while (rs.next()) {
                    System.out.println(" " + rs.getString("kode") + " " + rs.getString("judul"));
                }
            }
        }
    }

    /**
     * UPDATE: mengubah stok dan melaporkan jumlah baris yang berubah.
     */
    static void ubahStok(int id, int stok) throws SQLException {
        String sql = "UPDATE buku SET stok = ? WHERE id = ?";
        try (Connection conn = KoneksiDatabase.buka(); PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, stok);
            ps.setInt(2, id);
            int baris = ps.executeUpdate();
            System.out.println("Stok diubah, baris terpengaruh: " + baris);
        }
    }

    /**
     * DELETE: menghapus buku berdasarkan id.
     */
    static void hapus(int id) throws SQLException {
        String sql = "DELETE FROM buku WHERE id = ?";
        try (Connection conn = KoneksiDatabase.buka(); PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            int baris = ps.executeUpdate();
            System.out.println("\nBuku dihapus, baris terpengaruh: " + baris);
        }
    }
}
