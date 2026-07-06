package kasirapp.dao;

import java.util.List;
import kasirapp.model.Kategori;

/**
 * Kontrak (interface) untuk operasi CRUD data kategori.
 * Controller bergantung pada interface ini (abstraction), bukan pada
 * implementasi konkretnya (dependency inversion) sehingga implementasi
 * bisa diganti (misal ke sumber data lain) tanpa mengubah Controller.
 */
public interface IKategoriDAO {

    List<Kategori> getAll();

    boolean tambah(Kategori kategori);

    boolean update(Kategori kategori);

    boolean hapus(int idKategori);
}
