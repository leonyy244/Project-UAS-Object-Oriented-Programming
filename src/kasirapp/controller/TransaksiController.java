package kasirapp.controller;

import java.util.List;
import kasirapp.dao.IProdukDAO;
import kasirapp.dao.ITransaksiDAO;
import kasirapp.dao.ProdukDAO;
import kasirapp.dao.TransaksiDAO;
import kasirapp.model.DetailTransaksi;
import kasirapp.model.Pembayaran;
import kasirapp.model.Produk;
import kasirapp.model.Transaksi;

/**
 * Controller untuk proses transaksi kasir (POS).
 * Mengatur keranjang belanja, validasi stok, dan penyimpanan transaksi.
 */
public class TransaksiController {

    /** Jumlah baris per halaman untuk riwayat transaksi. */
    public static final int UKURAN_HALAMAN = 5;

    private final ITransaksiDAO transaksiDAO;
    private final IProdukDAO produkDAO;
    private Transaksi transaksiAktif;

    public TransaksiController() {
        this.transaksiDAO = new TransaksiDAO();
        this.produkDAO = new ProdukDAO();
        mulaiTransaksiBaru();
    }

    public void mulaiTransaksiBaru() {
        this.transaksiAktif = new Transaksi();
    }

    public Transaksi getTransaksiAktif() {
        return transaksiAktif;
    }

    /** Menambahkan produk ke keranjang, dengan validasi stok. */
    public String tambahKeKeranjang(Produk produk, int jumlah) {
        if (jumlah <= 0) {
            return "Jumlah harus lebih dari 0.";
        }
        if (jumlah > produk.getStok()) {
            return "Stok tidak mencukupi. Sisa stok: " + produk.getStok();
        }

        // jika produk sudah ada di keranjang, tambahkan jumlahnya
        for (DetailTransaksi d : transaksiAktif.getDaftarDetail()) {
            if (d.getIdProduk() == produk.getIdProduk()) {
                int totalJumlah = d.getJumlah() + jumlah;
                if (totalJumlah > produk.getStok()) {
                    return "Total jumlah melebihi stok yang tersedia.";
                }
                d.setJumlah(totalJumlah);
                transaksiAktif.hitungTotal();
                return null;
            }
        }

        DetailTransaksi detail = new DetailTransaksi(
                produk.getIdProduk(), produk.getNamaProduk(), produk.getHargaJual(), jumlah);
        transaksiAktif.tambahDetail(detail);
        return null;
    }

    public void hapusDariKeranjang(int index) {
        transaksiAktif.hapusDetail(index);
    }

    /**
     * Menyimpan transaksi ke database.
     * Menerima object Pembayaran (bukan parameter int idUser, double bayar
     * terpisah) supaya konsisten dengan prinsip "object, bukan parameter".
     * @return null jika sukses, atau pesan error jika gagal.
     */
    public String prosesTransaksi(Pembayaran pembayaran) {
        if (transaksiAktif.getDaftarDetail().isEmpty()) {
            return "Keranjang masih kosong.";
        }
        if (pembayaran.getBayar() < transaksiAktif.getTotalBelanja()) {
            return "Uang bayar kurang dari total belanja.";
        }

        transaksiAktif.setIdUser(pembayaran.getIdUser());
        transaksiAktif.setNoTransaksi(transaksiDAO.generateNoTransaksi());
        transaksiAktif.setBayar(pembayaran.getBayar());
        transaksiAktif.hitungKembalian();

        boolean sukses = transaksiDAO.simpanTransaksi(transaksiAktif);
        if (!sukses) {
            return "Gagal menyimpan transaksi ke database.";
        }

        mulaiTransaksiBaru(); // reset keranjang untuk transaksi berikutnya
        return null;
    }

    public List<Transaksi> getRiwayatTransaksi() {
        return transaksiDAO.getRiwayat();
    }

    /** Mengambil riwayat transaksi untuk halaman tertentu (pagination di sisi database). */
    public List<Transaksi> getRiwayatPerHalaman(int halaman) {
        return transaksiDAO.getRiwayatPaged(halaman, UKURAN_HALAMAN);
    }

    /** Menghitung total halaman riwayat transaksi. */
    public int getTotalHalamanRiwayat() {
        int total = transaksiDAO.hitungRiwayat();
        if (total <= 0) {
            return 1;
        }
        return (int) Math.ceil((double) total / UKURAN_HALAMAN);
    }

    public List<DetailTransaksi> getDetailTransaksi(int idTransaksi) {
        return transaksiDAO.getDetailByTransaksi(idTransaksi);
    }

    public List<Produk> getSemuaProduk() {
        return produkDAO.getAll();
    }

    public List<Produk> cariProduk(String keyword) {
        return produkDAO.cari(keyword);
    }
}
