package kasirapp.model;

/**
 * Model Pembayaran - membungkus data pembayaran (siapa kasirnya & berapa uang
 * yang dibayarkan) menjadi satu object, supaya method controller tidak
 * menerima parameter primitif satu-satu (int, double, dst) melainkan
 * satu object yang jelas maknanya.
 */
public class Pembayaran {

    private int idUser;
    private double bayar;

    public Pembayaran() {
    }

    public Pembayaran(int idUser, double bayar) {
        this.idUser = idUser;
        this.bayar = bayar;
    }

    public int getIdUser() {
        return idUser;
    }

    public void setIdUser(int idUser) {
        this.idUser = idUser;
    }

    public double getBayar() {
        return bayar;
    }

    public void setBayar(double bayar) {
        this.bayar = bayar;
    }
}
