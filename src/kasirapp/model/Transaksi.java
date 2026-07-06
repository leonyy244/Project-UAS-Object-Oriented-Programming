package kasirapp.model;

import java.util.ArrayList;
import java.util.List;

/**
 * Model Transaksi - merepresentasikan 1 transaksi penjualan (header).
 * Memiliki daftar DetailTransaksi (composition: 1 transaksi punya banyak detail).
 */
public class Transaksi {

    private int idTransaksi;
    private int idUser;
    private String namaKasir; // hasil join, untuk laporan
    private String noTransaksi;
    private String tanggal;
    private double totalBelanja;
    private double bayar;
    private double kembalian;
    private List<DetailTransaksi> daftarDetail;

    public Transaksi() {
        this.daftarDetail = new ArrayList<>();
    }

    public int getIdTransaksi() {
        return idTransaksi;
    }

    public void setIdTransaksi(int idTransaksi) {
        this.idTransaksi = idTransaksi;
    }

    public int getIdUser() {
        return idUser;
    }

    public void setIdUser(int idUser) {
        this.idUser = idUser;
    }

    public String getNamaKasir() {
        return namaKasir;
    }

    public void setNamaKasir(String namaKasir) {
        this.namaKasir = namaKasir;
    }

    public String getNoTransaksi() {
        return noTransaksi;
    }

    public void setNoTransaksi(String noTransaksi) {
        this.noTransaksi = noTransaksi;
    }

    public String getTanggal() {
        return tanggal;
    }

    public void setTanggal(String tanggal) {
        this.tanggal = tanggal;
    }

    public double getTotalBelanja() {
        return totalBelanja;
    }

    public void setTotalBelanja(double totalBelanja) {
        this.totalBelanja = totalBelanja;
    }

    public double getBayar() {
        return bayar;
    }

    public void setBayar(double bayar) {
        this.bayar = bayar;
    }

    public double getKembalian() {
        return kembalian;
    }

    public void setKembalian(double kembalian) {
        this.kembalian = kembalian;
    }

    public List<DetailTransaksi> getDaftarDetail() {
        return daftarDetail;
    }

    public void tambahDetail(DetailTransaksi detail) {
        this.daftarDetail.add(detail);
        hitungTotal();
    }

    public void hapusDetail(int index) {
        if (index >= 0 && index < daftarDetail.size()) {
            daftarDetail.remove(index);
            hitungTotal();
        }
    }

    /** Menghitung ulang total belanja dari seluruh item di keranjang. */
    public void hitungTotal() {
        double total = 0;
        for (DetailTransaksi d : daftarDetail) {
            total += d.getSubtotal();
        }
        this.totalBelanja = total;
    }

    public void hitungKembalian() {
        this.kembalian = this.bayar - this.totalBelanja;
    }
}
