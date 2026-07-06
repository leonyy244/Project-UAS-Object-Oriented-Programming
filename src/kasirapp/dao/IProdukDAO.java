package kasirapp.dao;

import java.util.List;
import kasirapp.model.Produk;

/**
 * Kontrak (interface) untuk operasi CRUD, pencarian, dan pagination data produk.
 */
public interface IProdukDAO {

    List<Produk> getAll();

    List<Produk> cari(String keyword);

    /**
     * Mengambil data produk dengan pagination.
     * @param halaman halaman ke berapa, dimulai dari 1
     * @param ukuranHalaman jumlah baris per halaman
     */
    List<Produk> getAllPaged(int halaman, int ukuranHalaman);

    /**
     * Mengambil hasil pencarian dengan pagination.
     */
    List<Produk> cariPaged(String keyword, int halaman, int ukuranHalaman);

    /** Menghitung total baris produk (untuk keperluan pagination / jumlah halaman). */
    int hitungSemua();

    /** Menghitung total baris hasil pencarian (untuk keperluan pagination). */
    int hitungHasilCari(String keyword);

    boolean tambah(Produk p);

    boolean update(Produk p);

    boolean hapus(int idProduk);

    boolean updateStok(int idProduk, int stokBaru);
}
