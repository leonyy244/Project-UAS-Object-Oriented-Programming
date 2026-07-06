package kasirapp.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import kasirapp.model.Kategori;
import kasirapp.util.Koneksi;

/**
 * Data Access Object untuk tabel kategori (operasi CRUD).
 * Implementasi konkret dari kontrak IKategoriDAO.
 */
public class KategoriDAO implements IKategoriDAO {

    @Override
    public List<Kategori> getAll() {
        List<Kategori> list = new ArrayList<>();
        String sql = "SELECT * FROM kategori ORDER BY nama_kategori";
        try (Connection conn = Koneksi.getConnection();
                PreparedStatement ps = conn.prepareStatement(sql);
                ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                list.add(new Kategori(rs.getInt("id_kategori"), rs.getString("nama_kategori")));
            }
        } catch (SQLException e) {
            System.err.println("Error getAll kategori: " + e.getMessage());
        }
        return list;
    }

    @Override
    public boolean tambah(Kategori kategori) {
        String sql = "INSERT INTO kategori (nama_kategori) VALUES (?)";
        try (Connection conn = Koneksi.getConnection();
                PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, kategori.getNamaKategori());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Error tambah kategori: " + e.getMessage());
            return false;
        }
    }

    @Override
    public boolean update(Kategori kategori) {
        String sql = "UPDATE kategori SET nama_kategori = ? WHERE id_kategori = ?";
        try (Connection conn = Koneksi.getConnection();
                PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, kategori.getNamaKategori());
            ps.setInt(2, kategori.getIdKategori());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Error update kategori: " + e.getMessage());
            return false;
        }
    }

    @Override
    public boolean hapus(int idKategori) {
        String sql = "DELETE FROM kategori WHERE id_kategori = ?";
        try (Connection conn = Koneksi.getConnection();
                PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, idKategori);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Error hapus kategori: " + e.getMessage());
            return false;
        }
    }
}
