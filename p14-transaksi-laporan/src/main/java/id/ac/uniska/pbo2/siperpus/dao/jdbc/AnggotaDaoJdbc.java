package id.ac.uniska.pbo2.siperpus.dao.jdbc;

import id.ac.uniska.pbo2.siperpus.config.Database;
import id.ac.uniska.pbo2.siperpus.dao.AnggotaDao;
import id.ac.uniska.pbo2.siperpus.dao.DataAksesException;
import id.ac.uniska.pbo2.siperpus.model.Anggota;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.SQLIntegrityConstraintViolationException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

/** Implementasi AnggotaDao dengan MySQL. Seluruh SQL tabel anggota berada di kelas ini. */
public class AnggotaDaoJdbc implements AnggotaDao {

    private static final String SELECT = "SELECT id, npm, nama, prodi, email FROM anggota";

    @Override
    public List<Anggota> semua() {
        return query(SELECT + " ORDER BY npm");
    }

    @Override
    public List<Anggota> cari(String kataKunci) {
        String pola = "%" + kataKunci + "%";
        return query(SELECT + " WHERE npm LIKE ? OR nama LIKE ? ORDER BY npm", pola, pola);
    }

    @Override
    public Anggota cariId(int id) {
        List<Anggota> hasil = query(SELECT + " WHERE id = ?", id);
        return hasil.isEmpty() ? null : hasil.get(0);
    }

    @Override
    public Anggota cariNpm(String npm) {
        List<Anggota> hasil = query(SELECT + " WHERE npm = ?", npm);
        return hasil.isEmpty() ? null : hasil.get(0);
    }

    @Override
    public Anggota tambah(Anggota anggota) {
        String sql = "INSERT INTO anggota (npm, nama, prodi, email) VALUES (?, ?, ?, ?)";
        try (Connection conn = Database.buka();
                PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            isiParameter(ps, anggota.npm(), anggota.nama(), anggota.prodi(), anggota.email());
            ps.executeUpdate();
            try (ResultSet kunci = ps.getGeneratedKeys()) {
                kunci.next();
                return anggota.denganId(kunci.getInt(1));
            }
        } catch (SQLException e) {
            throw new DataAksesException("Anggota " + anggota.npm() + " gagal disimpan.", e);
        }
    }

    @Override
    public void ubah(Anggota anggota) {
        String sql = "UPDATE anggota SET npm = ?, nama = ?, prodi = ?, email = ? WHERE id = ?";
        try (Connection conn = Database.buka();
                PreparedStatement ps = conn.prepareStatement(sql)) {
            isiParameter(ps, anggota.npm(), anggota.nama(), anggota.prodi(), anggota.email(),
                    anggota.id());
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new DataAksesException("Anggota " + anggota.npm() + " gagal diubah.", e);
        }
    }

    @Override
    public void hapus(int id) {
        try (Connection conn = Database.buka();
                PreparedStatement ps = conn.prepareStatement("DELETE FROM anggota WHERE id = ?")) {
            ps.setInt(1, id);
            ps.executeUpdate();
        } catch (SQLIntegrityConstraintViolationException e) {
            throw new DataAksesException(
                    "Anggota tidak dapat dihapus karena sudah memiliki riwayat peminjaman.", e);
        } catch (SQLException e) {
            throw new DataAksesException("Anggota gagal dihapus.", e);
        }
    }

    private List<Anggota> query(String sql, Object... parameter) {
        try (Connection conn = Database.buka();
                PreparedStatement ps = conn.prepareStatement(sql)) {
            isiParameter(ps, parameter);
            try (ResultSet rs = ps.executeQuery()) {
                List<Anggota> hasil = new ArrayList<>();
                while (rs.next()) {
                    hasil.add(keAnggota(rs));
                }
                return hasil;
            }
        } catch (SQLException e) {
            throw new DataAksesException("Data anggota gagal dibaca.", e);
        }
    }

    private static void isiParameter(PreparedStatement ps, Object... nilai) throws SQLException {
        for (int i = 0; i < nilai.length; i++) {
            ps.setObject(i + 1, nilai[i]);
        }
    }

    private static Anggota keAnggota(ResultSet rs) throws SQLException {
        return new Anggota(rs.getInt("id"), rs.getString("npm"), rs.getString("nama"),
                rs.getString("prodi"), rs.getString("email"));
    }
}
