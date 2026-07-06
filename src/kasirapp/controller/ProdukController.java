package kasirapp.controller;

import java.util.List;
import kasirapp.dao.IProdukDAO;
import kasirapp.dao.ProdukDAO;
import kasirapp.model.Produk;

/**
 * Controller untuk mengelola data produk (CRUD + pencarian + pagination).
 */
public class ProdukController {

    /** Jumlah baris per halaman untuk daftar produk. */
    public static final int UKURAN_HALAMAN = 5;

    private final IProdukDAO produkDAO;

    public ProdukController() {
        this.produkDAO = new ProdukDAO();
    }

    public List<Produk> getAllProduk() {
        return produkDAO.getAll();
    }

    public List<Produk> cariProduk(String keyword) {
        if (keyword == null || keyword.trim().isEmpty()) {
            return getAllProduk();
        }
        return produkDAO.cari(keyword.trim());
    }

    /** Mengambil daftar produk untuk halaman tertentu (pagination di sisi database). */
    public List<Produk> getProdukPerHalaman(int halaman) {
        return produkDAO.getAllPaged(halaman, UKURAN_HALAMAN);
    }

    /** Mengambil hasil pencarian untuk halaman tertentu. */
    public List<Produk> cariProdukPerHalaman(String keyword, int halaman) {
        if (keyword == null || keyword.trim().isEmpty()) {
            return getProdukPerHalaman(halaman);
        }
        return produkDAO.cariPaged(keyword.trim(), halaman, UKURAN_HALAMAN);
    }

    /** Menghitung total halaman untuk daftar produk (tanpa filter pencarian). */
    public int getTotalHalaman() {
        int total = produkDAO.hitungSemua();
        return hitungTotalHalaman(total);
    }

    /** Menghitung total halaman untuk hasil pencarian tertentu. */
    public int getTotalHalamanCari(String keyword) {
        if (keyword == null || keyword.trim().isEmpty()) {
            return getTotalHalaman();
        }
        int total = produkDAO.hitungHasilCari(keyword.trim());
        return hitungTotalHalaman(total);
    }

    private int hitungTotalHalaman(int totalBaris) {
        if (totalBaris <= 0) {
            return 1;
        }
        return (int) Math.ceil((double) totalBaris / UKURAN_HALAMAN);
    }

    public String tambahProduk(Produk produk) {
        String pesanValidasi = validasi(produk);
        if (pesanValidasi != null) {
            return pesanValidasi;
        }
        boolean sukses = produkDAO.tambah(produk);
        return sukses ? null : "Gagal menyimpan produk. Pastikan kode produk belum dipakai.";
    }

    public String updateProduk(Produk produk) {
        String pesanValidasi = validasi(produk);
        if (pesanValidasi != null) {
            return pesanValidasi;
        }
        boolean sukses = produkDAO.update(produk);
        return sukses ? null : "Gagal mengubah produk.";
    }

    public String hapusProduk(int idProduk) {
        boolean sukses = produkDAO.hapus(idProduk);
        return sukses ? null : "Gagal menghapus produk.";
    }

    /** Validasi input produk sebelum disimpan (Clean Code: business rule terpusat). */
    private String validasi(Produk p) {
        if (p.getKodeProduk() == null || p.getKodeProduk().trim().isEmpty()) {
            return "Kode produk tidak boleh kosong.";
        }
        if (p.getNamaProduk() == null || p.getNamaProduk().trim().isEmpty()) {
            return "Nama produk tidak boleh kosong.";
        }
        if (p.getHargaJual() <= 0) {
            return "Harga jual harus lebih dari 0.";
        }
        if (p.getHargaJual() < p.getHargaBeli()) {
            return "Harga jual tidak boleh lebih kecil dari harga beli.";
        }
        if (p.getStok() < 0) {
            return "Stok tidak boleh negatif.";
        }
        return null; // valid
    }
}
