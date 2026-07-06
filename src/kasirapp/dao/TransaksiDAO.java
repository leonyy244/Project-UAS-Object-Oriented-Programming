package kasirapp.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import kasirapp.model.DetailTransaksi;
import kasirapp.model.Transaksi;
import kasirapp.util.Koneksi;

/**
 * Data Access Object untuk transaksi + detail_transaksi.
 * Menyimpan header & detail dalam satu database transaction (ACID)
 * supaya data konsisten (kalau salah satu gagal, semua di-rollback).
 */
public class TransaksiDAO implements ITransaksiDAO {

    @Override
    public boolean simpanTransaksi(Transaksi transaksi) {
        String sqlHeader = "INSERT INTO transaksi (id_user, no_transaksi, total_belanja, bayar, kembalian) "
                + "VALUES (?, ?, ?, ?, ?)";
        String sqlDetail = "INSERT INTO detail_transaksi (id_transaksi, id_produk, harga_satuan, jumlah, subtotal) "
                + "VALUES (?, ?, ?, ?, ?)";
        String sqlUpdateStok = "UPDATE produk SET stok = stok - ? WHERE id_produk = ?";

        Connection conn = Koneksi.getConnection();
        try {
            conn.setAutoCommit(false); // mulai transaction

            int idTransaksiBaru;
            try (PreparedStatement psHeader = conn.prepareStatement(sqlHeader, Statement.RETURN_GENERATED_KEYS)) {
                psHeader.setInt(1, transaksi.getIdUser());
                psHeader.setString(2, transaksi.getNoTransaksi());
                psHeader.setDouble(3, transaksi.getTotalBelanja());
                psHeader.setDouble(4, transaksi.getBayar());
                psHeader.setDouble(5, transaksi.getKembalian());
                psHeader.executeUpdate();

                ResultSet keys = psHeader.getGeneratedKeys();
                if (keys.next()) {
                    idTransaksiBaru = keys.getInt(1);
                } else {
                    throw new SQLException("Gagal mendapatkan ID transaksi baru.");
                }
            }

            try (PreparedStatement psDetail = conn.prepareStatement(sqlDetail);
                    PreparedStatement psStok = conn.prepareStatement(sqlUpdateStok)) {

                for (DetailTransaksi d : transaksi.getDaftarDetail()) {
                    psDetail.setInt(1, idTransaksiBaru);
                    psDetail.setInt(2, d.getIdProduk());
                    psDetail.setDouble(3, d.getHargaSatuan());
                    psDetail.setInt(4, d.getJumlah());
                    psDetail.setDouble(5, d.getSubtotal());
                    psDetail.addBatch();

                    psStok.setInt(1, d.getJumlah());
                    psStok.setInt(2, d.getIdProduk());
                    psStok.addBatch();
                }
                psDetail.executeBatch();
                psStok.executeBatch();
            }

            conn.commit(); // semua sukses -> simpan permanen
            return true;

        } catch (SQLException e) {
            try {
                conn.rollback(); // ada yang gagal -> batalkan semua
            } catch (SQLException ex) {
                System.err.println("Rollback gagal: " + ex.getMessage());
            }
            System.err.println("Error simpan transaksi: " + e.getMessage());
            return false;
        } finally {
            try {
                conn.setAutoCommit(true);
            } catch (SQLException ex) {
                System.err.println("Gagal reset autocommit: " + ex.getMessage());
            }
        }
    }

    @Override
    public List<Transaksi> getRiwayat() {
        List<Transaksi> list = new ArrayList<>();
        String sql = "SELECT t.*, u.nama_lengkap FROM transaksi t "
                + "JOIN users u ON t.id_user = u.id_user "
                + "ORDER BY t.tanggal DESC";
        try (Connection conn = Koneksi.getConnection();
                PreparedStatement ps = conn.prepareStatement(sql);
                ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                list.add(mapRowTransaksi(rs));
            }
        } catch (SQLException e) {
            System.err.println("Error getRiwayat: " + e.getMessage());
        }
        return list;
    }

    /**
     * Mengambil riwayat transaksi per halaman menggunakan LIMIT/OFFSET di SQL
     * (pagination di sisi database, bukan cuma memotong List di UI).
     */
    @Override
    public List<Transaksi> getRiwayatPaged(int halaman, int ukuranHalaman) {
        List<Transaksi> list = new ArrayList<>();
        int halamanAman = Math.max(halaman, 1);
        int offset = (halamanAman - 1) * ukuranHalaman;
        String sql = "SELECT t.*, u.nama_lengkap FROM transaksi t "
                + "JOIN users u ON t.id_user = u.id_user "
                + "ORDER BY t.tanggal DESC LIMIT ? OFFSET ?";
        try (Connection conn = Koneksi.getConnection();
                PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, ukuranHalaman);
            ps.setInt(2, offset);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                list.add(mapRowTransaksi(rs));
            }
        } catch (SQLException e) {
            System.err.println("Error getRiwayatPaged: " + e.getMessage());
        }
        return list;
    }

    @Override
    public int hitungRiwayat() {
        String sql = "SELECT COUNT(*) FROM transaksi";
        try (Connection conn = Koneksi.getConnection();
                PreparedStatement ps = conn.prepareStatement(sql);
                ResultSet rs = ps.executeQuery()) {
            if (rs.next()) {
                return rs.getInt(1);
            }
        } catch (SQLException e) {
            System.err.println("Error hitungRiwayat: " + e.getMessage());
        }
        return 0;
    }

    private Transaksi mapRowTransaksi(ResultSet rs) throws SQLException {
        Transaksi t = new Transaksi();
        t.setIdTransaksi(rs.getInt("id_transaksi"));
        t.setIdUser(rs.getInt("id_user"));
        t.setNamaKasir(rs.getString("nama_lengkap"));
        t.setNoTransaksi(rs.getString("no_transaksi"));
        t.setTanggal(rs.getTimestamp("tanggal").toString());
        t.setTotalBelanja(rs.getDouble("total_belanja"));
        t.setBayar(rs.getDouble("bayar"));
        t.setKembalian(rs.getDouble("kembalian"));
        return t;
    }

    @Override
    public List<DetailTransaksi> getDetailByTransaksi(int idTransaksi) {
        List<DetailTransaksi> list = new ArrayList<>();
        String sql = "SELECT dt.*, p.nama_produk FROM detail_transaksi dt "
                + "JOIN produk p ON dt.id_produk = p.id_produk "
                + "WHERE dt.id_transaksi = ?";
        try (Connection conn = Koneksi.getConnection();
                PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, idTransaksi);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                DetailTransaksi d = new DetailTransaksi();
                d.setIdDetail(rs.getInt("id_detail"));
                d.setIdTransaksi(rs.getInt("id_transaksi"));
                d.setIdProduk(rs.getInt("id_produk"));
                d.setNamaProduk(rs.getString("nama_produk"));
                d.setHargaSatuan(rs.getDouble("harga_satuan"));
                d.setJumlah(rs.getInt("jumlah"));
                d.setSubtotal(rs.getDouble("subtotal"));
                list.add(d);
            }
        } catch (SQLException e) {
            System.err.println("Error getDetailByTransaksi: " + e.getMessage());
        }
        return list;
    }

    /** Membuat nomor transaksi unik berdasarkan timestamp. */
    @Override
    public String generateNoTransaksi() {
        return "TRX-" + System.currentTimeMillis();
    }
}
