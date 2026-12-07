package keuangan.View;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.FlowLayout;
import java.io.File;
import java.io.IOException;
import java.io.PrintWriter;
import java.nio.charset.StandardCharsets;
import java.sql.SQLException;
import java.text.NumberFormat;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFileChooser;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTabbedPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.SwingConstants;
import javax.swing.filechooser.FileNameExtensionFilter;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import keuangan.Controller.LaporanController;
import keuangan.Controller.LaporanController.BarisLaporan;
import keuangan.Controller.LaporanController.RekapKategori;

public class FormLaporan extends JFrame {

    private static final Color MERAH = new Color(0xC62828);
    private static final Color HIJAU = new Color(0x2E7D32);
    private static final String[] PILIHAN_JENIS = {"Semua", "PEMASUKAN", "PENGELUARAN"};

    private final LaporanController controller = new LaporanController();
    private final NumberFormat formatRupiah = NumberFormat.getCurrencyInstance(Locale.forLanguageTag("id-ID"));

    private final JTextField txtDari = new JTextField(LocalDate.now().withDayOfMonth(1).toString(), 10);
    private final JTextField txtSampai = new JTextField(LocalDate.now().toString(), 10);
    private final JComboBox<String> cbJenis = new JComboBox<>(PILIHAN_JENIS);
    private final JButton btnTampilkan = new JButton("Tampilkan");
    private final JButton btnEkspor = new JButton("Ekspor CSV");

    private final DefaultTableModel modelRincian = new DefaultTableModel(
            new String[]{"Tanggal", "Jenis", "Kategori", "Jumlah", "Keterangan", "Pencatat"}, 0) {
        @Override
        public boolean isCellEditable(int row, int column) {
            return false;
        }
    };
    private final DefaultTableModel modelRekap = new DefaultTableModel(
            new String[]{"Kategori", "Jenis", "Jumlah Transaksi", "Total"}, 0) {
        @Override
        public boolean isCellEditable(int row, int column) {
            return false;
        }
    };
    private final JTable tabelRincian = new JTable(modelRincian);
    private final JTable tabelRekap = new JTable(modelRekap);

    private final JLabel lblPemasukan = new JLabel("-");
    private final JLabel lblPengeluaran = new JLabel("-");
    private final JLabel lblSaldo = new JLabel("-");

    private List<BarisLaporan> dataRincian = new ArrayList<>();
    private LocalDate periodeDari;
    private LocalDate periodeSampai;

    public FormLaporan() {
        super("Laporan - Aplikasi Pengelolaan Keuangan");
        formatRupiah.setMaximumFractionDigits(0);
        susunTampilan();
        pasangAksi();
        tampilkanLaporan();
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setSize(900, 580);
        setLocationRelativeTo(null);
    }

    private void susunTampilan() {
        JPanel filter = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 4));
        filter.setBorder(BorderFactory.createTitledBorder("Filter Laporan"));
        filter.add(new JLabel("Dari (yyyy-MM-dd)"));
        filter.add(txtDari);
        filter.add(new JLabel("Sampai"));
        filter.add(txtSampai);
        filter.add(new JLabel("Jenis"));
        filter.add(cbJenis);
        filter.add(btnTampilkan);
        filter.add(btnEkspor);

        DefaultTableCellRenderer kanan = new DefaultTableCellRenderer();
        kanan.setHorizontalAlignment(SwingConstants.RIGHT);
        tabelRincian.setRowHeight(24);
        tabelRincian.getColumnModel().getColumn(3).setCellRenderer(kanan);
        tabelRekap.setRowHeight(24);
        tabelRekap.getColumnModel().getColumn(2).setCellRenderer(kanan);
        tabelRekap.getColumnModel().getColumn(3).setCellRenderer(kanan);

        JTabbedPane tab = new JTabbedPane();
        tab.addTab("Rincian Transaksi", new JScrollPane(tabelRincian));
        tab.addTab("Rekap per Kategori", new JScrollPane(tabelRekap));

        JPanel ringkasan = new JPanel(new FlowLayout(FlowLayout.LEFT, 24, 6));
        ringkasan.setBorder(BorderFactory.createTitledBorder("Ringkasan Periode"));
        ringkasan.add(new JLabel("Total Pemasukan:"));
        ringkasan.add(lblPemasukan);
        ringkasan.add(new JLabel("Total Pengeluaran:"));
        ringkasan.add(lblPengeluaran);
        ringkasan.add(new JLabel("Saldo:"));
        ringkasan.add(lblSaldo);

        JPanel isi = new JPanel(new BorderLayout(0, 8));
        isi.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        isi.add(filter, BorderLayout.NORTH);
        isi.add(tab, BorderLayout.CENTER);
        isi.add(ringkasan, BorderLayout.SOUTH);
        setContentPane(isi);
    }

    private void pasangAksi() {
        btnTampilkan.addActionListener(e -> tampilkanLaporan());
        btnEkspor.addActionListener(e -> eksporCsv());
    }

    private void tampilkanLaporan() {
        LocalDate dari;
        LocalDate sampai;
        try {
            dari = LocalDate.parse(txtDari.getText().trim());
        } catch (DateTimeParseException ex) {
            JOptionPane.showMessageDialog(this, "Tanggal awal harus berformat yyyy-MM-dd, contoh 2026-12-01.");
            txtDari.requestFocus();
            return;
        }
        try {
            sampai = LocalDate.parse(txtSampai.getText().trim());
        } catch (DateTimeParseException ex) {
            JOptionPane.showMessageDialog(this, "Tanggal akhir harus berformat yyyy-MM-dd, contoh 2026-12-31.");
            txtSampai.requestFocus();
            return;
        }
        if (dari.isAfter(sampai)) {
            JOptionPane.showMessageDialog(this, "Tanggal awal tidak boleh setelah tanggal akhir.");
            txtDari.requestFocus();
            return;
        }
        String jenis = "Semua".equals(cbJenis.getSelectedItem()) ? null : (String) cbJenis.getSelectedItem();

        try {
            List<BarisLaporan> rincian = controller.getRincian(dari, sampai, jenis);
            List<RekapKategori> rekap = controller.getRekapKategori(dari, sampai, jenis);

            dataRincian = rincian;
            periodeDari = dari;
            periodeSampai = sampai;

            modelRincian.setRowCount(0);
            double masuk = 0;
            double keluar = 0;
            for (BarisLaporan b : rincian) {
                modelRincian.addRow(new Object[]{
                    b.getTanggal(),
                    b.getJenis(),
                    b.getKategori(),
                    formatRupiah.format(b.getJumlah()),
                    b.getKeterangan(),
                    b.getPencatat()
                });
                if ("PEMASUKAN".equals(b.getJenis())) {
                    masuk += b.getJumlah();
                } else {
                    keluar += b.getJumlah();
                }
            }

            modelRekap.setRowCount(0);
            for (RekapKategori r : rekap) {
                modelRekap.addRow(new Object[]{
                    r.getKategori(),
                    r.getJenis(),
                    r.getJumlahTransaksi(),
                    formatRupiah.format(r.getTotal())
                });
            }

            double saldo = masuk - keluar;
            lblPemasukan.setText(formatRupiah.format(masuk));
            lblPemasukan.setForeground(HIJAU);
            lblPengeluaran.setText(formatRupiah.format(keluar));
            lblPengeluaran.setForeground(MERAH);
            lblSaldo.setText(formatRupiah.format(saldo));
            lblSaldo.setForeground(saldo < 0 ? MERAH : Color.BLACK);
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(this, "Gagal memuat laporan:\n" + ex.getMessage(),
                    "Kesalahan Database", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void eksporCsv() {
        if (dataRincian.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Tidak ada data untuk diekspor.");
            return;
        }
        JFileChooser pemilih = new JFileChooser();
        pemilih.setFileFilter(new FileNameExtensionFilter("File CSV (*.csv)", "csv"));
        pemilih.setSelectedFile(new File("laporan_" + periodeDari + "_sd_" + periodeSampai + ".csv"));
        if (pemilih.showSaveDialog(this) != JFileChooser.APPROVE_OPTION) {
            return;
        }
        File file = pemilih.getSelectedFile();
        if (!file.getName().toLowerCase().endsWith(".csv")) {
            file = new File(file.getParentFile(), file.getName() + ".csv");
        }
        if (file.exists() && JOptionPane.showConfirmDialog(this,
                "File sudah ada. Timpa?", "Konfirmasi", JOptionPane.YES_NO_OPTION) != JOptionPane.YES_OPTION) {
            return;
        }
        try (PrintWriter out = new PrintWriter(file, StandardCharsets.UTF_8.name())) {
            out.print('﻿');  
            out.print("Tanggal;Jenis;Kategori;Jumlah;Keterangan;Pencatat\r\n");
            for (BarisLaporan b : dataRincian) {
                out.print(b.getTanggal() + ";" + b.getJenis() + ";" + csv(b.getKategori()) + ";"
                        + String.format(Locale.US, "%.0f", b.getJumlah()) + ";"
                        + csv(b.getKeterangan()) + ";" + csv(b.getPencatat()) + "\r\n");
            }
            if (out.checkError()) {
                throw new IOException("Gagal menulis file.");
            }
            JOptionPane.showMessageDialog(this, "Laporan berhasil diekspor ke:\n" + file.getAbsolutePath());
        } catch (IOException ex) {
            JOptionPane.showMessageDialog(this, "Gagal mengekspor laporan:\n" + ex.getMessage(),
                    "Kesalahan", JOptionPane.ERROR_MESSAGE);
        }
    }

    private String csv(String teks) {
        if (teks == null) {
            return "";
        }
        if (teks.contains(";") || teks.contains("\"") || teks.contains("\n") || teks.contains("\r")) {
            return "\"" + teks.replace("\"", "\"\"") + "\"";
        }
        return teks;
    }
}
