package kasirapp.model;

/**
 * Model DetailTransaksi - merepresentasikan 1 baris item belanja
 * dalam sebuah transaksi (relasi many-to-many antara transaksi & produk).
 */
public class DetailTransaksi {

    private int idDetail;
    private int idTransaksi;
    private int idProduk;
    private String namaProduk; // untuk tampilan keranjang
    private double hargaSatuan;
    private int jumlah;
    private double subtotal;

    public DetailTransaksi() {
    }

    public DetailTransaksi(int idProduk, String namaProduk, double hargaSatuan, int jumlah) {
        this.idProduk = idProduk;
        this.namaProduk = namaProduk;
        this.hargaSatuan = hargaSatuan;
        this.jumlah = jumlah;
        this.subtotal = hargaSatuan * jumlah;
    }

    public int getIdDetail() {
        return idDetail;
    }

    public void setIdDetail(int idDetail) {
        this.idDetail = idDetail;
    }

    public int getIdTransaksi() {
        return idTransaksi;
    }

    public void setIdTransaksi(int idTransaksi) {
        this.idTransaksi = idTransaksi;
    }

    public int getIdProduk() {
        return idProduk;
    }

    public void setIdProduk(int idProduk) {
        this.idProduk = idProduk;
    }

    public String getNamaProduk() {
        return namaProduk;
    }

    public void setNamaProduk(String namaProduk) {
        this.namaProduk = namaProduk;
    }

    public double getHargaSatuan() {
        return hargaSatuan;
    }

    public void setHargaSatuan(double hargaSatuan) {
        this.hargaSatuan = hargaSatuan;
    }

    public int getJumlah() {
        return jumlah;
    }

    public void setJumlah(int jumlah) {
        this.jumlah = jumlah;
        this.subtotal = this.hargaSatuan * jumlah;
    }

    public double getSubtotal() {
        return subtotal;
    }

    public void setSubtotal(double subtotal) {
        this.subtotal = subtotal;
    }
}
