package kasirapp.dao;

import java.util.List;
import kasirapp.model.DetailTransaksi;
import kasirapp.model.Transaksi;

/**
 * Kontrak (interface) untuk penyimpanan transaksi dan pengambilan riwayat.
 */
public interface ITransaksiDAO {

    boolean simpanTransaksi(Transaksi transaksi);

    List<Transaksi> getRiwayat();

    /**
     * Mengambil riwayat transaksi dengan pagination.
     * @param halaman halaman ke berapa, dimulai dari 1
     * @param ukuranHalaman jumlah baris per halaman
     */
    List<Transaksi> getRiwayatPaged(int halaman, int ukuranHalaman);

    /** Menghitung total baris riwayat transaksi (untuk keperluan pagination). */
    int hitungRiwayat();

    List<DetailTransaksi> getDetailByTransaksi(int idTransaksi);

    String generateNoTransaksi();
}
