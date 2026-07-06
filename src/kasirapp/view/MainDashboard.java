package kasirapp.view;

import kasirapp.model.User;

/**
 * Dashboard utama setelah login.
 * Menu yang tampil menyesuaikan role user (admin bisa lebih banyak).
 */
public class MainDashboard extends javax.swing.JFrame {

    private final User currentUser;

    public MainDashboard(User user) {
        this.currentUser = user;
        initComponents();
        pengaturanAwal();
        aturKursor();
        setLocationRelativeTo(null);
    }

    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        pnlHeader = new javax.swing.JPanel();
        lblSelamat = new javax.swing.JLabel();
        btnLogout = new javax.swing.JButton();
        pnlMenu = new javax.swing.JPanel();
        btnKasir = new javax.swing.JButton();
        btnProduk = new javax.swing.JButton();
        btnKategori = new javax.swing.JButton();
        btnLaporan = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Dashboard - Aplikasi Kasir");
        setMinimumSize(new java.awt.Dimension(700, 480));

        pnlHeader.setBackground(new java.awt.Color(41, 128, 185));
        pnlHeader.setPreferredSize(new java.awt.Dimension(700, 70));

        lblSelamat.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        lblSelamat.setForeground(new java.awt.Color(255, 255, 255));
        lblSelamat.setText("Selamat datang, Pengguna");

        btnLogout.setText("Logout");
        btnLogout.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnLogoutActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout pnlHeaderLayout = new javax.swing.GroupLayout(pnlHeader);
        pnlHeader.setLayout(pnlHeaderLayout);
        pnlHeaderLayout.setHorizontalGroup(
            pnlHeaderLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlHeaderLayout.createSequentialGroup()
                .addGap(20, 20, 20)
                .addComponent(lblSelamat)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 403, Short.MAX_VALUE)
                .addComponent(btnLogout)
                .addGap(20, 20, 20))
        );
        pnlHeaderLayout.setVerticalGroup(
            pnlHeaderLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
            .addComponent(lblSelamat)
            .addComponent(btnLogout)
        );

        getContentPane().add(pnlHeader, java.awt.BorderLayout.NORTH);

        pnlMenu.setBackground(new java.awt.Color(236, 240, 241));

        btnKasir.setBackground(new java.awt.Color(39, 174, 96));
        btnKasir.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        btnKasir.setForeground(new java.awt.Color(255, 255, 255));
        btnKasir.setText("Kasir / Transaksi");
        btnKasir.setBorderPainted(false);
        btnKasir.setFocusPainted(false);
        btnKasir.setOpaque(true);
        btnKasir.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnKasirActionPerformed(evt);
            }
        });

        btnProduk.setBackground(new java.awt.Color(41, 128, 185));
        btnProduk.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        btnProduk.setForeground(new java.awt.Color(255, 255, 255));
        btnProduk.setText("Kelola Produk");
        btnProduk.setBorderPainted(false);
        btnProduk.setFocusPainted(false);
        btnProduk.setOpaque(true);
        btnProduk.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnProdukActionPerformed(evt);
            }
        });

        btnKategori.setBackground(new java.awt.Color(230, 126, 34));
        btnKategori.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        btnKategori.setForeground(new java.awt.Color(255, 255, 255));
        btnKategori.setText("Kelola Kategori");
        btnKategori.setBorderPainted(false);
        btnKategori.setFocusPainted(false);
        btnKategori.setOpaque(true);
        btnKategori.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnKategoriActionPerformed(evt);
            }
        });

        btnLaporan.setBackground(new java.awt.Color(142, 68, 173));
        btnLaporan.setFont(new java.awt.Font("Segoe UI", 1, 16)); // NOI18N
        btnLaporan.setForeground(new java.awt.Color(255, 255, 255));
        btnLaporan.setText("Laporan Transaksi");
        btnLaporan.setBorderPainted(false);
        btnLaporan.setFocusPainted(false);
        btnLaporan.setOpaque(true);
        btnLaporan.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnLaporanActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout pnlMenuLayout = new javax.swing.GroupLayout(pnlMenu);
        pnlMenu.setLayout(pnlMenuLayout);
        pnlMenuLayout.setHorizontalGroup(
            pnlMenuLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlMenuLayout.createSequentialGroup()
                .addGap(40, 40, 40)
                .addGroup(pnlMenuLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(btnKasir, javax.swing.GroupLayout.PREFERRED_SIZE, 307, Short.MAX_VALUE)
                    .addComponent(btnKategori, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addGap(20, 20, 20)
                .addGroup(pnlMenuLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(btnProduk, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(btnLaporan, javax.swing.GroupLayout.PREFERRED_SIZE, 319, Short.MAX_VALUE))
                .addGap(40, 40, 40))
        );
        pnlMenuLayout.setVerticalGroup(
            pnlMenuLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(pnlMenuLayout.createSequentialGroup()
                .addGap(30, 30, 30)
                .addGroup(pnlMenuLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(btnKasir, javax.swing.GroupLayout.PREFERRED_SIZE, 202, Short.MAX_VALUE)
                    .addComponent(btnProduk, javax.swing.GroupLayout.PREFERRED_SIZE, 202, Short.MAX_VALUE))
                .addGap(20, 20, 20)
                .addGroup(pnlMenuLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(btnKategori, javax.swing.GroupLayout.PREFERRED_SIZE, 202, Short.MAX_VALUE)
                    .addComponent(btnLaporan, javax.swing.GroupLayout.PREFERRED_SIZE, 202, Short.MAX_VALUE))
                .addGap(30, 30, 30))
        );

        getContentPane().add(pnlMenu, java.awt.BorderLayout.CENTER);

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnLogoutActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnLogoutActionPerformed
        new LoginForm().setVisible(true);
        dispose();
    }//GEN-LAST:event_btnLogoutActionPerformed

    private void btnKasirActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnKasirActionPerformed
        new KasirView(currentUser).setVisible(true);
    }//GEN-LAST:event_btnKasirActionPerformed

    private void btnProdukActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnProdukActionPerformed
        new ProdukView().setVisible(true);
    }//GEN-LAST:event_btnProdukActionPerformed

    private void btnKategoriActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnKategoriActionPerformed
        new KategoriView().setVisible(true);
    }//GEN-LAST:event_btnKategoriActionPerformed

    private void btnLaporanActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnLaporanActionPerformed
        new LaporanView().setVisible(true);
    }//GEN-LAST:event_btnLaporanActionPerformed

    private void pengaturanAwal() {
        lblSelamat.setText("  Selamat datang, " + currentUser.getNamaLengkap()
                + " (" + currentUser.getRole().toUpperCase() + ")");

        // Kasir biasa tidak boleh mengelola produk/kategori
        if (!currentUser.isAdmin()) {
            btnProduk.setEnabled(false);
            btnKategori.setEnabled(false);
        }
    }

    private void aturKursor() {
        // diatur manual di luar initComponents() supaya tidak mengganggu
        // GUI Builder (properti Cursor kadang gagal dimuat oleh editor NetBeans)
        java.awt.Cursor tangan = new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR);
        btnKasir.setCursor(tangan);
        btnProduk.setCursor(tangan);
        btnKategori.setCursor(tangan);
        btnLaporan.setCursor(tangan);
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnKasir;
    private javax.swing.JButton btnKategori;
    private javax.swing.JButton btnLaporan;
    private javax.swing.JButton btnLogout;
    private javax.swing.JButton btnProduk;
    private javax.swing.JLabel lblSelamat;
    private javax.swing.JPanel pnlHeader;
    private javax.swing.JPanel pnlMenu;
    // End of variables declaration//GEN-END:variables
}
