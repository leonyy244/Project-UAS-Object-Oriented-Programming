package kasirapp.view;

import java.util.List;
import kasirapp.controller.KategoriController;
import kasirapp.controller.ProdukController;
import kasirapp.model.Kategori;
import kasirapp.model.Produk;

/**
 * View untuk mengelola data produk (Create, Read, Update, Delete, Search).
 */
public class ProdukView extends javax.swing.JFrame {

    private final ProdukController produkController = new ProdukController();
    private final KategoriController kategoriController = new KategoriController();
    private javax.swing.table.DefaultTableModel model;
    private int idTerpilih = -1;

    // --- state pagination ---
    private int halamanSekarang = 1;
    private String keywordAktif = "";
    private javax.swing.JButton btnSebelumnya;
    private javax.swing.JButton btnBerikutnya;
    private javax.swing.JLabel lblHalaman;

    public ProdukView() {
        initComponents();
        setLocationRelativeTo(null);
        buatModelTabel();
        buatPanelPaginasi();
        muatKategori();
        muatData();
    }

    /**
     * Membuat panel pagination (Sebelumnya / Berikutnya) secara manual
     * (tidak lewat GUI builder) dan menaruhnya di bagian bawah form.
     * Pagination dilakukan di sisi database (LIMIT/OFFSET lewat controller
     * & DAO), bukan sekadar memotong data yang sudah dimuat penuh di UI.
     */
    private void buatPanelPaginasi() {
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
            int totalHalaman = keywordAktif.isEmpty()
                    ? produkController.getTotalHalaman()
                    : produkController.getTotalHalamanCari(keywordAktif);
            if (halamanSekarang < totalHalaman) {
                halamanSekarang++;
                muatData();
            }
        });

        javax.swing.JPanel pnlPaginasi = new javax.swing.JPanel();
        pnlPaginasi.add(btnSebelumnya);
        pnlPaginasi.add(lblHalaman);
        pnlPaginasi.add(btnBerikutnya);

        getContentPane().add(pnlPaginasi, java.awt.BorderLayout.SOUTH);
    }

    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        pnlTop = new javax.swing.JPanel();
        pnlForm = new javax.swing.JPanel();
        lblKode = new javax.swing.JLabel();
        txtKode = new javax.swing.JTextField();
        lblKategori = new javax.swing.JLabel();
        comboKategori = new javax.swing.JComboBox();
        lblNama = new javax.swing.JLabel();
        txtNama = new javax.swing.JTextField();
        lblStok = new javax.swing.JLabel();
        txtStok = new javax.swing.JTextField();
        lblHargaBeli = new javax.swing.JLabel();
        txtHargaBeli = new javax.swing.JTextField();
        lblHargaJual = new javax.swing.JLabel();
        txtHargaJual = new javax.swing.JTextField();
        pnlTombol = new javax.swing.JPanel();
        btnTambah = new javax.swing.JButton();
        btnUpdate = new javax.swing.JButton();
        btnHapus = new javax.swing.JButton();
        btnBersih = new javax.swing.JButton();
        pnlCari = new javax.swing.JPanel();
        lblCari = new javax.swing.JLabel();
        txtCari = new javax.swing.JTextField();
        btnCari = new javax.swing.JButton();
        btnReset = new javax.swing.JButton();
        scrollTabel = new javax.swing.JScrollPane();
        tabel = new javax.swing.JTable();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("Kelola Produk");
        setMinimumSize(new java.awt.Dimension(800, 550));

        pnlForm.setBorder(javax.swing.BorderFactory.createTitledBorder("Form Produk"));

        lblKode.setText("Kode Produk:");

        lblKategori.setText("Kategori:");

        lblNama.setText("Nama Produk:");

        lblStok.setText("Stok:");

        lblHargaBeli.setText("Harga Beli:");

        lblHargaJual.setText("Harga Jual:");

        btnTambah.setText("Tambah");
        btnTambah.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnTambahActionPerformed(evt);
            }
        });

        btnUpdate.setText("Update");
        btnUpdate.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnUpdateActionPerformed(evt);
            }
        });

        btnHapus.setText("Hapus");
        btnHapus.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnHapusActionPerformed(evt);
            }
        });

        btnBersih.setText("Bersihkan");
        btnBersih.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnBersihActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout pnlTombolLayout = new javax.swing.GroupLayout(pnlTombol);
        pnlTombol.setLayout(pnlTombolLayout);
        pnlTombolLayout.setHorizontalGroup(
            pnlTombolLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlTombolLayout.createSequentialGroup()
                .addComponent(btnTambah)
                .addGap(18, 18, 18)
                .addComponent(btnUpdate)
                .addGap(18, 18, 18)
                .addComponent(btnHapus)
                .addGap(18, 18, 18)
                .addComponent(btnBersih)
                .addGap(0, 0, Short.MAX_VALUE))
        );
        pnlTombolLayout.setVerticalGroup(
            pnlTombolLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlTombolLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                .addComponent(btnTambah)
                .addComponent(btnUpdate)
                .addComponent(btnHapus)
                .addComponent(btnBersih))
        );

        javax.swing.GroupLayout pnlFormLayout = new javax.swing.GroupLayout(pnlForm);
        pnlForm.setLayout(pnlFormLayout);
        pnlFormLayout.setHorizontalGroup(
            pnlFormLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlFormLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(pnlFormLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblKode)
                    .addComponent(lblNama)
                    .addComponent(lblHargaBeli))
                .addGap(18, 18, 18)
                .addGroup(pnlFormLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(txtKode, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtNama, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtHargaBeli, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(24, 24, 24)
                .addGroup(pnlFormLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblKategori)
                    .addComponent(lblStok)
                    .addComponent(lblHargaJual))
                .addGap(18, 18, 18)
                .addGroup(pnlFormLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(comboKategori, javax.swing.GroupLayout.PREFERRED_SIZE, 180, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtStok, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtHargaJual, javax.swing.GroupLayout.PREFERRED_SIZE, 150, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(0, 0, Short.MAX_VALUE))
            .addGroup(pnlFormLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(pnlTombol, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addContainerGap())
        );
        pnlFormLayout.setVerticalGroup(
            pnlFormLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlFormLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(pnlFormLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblKode)
                    .addComponent(txtKode, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblKategori)
                    .addComponent(comboKategori, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(pnlFormLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblNama)
                    .addComponent(txtNama, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblStok)
                    .addComponent(txtStok, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(pnlFormLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblHargaBeli)
                    .addComponent(txtHargaBeli, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblHargaJual)
                    .addComponent(txtHargaJual, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addComponent(pnlTombol, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );

        lblCari.setText("Cari produk:");

        btnCari.setText("Cari");
        btnCari.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnCariActionPerformed(evt);
            }
        });

        btnReset.setText("Tampilkan Semua");
        btnReset.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnResetActionPerformed(evt);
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
                .addComponent(txtCari, javax.swing.GroupLayout.PREFERRED_SIZE, 220, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(btnCari)
                .addGap(18, 18, 18)
                .addComponent(btnReset)
                .addGap(0, 278, Short.MAX_VALUE))
        );
        pnlCariLayout.setVerticalGroup(
            pnlCariLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlCariLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(pnlCariLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblCari)
                    .addComponent(txtCari, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnCari)
                    .addComponent(btnReset))
                .addGap(0, 0, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout pnlTopLayout = new javax.swing.GroupLayout(pnlTop);
        pnlTop.setLayout(pnlTopLayout);
        pnlTopLayout.setHorizontalGroup(
            pnlTopLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(pnlForm, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
            .addComponent(pnlCari, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        pnlTopLayout.setVerticalGroup(
            pnlTopLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlTopLayout.createSequentialGroup()
                .addComponent(pnlForm, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, 0)
                .addComponent(pnlCari, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
        );

        getContentPane().add(pnlTop, java.awt.BorderLayout.NORTH);

        tabel.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "ID", "Kode", "Nama Produk", "Kategori", "Harga Beli", "Harga Jual", "Stok"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false, false, false, false, false, false
            };

            public boolean isCellEditable(int rowIndex, int columnIndex) {
                return canEdit [columnIndex];
            }
        });
        tabel.getSelectionModel().addListSelectionListener(new javax.swing.event.ListSelectionListener() {
            public void valueChanged(javax.swing.event.ListSelectionEvent evt) {
                tabelValueChanged(evt);
            }
        });
        scrollTabel.setViewportView(tabel);

        getContentPane().add(scrollTabel, java.awt.BorderLayout.CENTER);

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnTambahActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnTambahActionPerformed
        tambah();
    }//GEN-LAST:event_btnTambahActionPerformed

    private void btnUpdateActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnUpdateActionPerformed
        update();
    }//GEN-LAST:event_btnUpdateActionPerformed

    private void btnHapusActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnHapusActionPerformed
        hapus();
    }//GEN-LAST:event_btnHapusActionPerformed

    private void btnBersihActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnBersihActionPerformed
        bersihkanForm();
    }//GEN-LAST:event_btnBersihActionPerformed

    private void btnCariActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCariActionPerformed
        cari();
    }//GEN-LAST:event_btnCariActionPerformed

    private void btnResetActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnResetActionPerformed
        txtCari.setText("");
        keywordAktif = "";
        halamanSekarang = 1;
        muatData();
    }//GEN-LAST:event_btnResetActionPerformed

    private void tabelValueChanged(javax.swing.event.ListSelectionEvent evt) {//GEN-FIRST:event_tabelValueChanged
        if (!evt.getValueIsAdjusting()) {
            pilihBaris();
        }
    }//GEN-LAST:event_tabelValueChanged

    private void buatModelTabel() {
        model = new javax.swing.table.DefaultTableModel(new Object[]{
            "ID", "Kode", "Nama Produk", "Kategori", "Harga Beli", "Harga Jual", "Stok"
        }, 0) {
            @Override
            public boolean isCellEditable(int row, int col) {
                return false;
            }
        };
        tabel.setModel(model);
    }

    private void muatKategori() {
        comboKategori.removeAllItems();
        List<Kategori> daftar = kategoriController.getAllKategori();
        for (Kategori k : daftar) {
            comboKategori.addItem(k);
        }
    }

    /** Memuat data produk untuk halaman & keyword yang sedang aktif. */
    private void muatData() {
        List<Produk> daftar;
        int totalHalaman;
        if (keywordAktif.isEmpty()) {
            daftar = produkController.getProdukPerHalaman(halamanSekarang);
            totalHalaman = produkController.getTotalHalaman();
        } else {
            daftar = produkController.cariProdukPerHalaman(keywordAktif, halamanSekarang);
            totalHalaman = produkController.getTotalHalamanCari(keywordAktif);
        }
        tampilkanKeTabel(daftar);
        perbaruiLabelHalaman(totalHalaman);
    }

    private void perbaruiLabelHalaman(int totalHalaman) {
        lblHalaman.setText("Halaman " + halamanSekarang + " / " + totalHalaman);
        btnSebelumnya.setEnabled(halamanSekarang > 1);
        btnBerikutnya.setEnabled(halamanSekarang < totalHalaman);
    }

    private void cari() {
        keywordAktif = txtCari.getText().trim();
        halamanSekarang = 1;
        muatData();
    }

    private void tampilkanKeTabel(List<Produk> daftar) {
        model.setRowCount(0);
        for (Produk p : daftar) {
            model.addRow(new Object[]{
                p.getIdProduk(), p.getKodeProduk(), p.getNamaProduk(), p.getNamaKategori(),
                p.getHargaBeli(), p.getHargaJual(), p.getStok()
            });
        }
    }

    private void pilihBaris() {
        int row = tabel.getSelectedRow();
        if (row < 0) {
            return;
        }
        idTerpilih = (int) model.getValueAt(row, 0);
        txtKode.setText((String) model.getValueAt(row, 1));
        txtNama.setText((String) model.getValueAt(row, 2));
        String namaKategori = (String) model.getValueAt(row, 3);
        for (int i = 0; i < comboKategori.getItemCount(); i++) {
            if (((Kategori) comboKategori.getItemAt(i)).getNamaKategori().equals(namaKategori)) {
                comboKategori.setSelectedIndex(i);
                break;
            }
        }
        txtHargaBeli.setText(String.valueOf(model.getValueAt(row, 4)));
        txtHargaJual.setText(String.valueOf(model.getValueAt(row, 5)));
        txtStok.setText(String.valueOf(model.getValueAt(row, 6)));
    }

    private Produk ambilInputForm() {
        Produk p = new Produk();
        p.setIdProduk(idTerpilih);
        Kategori k = (Kategori) comboKategori.getSelectedItem();
        if (k != null) {
            p.setIdKategori(k.getIdKategori());
        }
        p.setKodeProduk(txtKode.getText().trim());
        p.setNamaProduk(txtNama.getText().trim());
        try {
            p.setHargaBeli(Double.parseDouble(txtHargaBeli.getText().trim()));
            p.setHargaJual(Double.parseDouble(txtHargaJual.getText().trim()));
            p.setStok(Integer.parseInt(txtStok.getText().trim()));
        } catch (NumberFormatException e) {
            p.setHargaBeli(-1); // biar lolos ke pesan error validasi controller
        }
        return p;
    }

    private void tambah() {
        Produk p = ambilInputForm();
        String error = produkController.tambahProduk(p);
        if (error != null) {
            tampilkanError(error);
            return;
        }
        muatData();
        bersihkanForm();
    }

    private void update() {
        if (idTerpilih == -1) {
            tampilkanError("Pilih produk yang mau diubah terlebih dahulu.");
            return;
        }
        Produk p = ambilInputForm();
        String error = produkController.updateProduk(p);
        if (error != null) {
            tampilkanError(error);
            return;
        }
        muatData();
        bersihkanForm();
    }

    private void hapus() {
        if (idTerpilih == -1) {
            tampilkanError("Pilih produk yang mau dihapus terlebih dahulu.");
            return;
        }
        int konfirmasi = javax.swing.JOptionPane.showConfirmDialog(this,
                "Yakin ingin menghapus produk ini?", "Konfirmasi", javax.swing.JOptionPane.YES_NO_OPTION);
        if (konfirmasi != javax.swing.JOptionPane.YES_OPTION) {
            return;
        }
        String error = produkController.hapusProduk(idTerpilih);
        if (error != null) {
            tampilkanError(error);
            return;
        }
        muatData();
        bersihkanForm();
    }

    private void bersihkanForm() {
        idTerpilih = -1;
        txtKode.setText("");
        txtNama.setText("");
        txtHargaBeli.setText("");
        txtHargaJual.setText("");
        txtStok.setText("");
        tabel.clearSelection();
    }

    private void tampilkanError(String pesan) {
        javax.swing.JOptionPane.showMessageDialog(this, pesan, "Perhatian", javax.swing.JOptionPane.WARNING_MESSAGE);
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnBersih;
    private javax.swing.JButton btnCari;
    private javax.swing.JButton btnHapus;
    private javax.swing.JButton btnReset;
    private javax.swing.JButton btnTambah;
    private javax.swing.JButton btnUpdate;
    private javax.swing.JComboBox comboKategori;
    private javax.swing.JLabel lblCari;
    private javax.swing.JLabel lblHargaBeli;
    private javax.swing.JLabel lblHargaJual;
    private javax.swing.JLabel lblKategori;
    private javax.swing.JLabel lblKode;
    private javax.swing.JLabel lblNama;
    private javax.swing.JLabel lblStok;
    private javax.swing.JPanel pnlCari;
    private javax.swing.JPanel pnlForm;
    private javax.swing.JPanel pnlTombol;
    private javax.swing.JPanel pnlTop;
    private javax.swing.JScrollPane scrollTabel;
    private javax.swing.JTable tabel;
    private javax.swing.JTextField txtCari;
    private javax.swing.JTextField txtHargaBeli;
    private javax.swing.JTextField txtHargaJual;
    private javax.swing.JTextField txtKode;
    private javax.swing.JTextField txtNama;
    private javax.swing.JTextField txtStok;
    // End of variables declaration//GEN-END:variables
}
