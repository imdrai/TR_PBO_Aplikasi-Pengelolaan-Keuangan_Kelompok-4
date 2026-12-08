package keuangan.View;

import java.awt.Color;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.sql.SQLException;
import java.text.NumberFormat;
import java.util.Locale;
import javax.swing.JOptionPane;
import keuangan.Controller.DashboardController;
import keuangan.Controller.Session;
import keuangan.Model.User;


public class DashboardForm extends javax.swing.JFrame {

    private static final Color MERAH = new Color(0xC62828);

    private final DashboardController controller = new DashboardController();
    private final NumberFormat formatRupiah = NumberFormat.getCurrencyInstance(Locale.forLanguageTag("id-ID"));

    
    public DashboardForm() {
        initComponents();
        formatRupiah.setMaximumFractionDigits(0);

        User user = Session.getUserAktif();
        lblSalam.setText("Halo, " + user.getNamaLengkap());

        setSize(820, 480);
        setLocationRelativeTo(null);

       
        addWindowListener(new WindowAdapter() {
            @Override
            public void windowActivated(WindowEvent e) {
                muatRingkasan();
            }
        });
    }

  
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        pnlMenu = new javax.swing.JPanel();
        lblMenu = new javax.swing.JLabel();
        btnTransaksi = new javax.swing.JButton();
        btnKategori = new javax.swing.JButton();
        btnLaporan = new javax.swing.JButton();
        btnLogout = new javax.swing.JButton();
        pnlIsi = new javax.swing.JPanel();
        lblSalam = new javax.swing.JLabel();
        pnlPemasukan = new javax.swing.JPanel();
        lblJudulPemasukan = new javax.swing.JLabel();
        lblPemasukan = new javax.swing.JLabel();
        pnlPengeluaran = new javax.swing.JPanel();
        lblJudulPengeluaran = new javax.swing.JLabel();
        lblPengeluaran = new javax.swing.JLabel();
        pnlSaldo = new javax.swing.JPanel();
        lblJudulSaldo = new javax.swing.JLabel();
        lblSaldo = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Dashboard - Aplikasi Pengelolaan Keuangan");
        pnlMenu.setBackground(new java.awt.Color(38, 50, 56));
        lblMenu.setForeground(new java.awt.Color(144, 164, 174));
        lblMenu.setText("MENU");
        btnTransaksi.setFocusPainted(false);
        btnTransaksi.setText("Transaksi");
        btnTransaksi.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnTransaksiActionPerformed(evt);
            }
        });
        btnKategori.setFocusPainted(false);
        btnKategori.setText("Kategori");
        btnKategori.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnKategoriActionPerformed(evt);
            }
        });
        btnLaporan.setFocusPainted(false);
        btnLaporan.setText("Laporan");
        btnLaporan.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnLaporanActionPerformed(evt);
            }
        });
        btnLogout.setFocusPainted(false);
        btnLogout.setText("Logout");
        btnLogout.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnLogoutActionPerformed(evt);
            }
        });
        lblSalam.setFont(new java.awt.Font("Segoe UI", 1, 20));
        lblSalam.setText("Halo, Nama Pengguna");
        pnlPemasukan.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(207, 216, 220)));
        lblJudulPemasukan.setForeground(new java.awt.Color(128, 128, 128));
        lblJudulPemasukan.setText("Total Pemasukan");
        lblPemasukan.setForeground(new java.awt.Color(46, 125, 50));
        lblPemasukan.setFont(new java.awt.Font("Segoe UI", 1, 18));
        lblPemasukan.setText("Rp0");
        pnlPengeluaran.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(207, 216, 220)));
        lblJudulPengeluaran.setForeground(new java.awt.Color(128, 128, 128));
        lblJudulPengeluaran.setText("Total Pengeluaran");
        lblPengeluaran.setForeground(new java.awt.Color(198, 40, 40));
        lblPengeluaran.setFont(new java.awt.Font("Segoe UI", 1, 18));
        lblPengeluaran.setText("Rp0");
        pnlSaldo.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(207, 216, 220)));
        lblJudulSaldo.setForeground(new java.awt.Color(128, 128, 128));
        lblJudulSaldo.setText("Saldo");
        lblSaldo.setFont(new java.awt.Font("Segoe UI", 1, 18));
        lblSaldo.setText("Rp0");

        javax.swing.GroupLayout pnlSaldoLayout = new javax.swing.GroupLayout(pnlSaldo);
        pnlSaldo.setLayout(pnlSaldoLayout);
        pnlSaldoLayout.setHorizontalGroup(
            pnlSaldoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(javax.swing.GroupLayout.Alignment.LEADING, pnlSaldoLayout.createSequentialGroup()
                    .addGap(14, 14, 14)
                    .addGroup(pnlSaldoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addComponent(lblJudulSaldo, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(lblSaldo, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGap(0, 0, Short.MAX_VALUE))
        );
        pnlSaldoLayout.setVerticalGroup(
            pnlSaldoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(javax.swing.GroupLayout.Alignment.LEADING, pnlSaldoLayout.createSequentialGroup()
                    .addGap(14, 14, 14)
                    .addComponent(lblJudulSaldo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(6, 6, 6)
                    .addComponent(lblSaldo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(14, 14, 14))
        );

        javax.swing.GroupLayout pnlPengeluaranLayout = new javax.swing.GroupLayout(pnlPengeluaran);
        pnlPengeluaran.setLayout(pnlPengeluaranLayout);
        pnlPengeluaranLayout.setHorizontalGroup(
            pnlPengeluaranLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(javax.swing.GroupLayout.Alignment.LEADING, pnlPengeluaranLayout.createSequentialGroup()
                    .addGap(14, 14, 14)
                    .addGroup(pnlPengeluaranLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addComponent(lblJudulPengeluaran, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(lblPengeluaran, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGap(0, 0, Short.MAX_VALUE))
        );
        pnlPengeluaranLayout.setVerticalGroup(
            pnlPengeluaranLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(javax.swing.GroupLayout.Alignment.LEADING, pnlPengeluaranLayout.createSequentialGroup()
                    .addGap(14, 14, 14)
                    .addComponent(lblJudulPengeluaran, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(6, 6, 6)
                    .addComponent(lblPengeluaran, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(14, 14, 14))
        );

        javax.swing.GroupLayout pnlPemasukanLayout = new javax.swing.GroupLayout(pnlPemasukan);
        pnlPemasukan.setLayout(pnlPemasukanLayout);
        pnlPemasukanLayout.setHorizontalGroup(
            pnlPemasukanLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(javax.swing.GroupLayout.Alignment.LEADING, pnlPemasukanLayout.createSequentialGroup()
                    .addGap(14, 14, 14)
                    .addGroup(pnlPemasukanLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addComponent(lblJudulPemasukan, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(lblPemasukan, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGap(0, 0, Short.MAX_VALUE))
        );
        pnlPemasukanLayout.setVerticalGroup(
            pnlPemasukanLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(javax.swing.GroupLayout.Alignment.LEADING, pnlPemasukanLayout.createSequentialGroup()
                    .addGap(14, 14, 14)
                    .addComponent(lblJudulPemasukan, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(6, 6, 6)
                    .addComponent(lblPemasukan, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(14, 14, 14))
        );

        javax.swing.GroupLayout pnlIsiLayout = new javax.swing.GroupLayout(pnlIsi);
        pnlIsi.setLayout(pnlIsiLayout);
        pnlIsiLayout.setHorizontalGroup(
            pnlIsiLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(javax.swing.GroupLayout.Alignment.LEADING, pnlIsiLayout.createSequentialGroup()
                    .addGap(24, 24, 24)
                    .addGroup(pnlIsiLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addComponent(lblSalam, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGroup(javax.swing.GroupLayout.Alignment.LEADING, pnlIsiLayout.createSequentialGroup()
                            .addComponent(pnlPemasukan, javax.swing.GroupLayout.DEFAULT_SIZE, 185, Short.MAX_VALUE)
                            .addGap(16, 16, 16)
                            .addComponent(pnlPengeluaran, javax.swing.GroupLayout.DEFAULT_SIZE, 185, Short.MAX_VALUE)
                            .addGap(16, 16, 16)
                            .addComponent(pnlSaldo, javax.swing.GroupLayout.DEFAULT_SIZE, 185, Short.MAX_VALUE)))
                    .addGap(24, 24, 24))
        );
        pnlIsiLayout.setVerticalGroup(
            pnlIsiLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(javax.swing.GroupLayout.Alignment.LEADING, pnlIsiLayout.createSequentialGroup()
                    .addGap(24, 24, 24)
                    .addComponent(lblSalam, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(20, 20, 20)
                    .addGroup(pnlIsiLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addComponent(pnlPemasukan, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(pnlPengeluaran, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(pnlSaldo, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGap(0, 0, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout pnlMenuLayout = new javax.swing.GroupLayout(pnlMenu);
        pnlMenu.setLayout(pnlMenuLayout);
        pnlMenuLayout.setHorizontalGroup(
            pnlMenuLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(javax.swing.GroupLayout.Alignment.LEADING, pnlMenuLayout.createSequentialGroup()
                    .addGap(12, 12, 12)
                    .addGroup(pnlMenuLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addComponent(lblMenu, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(btnTransaksi, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(btnKategori, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(btnLaporan, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(btnLogout, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addGap(12, 12, 12))
        );
        pnlMenuLayout.setVerticalGroup(
            pnlMenuLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(javax.swing.GroupLayout.Alignment.LEADING, pnlMenuLayout.createSequentialGroup()
                    .addGap(16, 16, 16)
                    .addComponent(lblMenu, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(8, 8, 8)
                    .addComponent(btnTransaksi, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(6, 6, 6)
                    .addComponent(btnKategori, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(6, 6, 6)
                    .addComponent(btnLaporan, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(0, 0, Short.MAX_VALUE)
                    .addComponent(btnLogout, javax.swing.GroupLayout.PREFERRED_SIZE, 36, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(16, 16, 16))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(javax.swing.GroupLayout.Alignment.LEADING, layout.createSequentialGroup()
                    .addComponent(pnlMenu, javax.swing.GroupLayout.PREFERRED_SIZE, 180, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(pnlIsi, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addComponent(pnlMenu, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(pnlIsi, javax.swing.GroupLayout.Alignment.LEADING, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnTransaksiActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnTransaksiActionPerformed
        bukaTransaksi();
    }//GEN-LAST:event_btnTransaksiActionPerformed

    private void btnKategoriActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnKategoriActionPerformed
        bukaKategori();
    }//GEN-LAST:event_btnKategoriActionPerformed

    private void btnLaporanActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnLaporanActionPerformed
        bukaLaporan();
    }//GEN-LAST:event_btnLaporanActionPerformed

    private void btnLogoutActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnLogoutActionPerformed
        logout();
    }//GEN-LAST:event_btnLogoutActionPerformed

    private void muatRingkasan() {
        try {
            DashboardController.Ringkasan r = controller.getRingkasan();
            lblPemasukan.setText(formatRupiah.format(r.getTotalPemasukan()));
            lblPengeluaran.setText(formatRupiah.format(r.getTotalPengeluaran()));
            lblSaldo.setText(formatRupiah.format(r.getSaldo()));
            lblSaldo.setForeground(r.getSaldo() < 0 ? MERAH : Color.BLACK);
        } catch (SQLException ex) {
            // Tidak memakai dialog: menutup dialog mengaktifkan jendela ini lagi
            // dan memicu muatRingkasan() berulang.
            lblPemasukan.setText("Gagal memuat");
            lblPengeluaran.setText("Gagal memuat");
            lblSaldo.setText("Gagal memuat");
        }
    }

    
    private void bukaTransaksi() {
        new FormTransaksi().setVisible(true);
    }

    private void bukaKategori() {
        new FormKategori().setVisible(true);
    }

    private void bukaLaporan() {
        new FormLaporan().setVisible(true);
    }

    private void belumTersedia(String nama) {
        JOptionPane.showMessageDialog(this, "Menu " + nama + " belum tersedia.");
    }

    private void logout() {
        int pilihan = JOptionPane.showConfirmDialog(this, "Yakin ingin logout?",
                "Logout", JOptionPane.YES_NO_OPTION);
        if (pilihan != JOptionPane.YES_OPTION) {
            return;
        }
        Session.logout();
        new LoginForm().setVisible(true);
        dispose();
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnKategori;
    private javax.swing.JButton btnLaporan;
    private javax.swing.JButton btnLogout;
    private javax.swing.JButton btnTransaksi;
    private javax.swing.JLabel lblJudulPemasukan;
    private javax.swing.JLabel lblJudulPengeluaran;
    private javax.swing.JLabel lblJudulSaldo;
    private javax.swing.JLabel lblMenu;
    private javax.swing.JLabel lblPemasukan;
    private javax.swing.JLabel lblPengeluaran;
    private javax.swing.JLabel lblSalam;
    private javax.swing.JLabel lblSaldo;
    private javax.swing.JPanel pnlIsi;
    private javax.swing.JPanel pnlMenu;
    private javax.swing.JPanel pnlPemasukan;
    private javax.swing.JPanel pnlPengeluaran;
    private javax.swing.JPanel pnlSaldo;
    // End of variables declaration//GEN-END:variables
}
