package id.ac.uniska.pbo2.p11;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author FERDY
 */
import id.ac.uniska.pbo2.p11.KoneksiDatabase;
import java.sql.Connection;
import java.sql.DatabaseMetaData;
import java.sql.SQLException;

/**
 * Langkah pertama: memastikan aplikasi dapat terhubung ke MySQL.
 */
public class UjiKoneksi {

    public static void main(String[] args) {
        try (Connection conn = KoneksiDatabase.buka()) {
            DatabaseMetaData info = conn.getMetaData();
            System.out.println("Terhubung ke " + info.getDatabaseProductName()
                    + " " + info.getDatabaseProductVersion());
            System.out.println("Database aktif: " + conn.getCatalog());
        } catch (SQLException e) {
            System.out.println("Koneksi gagal: " + e.getMessage());
        }
    }
}
