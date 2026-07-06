package kasirapp.model;

/**
 * Model Produk - merepresentasikan tabel produk.
 * Berelasi dengan Kategori (many-to-one).
 */
public class Produk {

    private int idProduk;
    private int idKategori;
    private String namaKategori; // hasil join, untuk ditampilkan di tabel
    private String kodeProduk;
    private String namaProduk;
    private double hargaBeli;
    private double hargaJual;
    private int stok;

    public Produk() {
    }

    public Produk(int idProduk, int idKategori, String namaKategori, String kodeProduk,
            String namaProduk, double hargaBeli, double hargaJual, int stok) {
        this.idProduk = idProduk;
        this.idKategori = idKategori;
        this.namaKategori = namaKategori;
        this.kodeProduk = kodeProduk;
        this.namaProduk = namaProduk;
        this.hargaBeli = hargaBeli;
        this.hargaJual = hargaJual;
        this.stok = stok;
    }

    public int getIdProduk() {
        return idProduk;
    }

    public void setIdProduk(int idProduk) {
        this.idProduk = idProduk;
    }

    public int getIdKategori() {
        return idKategori;
    }

    public void setIdKategori(int idKategori) {
        this.idKategori = idKategori;
    }

    public String getNamaKategori() {
        return namaKategori;
    }

    public void setNamaKategori(String namaKategori) {
        this.namaKategori = namaKategori;
    }

    public String getKodeProduk() {
        return kodeProduk;
    }

    public void setKodeProduk(String kodeProduk) {
        this.kodeProduk = kodeProduk;
    }

    public String getNamaProduk() {
        return namaProduk;
    }

    public void setNamaProduk(String namaProduk) {
        this.namaProduk = namaProduk;
    }

    public double getHargaBeli() {
        return hargaBeli;
    }

    public void setHargaBeli(double hargaBeli) {
        this.hargaBeli = hargaBeli;
    }

    public double getHargaJual() {
        return hargaJual;
    }

    public void setHargaJual(double hargaJual) {
        this.hargaJual = hargaJual;
    }

    public int getStok() {
        return stok;
    }

    public void setStok(int stok) {
        this.stok = stok;
    }

    /**
     * Mengurangi stok setelah transaksi. Validasi ada di sini
     * (business rule menempel pada objeknya sendiri -> OOP).
     */
    public boolean kurangiStok(int jumlah) {
        if (jumlah <= 0 || jumlah > this.stok) {
            return false;
        }
        this.stok -= jumlah;
        return true;
    }

    @Override
    public String toString() {
        return namaProduk;
    }
}
