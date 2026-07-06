package kasirapp.view;

import java.util.List;
import kasirapp.controller.KategoriController;
import kasirapp.model.Kategori;

/**
 * View untuk mengelola data kategori (Create, Read, Update, Delete).
 */
public class KategoriView extends javax.swing.JFrame {

    private final KategoriController controller = new KategoriController();
    private javax.swing.table.DefaultTableModel model;
    private int idTerpilih = -1;

    public KategoriView() {
        initComponents();
        setLocationRelativeTo(null);
        buatModelTabel();
        muatData();
    }

    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        pnlForm = new javax.swing.JPanel();
        lblNama = new javax.swing.JLabel();
        txtNama = new javax.swing.JTextField();
        btnTambah = new javax.swing.JButton();
        btnUpdate = new javax.swing.JButton();
        btnHapus = new javax.swing.JButton();
        btnBersih = new javax.swing.JButton();
        scrollTabel = new javax.swing.JScrollPane();
        tabel = new javax.swing.JTable();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setTitle("Kelola Kategori Produk");
        setMinimumSize(new java.awt.Dimension(500, 450));

        pnlForm.setBorder(javax.swing.BorderFactory.createTitledBorder("Form Kategori"));

        lblNama.setText("Nama Kategori:");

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

        javax.swing.GroupLayout pnlFormLayout = new javax.swing.GroupLayout(pnlForm);
        pnlForm.setLayout(pnlFormLayout);
        pnlFormLayout.setHorizontalGroup(
            pnlFormLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlFormLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(lblNama)
                .addGap(18, 18, 18)
                .addComponent(txtNama, javax.swing.GroupLayout.PREFERRED_SIZE, 220, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(btnTambah)
                .addGap(18, 18, 18)
                .addComponent(btnUpdate)
                .addGap(18, 18, 18)
                .addComponent(btnHapus)
                .addGap(18, 18, 18)
                .addComponent(btnBersih)
                .addGap(0, 124, Short.MAX_VALUE))
        );
        pnlFormLayout.setVerticalGroup(
            pnlFormLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlFormLayout.createSequentialGroup()
                .addContainerGap()
                .addGroup(pnlFormLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblNama)
                    .addComponent(txtNama, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnTambah)
                    .addComponent(btnUpdate)
                    .addComponent(btnHapus)
                    .addComponent(btnBersih))
                .addGap(0, 0, Short.MAX_VALUE))
        );

        getContentPane().add(pnlForm, java.awt.BorderLayout.NORTH);

        tabel.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "ID", "Nama Kategori"
            }
        ) {
            boolean[] canEdit = new boolean [] {
                false, false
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

    private void tabelValueChanged(javax.swing.event.ListSelectionEvent evt) {//GEN-FIRST:event_tabelValueChanged
        if (!evt.getValueIsAdjusting()) {
            pilihBaris();
        }
    }//GEN-LAST:event_tabelValueChanged

    private void buatModelTabel() {
        model = new javax.swing.table.DefaultTableModel(new Object[]{"ID", "Nama Kategori"}, 0) {
            @Override
            public boolean isCellEditable(int row, int col) {
                return false;
            }
        };
        tabel.setModel(model);
    }

    private void muatData() {
        model.setRowCount(0);
        List<Kategori> daftar = controller.getAllKategori();
        for (Kategori k : daftar) {
            model.addRow(new Object[]{k.getIdKategori(), k.getNamaKategori()});
        }
    }

    private void pilihBaris() {
        int row = tabel.getSelectedRow();
        if (row >= 0) {
            idTerpilih = (int) model.getValueAt(row, 0);
            txtNama.setText((String) model.getValueAt(row, 1));
        }
    }

    private void tambah() {
        Kategori kategoriBaru = new Kategori(txtNama.getText());
        String error = controller.tambahKategori(kategoriBaru);
        if (error != null) {
            tampilkanError(error);
            return;
        }
        muatData();
        bersihkanForm();
    }

    private void update() {
        if (idTerpilih == -1) {
            tampilkanError("Pilih kategori yang mau diubah terlebih dahulu.");
            return;
        }
        Kategori kategoriDiubah = new Kategori(idTerpilih, txtNama.getText());
        String error = controller.updateKategori(kategoriDiubah);
        if (error != null) {
            tampilkanError(error);
            return;
        }
        muatData();
        bersihkanForm();
    }

    private void hapus() {
        if (idTerpilih == -1) {
            tampilkanError("Pilih kategori yang mau dihapus terlebih dahulu.");
            return;
        }
        int konfirmasi = javax.swing.JOptionPane.showConfirmDialog(this,
                "Yakin ingin menghapus kategori ini?", "Konfirmasi", javax.swing.JOptionPane.YES_NO_OPTION);
        if (konfirmasi != javax.swing.JOptionPane.YES_OPTION) {
            return;
        }
        String error = controller.hapusKategori(idTerpilih);
        if (error != null) {
            tampilkanError(error);
            return;
        }
        muatData();
        bersihkanForm();
    }

    private void bersihkanForm() {
        idTerpilih = -1;
        txtNama.setText("");
        tabel.clearSelection();
    }

    private void tampilkanError(String pesan) {
        javax.swing.JOptionPane.showMessageDialog(this, pesan, "Perhatian", javax.swing.JOptionPane.WARNING_MESSAGE);
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnBersih;
    private javax.swing.JButton btnHapus;
    private javax.swing.JButton btnTambah;
    private javax.swing.JButton btnUpdate;
    private javax.swing.JLabel lblNama;
    private javax.swing.JPanel pnlForm;
    private javax.swing.JScrollPane scrollTabel;
    private javax.swing.JTable tabel;
    private javax.swing.JTextField txtNama;
    // End of variables declaration//GEN-END:variables
}
