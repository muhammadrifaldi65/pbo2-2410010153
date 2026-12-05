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
 * Membandingkan query yang disusun dengan menggabungkan String dan query dengan
 * PreparedStatement. Input berisi tanda petik dan komentar SQL dapat membuat
 * login berhasil tanpa kata sandi.
 */
public class DemoSqlInjection {

    public static void main(String[] args) throws SQLException {
        String username = "admin' -- ";
        String password = "tebakan";
        System.out.println("Username yang diketik: " + username);
        System.out.println("Login dengan penggabungan String: "
                + (loginTidakAman(username, password) ? "BERHASIL" : "ditolak"));
        System.out.println("Login dengan PreparedStatement : "
                + (loginAman(username, password) ? "BERHASIL" : "ditolak"));
    }

    /**
     * Jangan ditiru: input pengguna digabung langsung ke dalam teks SQL.
     */
    static boolean loginTidakAman(String username, String password) throws SQLException {
        String sql = "SELECT COUNT(*) FROM pengguna WHERE username = '" + username
                + "' AND password_hash = SHA2('" + password + "', 256)";
        System.out.println("SQL yang dikirim: " + sql);
        try (Connection conn = KoneksiDatabase.buka(); Statement st = conn.createStatement(); ResultSet rs = st.executeQuery(sql)) {
            rs.next();
            return rs.getInt(1) > 0;
        }
    }

    /**
     * Aman: nilai dikirim terpisah dari perintah SQL, sehingga tanda petik
     * tidak berpengaruh.
     */
    static boolean loginAman(String username, String password) throws SQLException {


String sql = "SELECT COUNT(*) FROM pengguna WHERE username = ? "
                + "AND password_hash = SHA2(?, 256)";
        try (Connection conn = KoneksiDatabase.buka(); PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, username);
            ps.setString(2, password);
            try (ResultSet rs = ps.executeQuery()) {
                rs.next();
                return rs.getInt(1) > 0;
            }
        }
    }
}
