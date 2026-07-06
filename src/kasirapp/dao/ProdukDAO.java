package kasirapp.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import kasirapp.model.Produk;
import kasirapp.util.Koneksi;

/**
 * Data Access Object untuk tabel produk (operasi CRUD).
 * Query menggunakan JOIN ke tabel kategori agar nama kategori
 * bisa langsung ditampilkan tanpa query tambahan.
 */
public class ProdukDAO implements IProdukDAO {

    private static final String BASE_SELECT
            = "SELECT p.*, k.nama_kategori FROM produk p "
            + "JOIN kategori k ON p.id_kategori = k.id_kategori ";

    @Override
    public List<Produk> getAll() {
        List<Produk> list = new ArrayList<>();
        String sql = BASE_SELECT + "ORDER BY p.nama_produk";
        try (Connection conn = Koneksi.getConnection();
                PreparedStatement ps = conn.prepareStatement(sql);
                ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                list.add(mapRow(rs));
            }
        } catch (SQLException e) {
            System.err.println("Error getAll produk: " + e.getMessage());
        }
        return list;
    }

    @Override
    public List<Produk> cari(String keyword) {
        List<Produk> list = new ArrayList<>();
        String sql = BASE_SELECT + "WHERE p.nama_produk LIKE ? OR p.kode_produk LIKE ? "
                + "ORDER BY p.nama_produk";
        try (Connection conn = Koneksi.getConnection();
                PreparedStatement ps = conn.prepareStatement(sql)) {

            String like = "%" + keyword + "%";
            ps.setString(1, like);
            ps.setString(2, like);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                list.add(mapRow(rs));
            }
        } catch (SQLException e) {
            System.err.println("Error cari produk: " + e.getMessage());
        }
        return list;
    }

    /**
     * Mengambil data produk per halaman menggunakan LIMIT/OFFSET di query SQL,
     * bukan memotong List di sisi UI/Java. Dengan begitu database hanya
     * mengirim baris yang benar-benar dibutuhkan untuk halaman tersebut.
     */
    @Override
    public List<Produk> getAllPaged(int halaman, int ukuranHalaman) {
        List<Produk> list = new ArrayList<>();
        int offset = hitungOffset(halaman, ukuranHalaman);
        String sql = BASE_SELECT + "ORDER BY p.nama_produk LIMIT ? OFFSET ?";
        try (Connection conn = Koneksi.getConnection();
                PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, ukuranHalaman);
            ps.setInt(2, offset);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                list.add(mapRow(rs));
            }
        } catch (SQLException e) {
            System.err.println("Error getAllPaged produk: " + e.getMessage());
        }
        return list;
    }

    @Override
    public List<Produk> cariPaged(String keyword, int halaman, int ukuranHalaman) {
        List<Produk> list = new ArrayList<>();
        int offset = hitungOffset(halaman, ukuranHalaman);
        String sql = BASE_SELECT + "WHERE p.nama_produk LIKE ? OR p.kode_produk LIKE ? "
                + "ORDER BY p.nama_produk LIMIT ? OFFSET ?";
        try (Connection conn = Koneksi.getConnection();
                PreparedStatement ps = conn.prepareStatement(sql)) {

            String like = "%" + keyword + "%";
            ps.setString(1, like);
            ps.setString(2, like);
            ps.setInt(3, ukuranHalaman);
            ps.setInt(4, offset);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                list.add(mapRow(rs));
            }
        } catch (SQLException e) {
            System.err.println("Error cariPaged produk: " + e.getMessage());
        }
        return list;
    }

    @Override
    public int hitungSemua() {
        String sql = "SELECT COUNT(*) FROM produk";
        try (Connection conn = Koneksi.getConnection();
                PreparedStatement ps = conn.prepareStatement(sql);
                ResultSet rs = ps.executeQuery()) {
            if (rs.next()) {
                return rs.getInt(1);
            }
        } catch (SQLException e) {
            System.err.println("Error hitungSemua produk: " + e.getMessage());
        }
        return 0;
    }

    @Override
    public int hitungHasilCari(String keyword) {
        String sql = "SELECT COUNT(*) FROM produk WHERE nama_produk LIKE ? OR kode_produk LIKE ?";
        try (Connection conn = Koneksi.getConnection();
                PreparedStatement ps = conn.prepareStatement(sql)) {
            String like = "%" + keyword + "%";
            ps.setString(1, like);
            ps.setString(2, like);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return rs.getInt(1);
            }
        } catch (SQLException e) {
            System.err.println("Error hitungHasilCari produk: " + e.getMessage());
        }
        return 0;
    }

    private int hitungOffset(int halaman, int ukuranHalaman) {
        int halamanAman = Math.max(halaman, 1);
        return (halamanAman - 1) * ukuranHalaman;
    }

    @Override
    public boolean tambah(Produk p) {
        String sql = "INSERT INTO produk (id_kategori, kode_produk, nama_produk, harga_beli, harga_jual, stok) "
                + "VALUES (?, ?, ?, ?, ?, ?)";
        try (Connection conn = Koneksi.getConnection();
                PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, p.getIdKategori());
            ps.setString(2, p.getKodeProduk());
            ps.setString(3, p.getNamaProduk());
            ps.setDouble(4, p.getHargaBeli());
            ps.setDouble(5, p.getHargaJual());
            ps.setInt(6, p.getStok());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Error tambah produk: " + e.getMessage());
            return false;
        }
    }

    @Override
    public boolean update(Produk p) {
        String sql = "UPDATE produk SET id_kategori=?, kode_produk=?, nama_produk=?, "
                + "harga_beli=?, harga_jual=?, stok=? WHERE id_produk=?";
        try (Connection conn = Koneksi.getConnection();
                PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, p.getIdKategori());
            ps.setString(2, p.getKodeProduk());
            ps.setString(3, p.getNamaProduk());
            ps.setDouble(4, p.getHargaBeli());
            ps.setDouble(5, p.getHargaJual());
            ps.setInt(6, p.getStok());
            ps.setInt(7, p.getIdProduk());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Error update produk: " + e.getMessage());
            return false;
        }
    }

    @Override
    public boolean hapus(int idProduk) {
        String sql = "DELETE FROM produk WHERE id_produk = ?";
        try (Connection conn = Koneksi.getConnection();
                PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, idProduk);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Error hapus produk: " + e.getMessage());
            return false;
        }
    }

    /** Mengurangi stok produk di database (dipanggil saat transaksi disimpan). */
    @Override
    public boolean updateStok(int idProduk, int stokBaru) {
        String sql = "UPDATE produk SET stok = ? WHERE id_produk = ?";
        try (Connection conn = Koneksi.getConnection();
                PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, stokBaru);
            ps.setInt(2, idProduk);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.err.println("Error update stok: " + e.getMessage());
            return false;
        }
    }

    private Produk mapRow(ResultSet rs) throws SQLException {
        return new Produk(
                rs.getInt("id_produk"),
                rs.getInt("id_kategori"),
                rs.getString("nama_kategori"),
                rs.getString("kode_produk"),
                rs.getString("nama_produk"),
                rs.getDouble("harga_beli"),
                rs.getDouble("harga_jual"),
                rs.getInt("stok")
        );
    }
}
