package kasirapp.view;

import java.text.NumberFormat;
import java.util.List;
import java.util.Locale;
import kasirapp.controller.TransaksiController;
import kasirapp.model.DetailTransaksi;
import kasirapp.model.Pembayaran;
import kasirapp.model.Produk;
import kasirapp.model.User;

/**
 * View utama Kasir (Point of Sale).
 * Kasir memilih produk, menambah ke keranjang, lalu memproses pembayaran.
 */
public class KasirView extends javax.swing.JFrame {

    private final TransaksiController controller = new TransaksiController();
    private final User currentUser;
    private final NumberFormat rupiah = NumberFormat.getCurrencyInstance(new Locale("id", "ID"));

    private javax.swing.table.DefaultTableModel modelKeranjang, modelProduk;
    private List<Produk> daftarProdukSaatIni;

    public KasirView(User user) {
        this.currentUser = user;
        initComponents();
        setLocationRelativeTo(null);
        buatModelTabel();
        muatDaftarProduk();
    }

    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        pnlKiriGabung = new javax.swing.JPanel();
        pnlKiri = new javax.swing.JPanel();
        pnlCari = new javax.swing.JPanel();
        lblCari = new javax.swing.JLabel();
        txtCari = new javax.swing.JTextField();
        btnCari = new javax.swing.JButton();
        scrollProduk = new javax.swing.JScrollPane();
        tabelProduk = new javax.swing.JTable();
        pnlTambah = new javax.swing.JPanel();
        lblProduk = new javax.swing.JLabel();
        comboProduk = new javax.swing.JComboBox();
        lblJumlah = new javax.swing.JLabel();
        txtJumlah = new javax.swing.JTextField();
        btnTambah = new javax.swing.JButton();
        pnlKanan = new javax.swing.JPanel();
        scrollKeranjang = new javax.swing.JScrollPane();
        tabelKeranjang = new javax.swing.JTable();
        pnlBawahKanan = new javax.swing.JPanel();
        btnHapusItem = new javax.swing.JButton();
        pnlBayar = new javax.swing.JPanel();
        lblTotalCap = new javax.swing.JLabel();
        lblTotal = new javax.swing.JLabel();
        lblBayarCap = new javax.swing.JLabel();
        txtBayar = new javax.swing.JTextField();
        lblKembalianCap = new javax.swing.JLabel();
        lblKembalian = new javax.swing.JLabel();
        btnProses = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("Kasir - Transaksi Penjualan");
        setMinimumSize(new java.awt.Dimension(950, 600));

        pnlKiriGabung.setLayout(new java.awt.BorderLayout());

        pnlKiri.setBorder(javax.swing.BorderFactory.createTitledBorder("Daftar Produk"));

        lblCari.setText("Cari:");

        btnCari.setText("Cari");
        btnCari.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnCariActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout pnlCariLayout = new javax.swing.GroupLayout(pnlCari);
        pnlCari.setLayout(pnlCariLayout);
        pnlCariLayout.setHorizontalGroup(
            pnlCariLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlCariLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(lblCari)
                .addGap(18, 18, 18)
                .addComponent(txtCari, javax.swing.GroupLayout.PREFERRED_SIZE, 180, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(btnCari)
                .addGap(0, 0, Short.MAX_VALUE))
        );
        pnlCariLayout.setVerticalGroup(
            pnlCariLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlCariLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                .addComponent(lblCari)
                .addComponent(txtCari, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addComponent(btnCari))
        );

        tabelProduk.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Kode", "Nama", "Harga", "Stok"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        scrollProduk.setViewportView(tabelProduk);

        javax.swing.GroupLayout pnlKiriLayout = new javax.swing.GroupLayout(pnlKiri);
        pnlKiri.setLayout(pnlKiriLayout);
        pnlKiriLayout.setHorizontalGroup(
            pnlKiriLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(pnlCari, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(scrollProduk, javax.swing.GroupLayout.PREFERRED_SIZE, 674, Short.MAX_VALUE)
        );
        pnlKiriLayout.setVerticalGroup(
            pnlKiriLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlKiriLayout.createSequentialGroup()
                .addComponent(pnlCari, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(scrollProduk, javax.swing.GroupLayout.DEFAULT_SIZE, 404, Short.MAX_VALUE))
        );

        pnlKiriGabung.add(pnlKiri, java.awt.BorderLayout.CENTER);

        pnlTambah.setBorder(javax.swing.BorderFactory.createTitledBorder("Tambah ke Keranjang"));

        lblProduk.setText("Produk:");

        comboProduk.setPreferredSize(new java.awt.Dimension(220, 25));

        lblJumlah.setText("Jumlah:");

        txtJumlah.setText("1");

        btnTambah.setBackground(new java.awt.Color(39, 174, 96));
        btnTambah.setForeground(new java.awt.Color(255, 255, 255));
        btnTambah.setText("Tambah ke Keranjang");
        btnTambah.setBorderPainted(false);
        btnTambah.setOpaque(true);
        btnTambah.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnTambahActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout pnlTambahLayout = new javax.swing.GroupLayout(pnlTambah);
        pnlTambah.setLayout(pnlTambahLayout);
        pnlTambahLayout.setHorizontalGroup(
            pnlTambahLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlTambahLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(lblProduk)
                .addGap(18, 18, 18)
                .addComponent(comboProduk, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(lblJumlah)
                .addGap(18, 18, 18)
                .addComponent(txtJumlah, javax.swing.GroupLayout.PREFERRED_SIZE, 50, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(btnTambah)
                .addGap(0, 54, Short.MAX_VALUE))
        );
        pnlTambahLayout.setVerticalGroup(
            pnlTambahLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlTambahLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                .addComponent(lblProduk)
                .addComponent(comboProduk, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addComponent(lblJumlah)
                .addComponent(txtJumlah, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addComponent(btnTambah))
        );

        pnlKiriGabung.add(pnlTambah, java.awt.BorderLayout.SOUTH);

        getContentPane().add(pnlKiriGabung, java.awt.BorderLayout.CENTER);

        pnlKanan.setBorder(javax.swing.BorderFactory.createTitledBorder("Keranjang Belanja"));
        pnlKanan.setPreferredSize(new java.awt.Dimension(400, 0));
        pnlKanan.setLayout(new java.awt.BorderLayout());

        tabelKeranjang.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "Produk", "Harga", "Qty", "Subtotal"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        scrollKeranjang.setViewportView(tabelKeranjang);

        pnlKanan.add(scrollKeranjang, java.awt.BorderLayout.CENTER);

        btnHapusItem.setText("Hapus Item Terpilih");
        btnHapusItem.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnHapusItemActionPerformed(evt);
            }
        });

        lblTotalCap.setText("Total Belanja:");

        lblTotal.setFont(new java.awt.Font("Segoe UI", 1, 18)); // NOI18N
        lblTotal.setText("Rp 0");

        lblBayarCap.setText("Uang Bayar:");

        txtBayar.addCaretListener(new javax.swing.event.CaretListener() {
            public void caretUpdate(javax.swing.event.CaretEvent evt) {
                txtBayarCaretUpdate(evt);
            }
        });

        lblKembalianCap.setText("Kembalian:");

        lblKembalian.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        lblKembalian.setText("Rp 0");

        javax.swing.GroupLayout pnlBayarLayout = new javax.swing.GroupLayout(pnlBayar);
        pnlBayar.setLayout(pnlBayarLayout);
        pnlBayarLayout.setHorizontalGroup(
            pnlBayarLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlBayarLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(pnlBayarLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblTotalCap)
                    .addComponent(lblBayarCap)
                    .addComponent(lblKembalianCap))
                .addGap(18, 18, 18)
                .addGroup(pnlBayarLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblTotal)
                    .addComponent(txtBayar, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblKembalian))
                .addGap(0, 212, Short.MAX_VALUE))
        );
        pnlBayarLayout.setVerticalGroup(
            pnlBayarLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlBayarLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(pnlBayarLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblTotalCap)
                    .addComponent(lblTotal))
                .addGap(18, 18, 18)
                .addGroup(pnlBayarLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblBayarCap)
                    .addComponent(txtBayar, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(pnlBayarLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblKembalianCap)
                    .addComponent(lblKembalian))
                .addGap(0, 0, Short.MAX_VALUE))
        );

        btnProses.setBackground(new java.awt.Color(41, 128, 185));
        btnProses.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        btnProses.setForeground(new java.awt.Color(255, 255, 255));
        btnProses.setText("PROSES TRANSAKSI");
        btnProses.setBorderPainted(false);
        btnProses.setOpaque(true);
        btnProses.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnProsesActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout pnlBawahKananLayout = new javax.swing.GroupLayout(pnlBawahKanan);
        pnlBawahKanan.setLayout(pnlBawahKananLayout);
        pnlBawahKananLayout.setHorizontalGroup(
            pnlBawahKananLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(btnHapusItem, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(pnlBayar, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(btnProses, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        pnlBawahKananLayout.setVerticalGroup(
            pnlBawahKananLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlBawahKananLayout.createSequentialGroup()
                .addComponent(btnHapusItem)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(pnlBayar, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(btnProses, javax.swing.GroupLayout.PREFERRED_SIZE, 40, javax.swing.GroupLayout.PREFERRED_SIZE))
        );

        pnlKanan.add(pnlBawahKanan, java.awt.BorderLayout.SOUTH);

        getContentPane().add(pnlKanan, java.awt.BorderLayout.EAST);

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnCariActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCariActionPerformed
        cariProduk();
    }//GEN-LAST:event_btnCariActionPerformed

    private void btnTambahActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnTambahActionPerformed
        tambahKeKeranjang();
    }//GEN-LAST:event_btnTambahActionPerformed

    private void btnHapusItemActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnHapusItemActionPerformed
        hapusItemKeranjang();
    }//GEN-LAST:event_btnHapusItemActionPerformed

    private void btnProsesActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnProsesActionPerformed
        prosesTransaksi();
    }//GEN-LAST:event_btnProsesActionPerformed

    private void txtBayarCaretUpdate(javax.swing.event.CaretEvent evt) {//GEN-FIRST:event_txtBayarCaretUpdate
        hitungKembalianLive();
    }//GEN-LAST:event_txtBayarCaretUpdate

    private void buatModelTabel() {
        modelProduk = new javax.swing.table.DefaultTableModel(new Object[]{"Kode", "Nama", "Harga", "Stok"}, 0) {
            @Override
            public boolean isCellEditable(int row, int col) {
                return false;
            }
        };
        tabelProduk.setModel(modelProduk);
        tabelProduk.getSelectionModel().addListSelectionListener(e -> pilihProdukDariTabel());

        modelKeranjang = new javax.swing.table.DefaultTableModel(new Object[]{"Produk", "Harga", "Qty", "Subtotal"}, 0) {
            @Override
            public boolean isCellEditable(int row, int col) {
                return false;
            }
        };
        tabelKeranjang.setModel(modelKeranjang);
    }

    private void muatDaftarProduk() {
        daftarProdukSaatIni = controller.getSemuaProduk();
        tampilkanProdukKeTabel(daftarProdukSaatIni);
        tampilkanProdukKeCombo(daftarProdukSaatIni);
    }

    private void cariProduk() {
        daftarProdukSaatIni = controller.cariProduk(txtCari.getText());
        tampilkanProdukKeTabel(daftarProdukSaatIni);
        tampilkanProdukKeCombo(daftarProdukSaatIni);
    }

    private void tampilkanProdukKeTabel(List<Produk> daftar) {
        modelProduk.setRowCount(0);
        for (Produk p : daftar) {
            modelProduk.addRow(new Object[]{
                p.getKodeProduk(), p.getNamaProduk(), rupiah.format(p.getHargaJual()), p.getStok()
            });
        }
    }

    private void tampilkanProdukKeCombo(List<Produk> daftar) {
        comboProduk.removeAllItems();
        for (Produk p : daftar) {
            comboProduk.addItem(p);
        }
    }

    private void pilihProdukDariTabel() {
        int row = tabelProduk.getSelectedRow();
        if (row >= 0 && row < daftarProdukSaatIni.size()) {
            comboProduk.setSelectedItem(daftarProdukSaatIni.get(row));
        }
    }

    private void tambahKeKeranjang() {
        Produk produk = (Produk) comboProduk.getSelectedItem();
        if (produk == null) {
            tampilkanError("Pilih produk terlebih dahulu.");
            return;
        }
        int jumlah;
        try {
            jumlah = Integer.parseInt(txtJumlah.getText().trim());
        } catch (NumberFormatException e) {
            tampilkanError("Jumlah harus berupa angka.");
            return;
        }

        String error = controller.tambahKeKeranjang(produk, jumlah);
        if (error != null) {
            tampilkanError(error);
            return;
        }
        refreshKeranjang();
        txtJumlah.setText("1");
    }

    private void hapusItemKeranjang() {
        int row = tabelKeranjang.getSelectedRow();
        if (row < 0) {
            tampilkanError("Pilih item di keranjang yang mau dihapus.");
            return;
        }
        controller.hapusDariKeranjang(row);
        refreshKeranjang();
    }

    private void refreshKeranjang() {
        modelKeranjang.setRowCount(0);
        List<DetailTransaksi> daftar = controller.getTransaksiAktif().getDaftarDetail();
        for (DetailTransaksi d : daftar) {
            modelKeranjang.addRow(new Object[]{
                d.getNamaProduk(), rupiah.format(d.getHargaSatuan()), d.getJumlah(), rupiah.format(d.getSubtotal())
            });
        }
        lblTotal.setText(rupiah.format(controller.getTransaksiAktif().getTotalBelanja()));
        hitungKembalianLive();
    }

    private void hitungKembalianLive() {
        try {
            double bayar = Double.parseDouble(txtBayar.getText().trim());
            double total = controller.getTransaksiAktif().getTotalBelanja();
            lblKembalian.setText(rupiah.format(bayar - total));
        } catch (NumberFormatException e) {
            lblKembalian.setText(rupiah.format(0));
        }
    }

    private void prosesTransaksi() {
        double bayar;
        try {
            bayar = Double.parseDouble(txtBayar.getText().trim());
        } catch (NumberFormatException e) {
            tampilkanError("Masukkan jumlah uang bayar yang valid.");
            return;
        }

        // ambil nilai kembalian SEBELUM diproses, karena controller akan
        // mereset transaksi aktif (jadi transaksi baru yang kosong) setelah tersimpan
        double totalSebelumProses = controller.getTransaksiAktif().getTotalBelanja();
        double kembalianSetelahProses = bayar - totalSebelumProses;

        Pembayaran pembayaran = new Pembayaran(currentUser.getIdUser(), bayar);
        String error = controller.prosesTransaksi(pembayaran);
        if (error != null) {
            tampilkanError(error);
            return;
        }

        javax.swing.JOptionPane.showMessageDialog(this,
                "Transaksi berhasil disimpan!\nKembalian: " + rupiah.format(kembalianSetelahProses),
                "Sukses", javax.swing.JOptionPane.INFORMATION_MESSAGE);

        // reset tampilan
        modelKeranjang.setRowCount(0);
        lblTotal.setText(rupiah.format(0));
        lblKembalian.setText(rupiah.format(0));
        txtBayar.setText("");
        muatDaftarProduk(); // refresh stok terbaru
    }

    private void tampilkanError(String pesan) {
        javax.swing.JOptionPane.showMessageDialog(this, pesan, "Perhatian", javax.swing.JOptionPane.WARNING_MESSAGE);
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnCari;
    private javax.swing.JButton btnHapusItem;
    private javax.swing.JButton btnProses;
    private javax.swing.JButton btnTambah;
    private javax.swing.JComboBox comboProduk;
    private javax.swing.JLabel lblBayarCap;
    private javax.swing.JLabel lblCari;
    private javax.swing.JLabel lblJumlah;
    private javax.swing.JLabel lblKembalian;
    private javax.swing.JLabel lblKembalianCap;
    private javax.swing.JLabel lblProduk;
    private javax.swing.JLabel lblTotal;
    private javax.swing.JLabel lblTotalCap;
    private javax.swing.JPanel pnlBawahKanan;
    private javax.swing.JPanel pnlBayar;
    private javax.swing.JPanel pnlCari;
    private javax.swing.JPanel pnlKanan;
    private javax.swing.JPanel pnlKiri;
    private javax.swing.JPanel pnlKiriGabung;
    private javax.swing.JPanel pnlTambah;
    private javax.swing.JScrollPane scrollKeranjang;
    private javax.swing.JScrollPane scrollProduk;
    private javax.swing.JTable tabelKeranjang;
    private javax.swing.JTable tabelProduk;
    private javax.swing.JTextField txtBayar;
    private javax.swing.JTextField txtCari;
    private javax.swing.JTextField txtJumlah;
    // End of variables declaration//GEN-END:variables
}
