package id.ac.uniska.pbo2.siperpus.dao.jdbc;

import id.ac.uniska.pbo2.siperpus.config.Database;
import id.ac.uniska.pbo2.siperpus.dao.BukuDao;
import id.ac.uniska.pbo2.siperpus.dao.DataAksesException;
import id.ac.uniska.pbo2.siperpus.model.Buku;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.SQLIntegrityConstraintViolationException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

/** Implementasi BukuDao dengan MySQL. Seluruh SQL tabel buku berada di kelas ini. */
public class BukuDaoJdbc implements BukuDao {

    private static final String SELECT = "SELECT id, kode, judul, penulis, tahun, stok FROM buku";

    @Override
    public List<Buku> semua() {
        return query(SELECT + " ORDER BY kode");
    }

    @Override
    public List<Buku> cari(String kataKunci) {
        String pola = "%" + kataKunci + "%";
        return query(SELECT + " WHERE kode LIKE ? OR judul LIKE ? OR penulis LIKE ? ORDER BY kode",
                pola, pola, pola);
    }

    @Override
    public Buku cariId(int id) {
        List<Buku> hasil = query(SELECT + " WHERE id = ?", id);
        return hasil.isEmpty() ? null : hasil.get(0);
    }

    @Override
    public Buku cariKode(String kode) {
        List<Buku> hasil = query(SELECT + " WHERE kode = ?", kode);
        return hasil.isEmpty() ? null : hasil.get(0);
    }

    @Override
    public Buku tambah(Buku buku) {
        String sql = "INSERT INTO buku (kode, judul, penulis, tahun, stok) VALUES (?, ?, ?, ?, ?)";
        try (Connection conn = Database.buka();
                PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            isiParameter(ps, buku.kode(), buku.judul(), buku.penulis(), buku.tahun(), buku.stok());
            ps.executeUpdate();
            try (ResultSet kunci = ps.getGeneratedKeys()) {
                kunci.next();
                return buku.denganId(kunci.getInt(1));
            }
        } catch (SQLException e) {
            throw new DataAksesException("Buku " + buku.kode() + " gagal disimpan.", e);
        }
    }

    @Override
    public void ubah(Buku buku) {
        String sql = "UPDATE buku SET kode = ?, judul = ?, penulis = ?, tahun = ?, stok = ? "
                + "WHERE id = ?";
        try (Connection conn = Database.buka();
                PreparedStatement ps = conn.prepareStatement(sql)) {
            isiParameter(ps, buku.kode(), buku.judul(), buku.penulis(), buku.tahun(), buku.stok(),
                    buku.id());
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new DataAksesException("Buku " + buku.kode() + " gagal diubah.", e);
        }
    }

    @Override
    public void hapus(int id) {
        try (Connection conn = Database.buka();
                PreparedStatement ps = conn.prepareStatement("DELETE FROM buku WHERE id = ?")) {
            ps.setInt(1, id);
            ps.executeUpdate();
        } catch (SQLIntegrityConstraintViolationException e) {
            // Ditolak foreign key: buku masih dipakai tabel peminjaman
            throw new DataAksesException(
                    "Buku tidak dapat dihapus karena sudah memiliki riwayat peminjaman.", e);
        } catch (SQLException e) {
            throw new DataAksesException("Buku gagal dihapus.", e);
        }
    }

    /** Menjalankan SELECT dengan parameter lalu mengubah setiap baris menjadi object Buku. */
    private List<Buku> query(String sql, Object... parameter) {
        try (Connection conn = Database.buka();
                PreparedStatement ps = conn.prepareStatement(sql)) {
            isiParameter(ps, parameter);
            try (ResultSet rs = ps.executeQuery()) {
                List<Buku> hasil = new ArrayList<>();
                while (rs.next()) {
                    hasil.add(keBuku(rs));
                }
                return hasil;
            }
        } catch (SQLException e) {
            throw new DataAksesException("Data buku gagal dibaca.", e);
        }
    }

    /** Mengisi tanda tanya pada SQL secara berurutan, dimulai dari nomor 1. */
    private static void isiParameter(PreparedStatement ps, Object... nilai) throws SQLException {
        for (int i = 0; i < nilai.length; i++) {
            ps.setObject(i + 1, nilai[i]);
        }
    }

    private static Buku keBuku(ResultSet rs) throws SQLException {
        return new Buku(rs.getInt("id"), rs.getString("kode"), rs.getString("judul"),
                rs.getString("penulis"), rs.getInt("tahun"), rs.getInt("stok"));
    }
}
