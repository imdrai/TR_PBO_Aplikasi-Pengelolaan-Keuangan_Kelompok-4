package keuangan.View;

import java.awt.BorderLayout;
import java.awt.Component;
import java.awt.FlowLayout;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.sql.SQLException;
import java.text.NumberFormat;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import javax.swing.BorderFactory;
import javax.swing.DefaultComboBoxModel;
import javax.swing.DefaultListCellRenderer;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JList;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.ListSelectionModel;
import javax.swing.table.DefaultTableModel;
import keuangan.Controller.Session;
import keuangan.Controller.TransaksiController;
import keuangan.Model.Kategori;
import keuangan.Model.Transaksi;

/**
 * CRUD Transaksi (pemasukan dan pengeluaran). Dibuat oleh Nayaka.
 * Dibuka dari Dashboard: new FormTransaksi().setVisible(true);
 */
public class FormTransaksi extends JFrame {

    private final TransaksiController controller = new TransaksiController();
    private final NumberFormat formatRupiah = NumberFormat.getCurrencyInstance(Locale.forLanguageTag("id-ID"));

    private final JComboBox<String> cbJenis = new JComboBox<>(new String[]{"PEMASUKAN", "PENGELUARAN"});
    private final JComboBox<Kategori> cbKategori = new JComboBox<>();
    private final JTextField txtTanggal = new JTextField(LocalDate.now().toString(), 12);
    private final JTextField txtJumlah = new JTextField(12);
    private final JTextField txtKeterangan = new JTextField(25);

    private final JButton btnTambah = new JButton("Tambah");
    private final JButton btnUbah = new JButton("Ubah");
    private final JButton btnHapus = new JButton("Hapus");
    private final JButton btnBersih = new JButton("Bersihkan");

    private final DefaultTableModel model = new DefaultTableModel(
            new String[]{"ID", "Tanggal", "Jenis", "Kategori", "Jumlah", "Keterangan"}, 0) {
        @Override
        public boolean isCellEditable(int row, int column) {
            return false;
        }
    };
    private final JTable tabel = new JTable(model);

    private List<Transaksi> dataTabel;                       // urutan sama dengan baris tabel
    private final Map<Integer, String> namaKategori = new HashMap<>();
    private boolean sedangIsiForm = false;                   // mencegah listener berjalan saat form diisi kode

    public FormTransaksi() {
        super("Transaksi - Aplikasi Pengelolaan Keuangan");
        formatRupiah.setMaximumFractionDigits(0);
        susunTampilan();
        pasangAksi();
        muatKategoriForm();
        muatTabel();
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);   // hanya menutup form ini, bukan seluruh aplikasi
        setSize(900, 560);
        setLocationRelativeTo(null);
    }

    private void susunTampilan() {
        JPanel form = new JPanel(new GridBagLayout());
        form.setBorder(BorderFactory.createTitledBorder("Data Transaksi"));
        GridBagConstraints c = new GridBagConstraints();
        c.insets = new Insets(4, 6, 4, 6);
        c.anchor = GridBagConstraints.WEST;

        tambahBaris(form, c, 0, "Jenis", cbJenis, "Kategori", cbKategori);
        tambahBaris(form, c, 1, "Tanggal (yyyy-MM-dd)", txtTanggal, "Jumlah (Rp)", txtJumlah);
        c.gridx = 0;
        c.gridy = 2;
        form.add(new JLabel("Keterangan"), c);
        c.gridx = 1;
        c.gridwidth = 3;
        c.fill = GridBagConstraints.HORIZONTAL;
        form.add(txtKeterangan, c);

        cbKategori.setRenderer(new DefaultListCellRenderer() {
            @Override
            public Component getListCellRendererComponent(JList<?> list, Object value, int index,
                    boolean isSelected, boolean cellHasFocus) {
                super.getListCellRendererComponent(list, value, index, isSelected, cellHasFocus);
                if (value instanceof Kategori) {
                    setText(((Kategori) value).getNama());
                }
                return this;
            }
        });

        JPanel tombol = new JPanel(new FlowLayout(FlowLayout.LEFT));
        tombol.add(btnTambah);
        tombol.add(btnUbah);
        tombol.add(btnHapus);
        tombol.add(btnBersih);

        JPanel atas = new JPanel(new BorderLayout());
        atas.add(form, BorderLayout.CENTER);
        atas.add(tombol, BorderLayout.SOUTH);

        tabel.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        tabel.setRowHeight(24);
        tabel.getColumnModel().getColumn(0).setMaxWidth(50);

        JPanel isi = new JPanel(new BorderLayout(0, 8));
        isi.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        isi.add(atas, BorderLayout.NORTH);
        isi.add(new JScrollPane(tabel), BorderLayout.CENTER);
        setContentPane(isi);

        btnUbah.setEnabled(false);
        btnHapus.setEnabled(false);
    }

    private void tambahBaris(JPanel p, GridBagConstraints c, int baris,
            String label1, Component isi1, String label2, Component isi2) {
        c.gridwidth = 1;
        c.fill = GridBagConstraints.NONE;
        c.gridy = baris;
        c.gridx = 0;
        p.add(new JLabel(label1), c);
        c.gridx = 1;
        p.add(isi1, c);
        c.gridx = 2;
        p.add(new JLabel(label2), c);
        c.gridx = 3;
        p.add(isi2, c);
    }

    private void pasangAksi() {
        cbJenis.addActionListener(e -> {
            if (!sedangIsiForm) {
                muatKategoriForm();
            }
        });
        btnTambah.addActionListener(e -> tambah());
        btnUbah.addActionListener(e -> ubah());
        btnHapus.addActionListener(e -> hapus());
        btnBersih.addActionListener(e -> bersihkanForm());
        tabel.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                isiFormDariBaris();
            }
        });
    }

    // ---------- Memuat data ----------

    private void muatKategoriForm() {
        try {
            List<Kategori> daftar = controller.getKategori((String) cbJenis.getSelectedItem());
            cbKategori.setModel(new DefaultComboBoxModel<>(daftar.toArray(new Kategori[0])));
        } catch (SQLException ex) {
            tampilkanError("Gagal memuat kategori", ex);
        }
    }

    private void muatTabel() {
        try {
            namaKategori.clear();
            for (Kategori k : controller.getKategori(null)) {
                namaKategori.put(k.getId(), k.getNama());
            }
            dataTabel = controller.getSemua();
            model.setRowCount(0);
            for (Transaksi t : dataTabel) {
                model.addRow(new Object[]{
                    t.getId(),
                    t.getTanggal(),
                    t.getJenis(),
                    namaKategori.getOrDefault(t.getIdKategori(), "-"),
                    formatRupiah.format(t.getJumlah()),
                    t.getKeterangan()
                });
            }
        } catch (SQLException ex) {
            tampilkanError("Gagal memuat transaksi", ex);
        }
    }

    // ---------- Aksi CRUD ----------

    private void tambah() {
        Transaksi t = bacaForm();
        if (t == null) {
            return;
        }
        if (!Session.sudahLogin()) {
            JOptionPane.showMessageDialog(this, "Silakan login terlebih dahulu.");
            return;
        }
        t.setIdUser(Session.getUserAktif().getId());
        try {
            controller.tambah(t);
            muatTabel();
            bersihkanForm();
            JOptionPane.showMessageDialog(this, "Transaksi berhasil ditambahkan.");
        } catch (SQLException ex) {
            tampilkanError("Gagal menambah transaksi", ex);
        }
    }

    private void ubah() {
        Transaksi terpilih = transaksiTerpilih();
        if (terpilih == null) {
            return;
        }
        Transaksi t = bacaForm();
        if (t == null) {
            return;
        }
        t.setId(terpilih.getId());
        t.setIdUser(terpilih.getIdUser());
        try {
            controller.ubah(t);
            muatTabel();
            bersihkanForm();
            JOptionPane.showMessageDialog(this, "Transaksi berhasil diubah.");
        } catch (SQLException ex) {
            tampilkanError("Gagal mengubah transaksi", ex);
        }
    }

    private void hapus() {
        Transaksi terpilih = transaksiTerpilih();
        if (terpilih == null) {
            return;
        }
        int pilihan = JOptionPane.showConfirmDialog(this,
                "Hapus transaksi \"" + terpilih.getKeterangan() + "\"?",
                "Konfirmasi Hapus", JOptionPane.YES_NO_OPTION);
        if (pilihan != JOptionPane.YES_OPTION) {
            return;
        }
        try {
            controller.hapus(terpilih.getId());
            muatTabel();
            bersihkanForm();
        } catch (SQLException ex) {
            tampilkanError("Gagal menghapus transaksi", ex);
        }
    }

    // ---------- Form ----------

    // Membaca dan memvalidasi isian form. Mengembalikan null jika ada yang tidak valid.
    private Transaksi bacaForm() {
        Kategori kategori = (Kategori) cbKategori.getSelectedItem();
        if (kategori == null) {
            JOptionPane.showMessageDialog(this, "Pilih kategori terlebih dahulu.");
            return null;
        }
        LocalDate tanggal;
        try {
            tanggal = LocalDate.parse(txtTanggal.getText().trim());
        } catch (DateTimeParseException ex) {
            JOptionPane.showMessageDialog(this, "Tanggal harus berformat yyyy-MM-dd, contoh 2026-12-06.");
            txtTanggal.requestFocus();
            return null;
        }
        double jumlah;
        try {
            String teks = txtJumlah.getText().trim().replace("Rp", "").replace(" ", "")
                    .replace(".", "").replace(",", ".");
            jumlah = Double.parseDouble(teks);
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Jumlah harus berupa angka.");
            txtJumlah.requestFocus();
            return null;
        }
        if (jumlah <= 0) {
            JOptionPane.showMessageDialog(this, "Jumlah harus lebih dari 0.");
            txtJumlah.requestFocus();
            return null;
        }
        String keterangan = txtKeterangan.getText().trim();
        if (keterangan.length() > 255) {
            JOptionPane.showMessageDialog(this, "Keterangan maksimal 255 karakter.");
            return null;
        }

        Transaksi t = TransaksiController.buat((String) cbJenis.getSelectedItem());
        t.setTanggal(tanggal);
        t.setIdKategori(kategori.getId());
        t.setJumlah(jumlah);
        t.setKeterangan(keterangan.isEmpty() ? null : keterangan);
        return t;
    }

    private Transaksi transaksiTerpilih() {
        int baris = tabel.getSelectedRow();
        if (baris < 0 || dataTabel == null || baris >= dataTabel.size()) {
            JOptionPane.showMessageDialog(this, "Pilih transaksi di tabel terlebih dahulu.");
            return null;
        }
        return dataTabel.get(baris);
    }

    private void isiFormDariBaris() {
        int baris = tabel.getSelectedRow();
        if (baris < 0 || dataTabel == null || baris >= dataTabel.size()) {
            return;
        }
        Transaksi t = dataTabel.get(baris);
        sedangIsiForm = true;
        try {
            cbJenis.setSelectedItem(t.getJenis());
            muatKategoriForm();
            for (int i = 0; i < cbKategori.getItemCount(); i++) {
                if (cbKategori.getItemAt(i).getId() == t.getIdKategori()) {
                    cbKategori.setSelectedIndex(i);
                    break;
                }
            }
            txtTanggal.setText(t.getTanggal().toString());
            txtJumlah.setText(String.valueOf((long) t.getJumlah()));
            txtKeterangan.setText(t.getKeterangan() == null ? "" : t.getKeterangan());
        } finally {
            sedangIsiForm = false;
        }
        btnTambah.setEnabled(false);   // baris dipilih: mode ubah/hapus
        btnUbah.setEnabled(true);
        btnHapus.setEnabled(true);
    }

    private void bersihkanForm() {
        tabel.clearSelection();
        sedangIsiForm = true;
        try {
            cbJenis.setSelectedIndex(0);
            muatKategoriForm();
        } finally {
            sedangIsiForm = false;
        }
        txtTanggal.setText(LocalDate.now().toString());
        txtJumlah.setText("");
        txtKeterangan.setText("");
        btnTambah.setEnabled(true);
        btnUbah.setEnabled(false);
        btnHapus.setEnabled(false);
    }

    private void tampilkanError(String pesan, SQLException ex) {
        JOptionPane.showMessageDialog(this, pesan + ":\n" + ex.getMessage(),
                "Kesalahan Database", JOptionPane.ERROR_MESSAGE);
    }
}
