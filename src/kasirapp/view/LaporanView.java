package kasirapp.view;

import java.text.NumberFormat;
import java.util.List;
import java.util.Locale;
import kasirapp.controller.TransaksiController;
import kasirapp.model.DetailTransaksi;
import kasirapp.model.Transaksi;

/**
 * View untuk menampilkan riwayat/laporan transaksi beserta detail itemnya.
 */
public class LaporanView extends javax.swing.JFrame {

    private final TransaksiController controller = new TransaksiController();
    private final NumberFormat rupiah = NumberFormat.getCurrencyInstance(new Locale("id", "ID"));

    private javax.swing.table.DefaultTableModel modelTransaksi, modelDetail;
    private List<Transaksi> daftarTransaksi;

    // --- state pagination ---
    private int halamanSekarang = 1;
    private javax.swing.JButton btnSebelumnya;
    private javax.swing.JButton btnBerikutnya;
    private javax.swing.JLabel lblHalaman;

    public LaporanView() {
        initComponents();
        setLocationRelativeTo(null);
        buatModelTabel();
        gantiPanelBawahDenganPaginasi();
        muatData();
    }

    /**
     * Label total penjualan sebelumnya langsung ditaruh di BorderLayout.SOUTH
     * oleh GUI builder. Di sini kita "bungkus" label itu bersama kontrol
     * pagination (Sebelumnya/Berikutnya) ke dalam satu panel baru,
     * lalu panel gabungan itu yang ditaruh di SOUTH.
     * Pagination dilakukan lewat query LIMIT/OFFSET di database
     * (lihat TransaksiController.getRiwayatPerHalaman), bukan cuma di UI.
     */
    private void gantiPanelBawahDenganPaginasi() {
        getContentPane().remove(lblTotalKeseluruhan);

        btnSebelumnya = new javax.swing.JButton("< Sebelumnya");
        btnBerikutnya = new javax.swing.JButton("Berikutnya >");
        lblHalaman = new javax.swing.JLabel("Halaman 1 / 1");

        btnSebelumnya.addActionListener(e -> {
            if (halamanSekarang > 1) {
                halamanSekarang--;
                muatData();
            }
        });
        btnBerikutnya.addActionListener(e -> {
            if (halamanSekarang < controller.getTotalHalamanRiwayat()) {
                halamanSekarang++;
                muatData();
            }
        });

        javax.swing.JPanel pnlPaginasi = new javax.swing.JPanel();
        pnlPaginasi.add(btnSebelumnya);
        pnlPaginasi.add(lblHalaman);
        pnlPaginasi.add(btnBerikutnya);

        javax.swing.JPanel pnlBawah = new javax.swing.JPanel(new java.awt.BorderLayout());
        pnlBawah.add(lblTotalKeseluruhan, java.awt.BorderLayout.CENTER);
        pnlBawah.add(pnlPaginasi, java.awt.BorderLayout.EAST);

        getContentPane().add(pnlBawah, java.awt.BorderLayout.SOUTH);
    }

    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        pnlUtama = new javax.swing.JPanel();
        scrollTransaksi = new javax.swing.JScrollPane();
        tabelTransaksi = new javax.swing.JTable();
        scrollDetail = new javax.swing.JScrollPane();
        tabelDetail = new javax.swing.JTable();
        lblTotalKeseluruhan = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("Laporan Transaksi");
        setMinimumSize(new java.awt.Dimension(900, 550));

        scrollTransaksi.setBorder(javax.swing.BorderFactory.createTitledBorder("Riwayat Transaksi"));

        tabelTransaksi.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "ID", "No. Transaksi", "Tanggal", "Kasir", "Total", "Bayar", "Kembalian"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        scrollTransaksi.setViewportView(tabelTransaksi);

        scrollDetail.setBorder(javax.swing.BorderFactory.createTitledBorder("Detail Item Transaksi Terpilih"));
        scrollDetail.setPreferredSize(new java.awt.Dimension(0, 200));

        tabelDetail.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Produk", "Harga Satuan", "Jumlah", "Subtotal"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        scrollDetail.setViewportView(tabelDetail);

        javax.swing.GroupLayout pnlUtamaLayout = new javax.swing.GroupLayout(pnlUtama);
        pnlUtama.setLayout(pnlUtamaLayout);
        pnlUtamaLayout.setHorizontalGroup(
            pnlUtamaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(scrollTransaksi, javax.swing.GroupLayout.PREFERRED_SIZE, 918, Short.MAX_VALUE)
            .addComponent(scrollDetail, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        pnlUtamaLayout.setVerticalGroup(
            pnlUtamaLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlUtamaLayout.createSequentialGroup()
                .addComponent(scrollTransaksi, javax.swing.GroupLayout.DEFAULT_SIZE, 295, Short.MAX_VALUE)
                .addGap(0, 0, 0)
                .addComponent(scrollDetail, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
        );

        getContentPane().add(pnlUtama, java.awt.BorderLayout.CENTER);

        lblTotalKeseluruhan.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        lblTotalKeseluruhan.setText("Total Penjualan Keseluruhan: Rp 0");
        lblTotalKeseluruhan.setBorder(javax.swing.BorderFactory.createEmptyBorder(8, 8, 8, 8));
        getContentPane().add(lblTotalKeseluruhan, java.awt.BorderLayout.SOUTH);

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void tabelTransaksiValueChanged(javax.swing.event.ListSelectionEvent evt) {//GEN-FIRST:event_tabelTransaksiValueChanged
        tampilkanDetail();
    }//GEN-LAST:event_tabelTransaksiValueChanged

    private void buatModelTabel() {
        modelTransaksi = new javax.swing.table.DefaultTableModel(
                new Object[]{"ID", "No. Transaksi", "Tanggal", "Kasir", "Total", "Bayar", "Kembalian"}, 0) {
            @Override
            public boolean isCellEditable(int row, int col) {
                return false;
            }
        };
        tabelTransaksi.setModel(modelTransaksi);

        modelDetail = new javax.swing.table.DefaultTableModel(new Object[]{"Produk", "Harga Satuan", "Jumlah", "Subtotal"}, 0) {
            @Override
            public boolean isCellEditable(int row, int col) {
                return false;
            }
        };
        tabelDetail.setModel(modelDetail);
    }

    private void muatData() {
        modelTransaksi.setRowCount(0);
        daftarTransaksi = controller.getRiwayatPerHalaman(halamanSekarang);
        double totalKeseluruhan = 0;
        for (Transaksi t : daftarTransaksi) {
            modelTransaksi.addRow(new Object[]{
                t.getIdTransaksi(), t.getNoTransaksi(), t.getTanggal(), t.getNamaKasir(),
                rupiah.format(t.getTotalBelanja()), rupiah.format(t.getBayar()), rupiah.format(t.getKembalian())
            });
            totalKeseluruhan += t.getTotalBelanja();
        }
        lblTotalKeseluruhan.setText("Total Penjualan (halaman ini): " + rupiah.format(totalKeseluruhan)
                + "  (" + daftarTransaksi.size() + " transaksi)");

        int totalHalaman = controller.getTotalHalamanRiwayat();
        lblHalaman.setText("Halaman " + halamanSekarang + " / " + totalHalaman);
        btnSebelumnya.setEnabled(halamanSekarang > 1);
        btnBerikutnya.setEnabled(halamanSekarang < totalHalaman);
    }

    private void tampilkanDetail() {
        int row = tabelTransaksi.getSelectedRow();
        if (row < 0 || row >= daftarTransaksi.size()) {
            return;
        }
        int idTransaksi = daftarTransaksi.get(row).getIdTransaksi();
        List<DetailTransaksi> daftarDetail = controller.getDetailTransaksi(idTransaksi);

        modelDetail.setRowCount(0);
        for (DetailTransaksi d : daftarDetail) {
            modelDetail.addRow(new Object[]{
                d.getNamaProduk(), rupiah.format(d.getHargaSatuan()), d.getJumlah(), rupiah.format(d.getSubtotal())
            });
        }
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel lblTotalKeseluruhan;
    private javax.swing.JPanel pnlUtama;
    private javax.swing.JScrollPane scrollDetail;
    private javax.swing.JScrollPane scrollTransaksi;
    private javax.swing.JTable tabelDetail;
    private javax.swing.JTable tabelTransaksi;
    // End of variables declaration//GEN-END:variables
}
