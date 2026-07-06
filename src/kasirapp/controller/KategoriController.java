package kasirapp.controller;

import java.util.List;
import kasirapp.dao.IKategoriDAO;
import kasirapp.dao.KategoriDAO;
import kasirapp.model.Kategori;

/**
 * Controller untuk mengelola data kategori.
 * Berisi validasi input sebelum diteruskan ke DAO.
 */
public class KategoriController {

    private final IKategoriDAO kategoriDAO;

    public KategoriController() {
        this.kategoriDAO = new KategoriDAO();
    }

    public List<Kategori> getAllKategori() {
        return kategoriDAO.getAll();
    }

    /**
     * Menyimpan kategori baru.
     * Menerima object Kategori (bukan parameter String/int satu-satu)
     * supaya lebih mudah dikembangkan (misal nanti kategori punya field baru,
     * signature method ini tidak perlu berubah).
     */
    public String tambahKategori(Kategori kategori) {
        String pesanValidasi = validasi(kategori);
        if (pesanValidasi != null) {
            return pesanValidasi;
        }
        kategori.setNamaKategori(kategori.getNamaKategori().trim());
        boolean sukses = kategoriDAO.tambah(kategori);
        return sukses ? null : "Gagal menyimpan kategori.";
    }

    public String updateKategori(Kategori kategori) {
        String pesanValidasi = validasi(kategori);
        if (pesanValidasi != null) {
            return pesanValidasi;
        }
        kategori.setNamaKategori(kategori.getNamaKategori().trim());
        boolean sukses = kategoriDAO.update(kategori);
        return sukses ? null : "Gagal mengubah kategori.";
    }

    private String validasi(Kategori kategori) {
        if (kategori == null || kategori.getNamaKategori() == null
                || kategori.getNamaKategori().trim().isEmpty()) {
            return "Nama kategori tidak boleh kosong.";
        }
        return null;
    }

    public String hapusKategori(int id) {
        boolean sukses = kategoriDAO.hapus(id);
        return sukses ? null : "Gagal menghapus kategori (mungkin masih dipakai produk).";
    }
}
