package keuangan.View;

import java.awt.BorderLayout;
import java.awt.Component;
import java.awt.FlowLayout;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.sql.SQLException;
import java.util.List;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.ListSelectionModel;
import javax.swing.table.DefaultTableModel;
import keuangan.Controller.KategoriController;
import keuangan.Model.Kategori;


public class FormKategori extends JFrame {

    private final KategoriController controller = new KategoriController();

    private final JTextField txtNama = new JTextField(20);
    private final JComboBox<String> cbJenis = new JComboBox<>(new String[]{"PEMASUKAN", "PENGELUARAN"});

    private final JButton btnTambah = new JButton("Tambah");
    private final JButton btnUbah = new JButton("Ubah");
    private final JButton btnHapus = new JButton("Hapus");
    private final JButton btnBersih = new JButton("Bersihkan");

    private final DefaultTableModel model = new DefaultTableModel(
            new String[]{"ID", "Nama Kategori", "Jenis"}, 0) {
        @Override
        public boolean isCellEditable(int row, int column) {
            return false;
        }
    };
    private final JTable tabel = new JTable(model);

    private List<Kategori> dataTabel;

    public FormKategori() {
        super("Kategori - Aplikasi Pengelolaan Keuangan");
        susunTampilan();
        pasangAksi();
        muatTabel();
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setSize(620, 470);
        setLocationRelativeTo(null);
    }

    private void susunTampilan() {
        JPanel form = new JPanel(new GridBagLayout());
        form.setBorder(BorderFactory.createTitledBorder("Data Kategori"));
        GridBagConstraints c = new GridBagConstraints();
        c.insets = new Insets(4, 6, 4, 6);
        c.anchor = GridBagConstraints.WEST;

        c.gridx = 0;
        c.gridy = 0;
        form.add(new JLabel("Nama"), c);
        c.gridx = 1;
        form.add(txtNama, c);
        c.gridx = 0;
        c.gridy = 1;
        form.add(new JLabel("Jenis"), c);
        c.gridx = 1;
        form.add(cbJenis, c);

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

    private void pasangAksi() {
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


    private void muatTabel() {
        try {
            dataTabel = controller.getSemua();
            model.setRowCount(0);
            for (Kategori k : dataTabel) {
                model.addRow(new Object[]{k.getId(), k.getNama(), k.getJenis()});
            }
        } catch (SQLException ex) {
            tampilkanError("Gagal memuat kategori", ex);
        }
    }


    private void tambah() {
        Kategori k = bacaForm(0);
        if (k == null) {
            return;
        }
        try {
            controller.tambah(k);
            muatTabel();
            bersihkanForm();
            JOptionPane.showMessageDialog(this, "Kategori berhasil ditambahkan.");
        } catch (SQLException ex) {
            tampilkanError("Gagal menambah kategori", ex);
        }
    }

    private void ubah() {
        Kategori terpilih = kategoriTerpilih();
        if (terpilih == null) {
            return;
        }
        Kategori k = bacaForm(terpilih.getId());
        if (k == null) {
            return;
        }
        k.setId(terpilih.getId());
        try {
            int dipakai = controller.jumlahTransaksi(terpilih.getId());
            if (dipakai > 0 && !k.getJenis().equals(terpilih.getJenis())) {
                JOptionPane.showMessageDialog(this,
                        "Jenis tidak bisa diubah karena kategori ini sudah dipakai di " + dipakai + " transaksi.\n"
                        + "Nama kategori tetap boleh diubah.");
                return;
            }
            controller.ubah(k);
            muatTabel();
            bersihkanForm();
            JOptionPane.showMessageDialog(this, "Kategori berhasil diubah.");
        } catch (SQLException ex) {
            tampilkanError("Gagal mengubah kategori", ex);
        }
    }

    private void hapus() {
        Kategori terpilih = kategoriTerpilih();
        if (terpilih == null) {
            return;
        }
        try {
            int dipakai = controller.jumlahTransaksi(terpilih.getId());
            if (dipakai > 0) {
                JOptionPane.showMessageDialog(this,
                        "Kategori \"" + terpilih.getNama() + "\" tidak bisa dihapus karena dipakai di "
                        + dipakai + " transaksi.\nUbah atau hapus transaksinya terlebih dahulu.",
                        "Tidak Bisa Dihapus", JOptionPane.WARNING_MESSAGE);
                return;
            }
            int pilihan = JOptionPane.showConfirmDialog(this,
                    "Hapus kategori \"" + terpilih.getNama() + "\"?",
                    "Konfirmasi Hapus", JOptionPane.YES_NO_OPTION);
            if (pilihan != JOptionPane.YES_OPTION) {
                return;
            }
            controller.hapus(terpilih.getId());
            muatTabel();
            bersihkanForm();
        } catch (SQLException ex) {
            tampilkanError("Gagal menghapus kategori", ex);
        }
    }

    private Kategori bacaForm(int idKecuali) {
        String nama = txtNama.getText().trim();
        if (nama.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Nama kategori tidak boleh kosong.");
            txtNama.requestFocus();
            return null;
        }
        if (nama.length() > 50) {
            JOptionPane.showMessageDialog(this, "Nama kategori maksimal 50 karakter.");
            txtNama.requestFocus();
            return null;
        }
        String jenis = (String) cbJenis.getSelectedItem();
        try {
            if (controller.namaSudahAda(nama, jenis, idKecuali)) {
                JOptionPane.showMessageDialog(this,
                        "Kategori \"" + nama + "\" sudah ada untuk jenis " + jenis + ".");
                txtNama.requestFocus();
                return null;
            }
        } catch (SQLException ex) {
            tampilkanError("Gagal memeriksa nama kategori", ex);
            return null;
        }
        Kategori k = new Kategori();
        k.setNama(nama);
        k.setJenis(jenis);
        return k;
    }

    private Kategori kategoriTerpilih() {
        int baris = tabel.getSelectedRow();
        if (baris < 0 || dataTabel == null || baris >= dataTabel.size()) {
            JOptionPane.showMessageDialog(this, "Pilih kategori di tabel terlebih dahulu.");
            return null;
        }
        return dataTabel.get(baris);
    }

    private void isiFormDariBaris() {
        int baris = tabel.getSelectedRow();
        if (baris < 0 || dataTabel == null || baris >= dataTabel.size()) {
            return;
        }
        Kategori k = dataTabel.get(baris);
        txtNama.setText(k.getNama());
        cbJenis.setSelectedItem(k.getJenis());
        btnTambah.setEnabled(false);
        btnUbah.setEnabled(true);
        btnHapus.setEnabled(true);
    }

    private void bersihkanForm() {
        tabel.clearSelection();
        txtNama.setText("");
        cbJenis.setSelectedIndex(0);
        btnTambah.setEnabled(true);
        btnUbah.setEnabled(false);
        btnHapus.setEnabled(false);
    }
    
    private void tampilkanError(String pesan, SQLException ex) {
        JOptionPane.showMessageDialog(this, pesan + ":\n" + ex.getMessage(),
                "Kesalahan Database", JOptionPane.ERROR_MESSAGE);
    }
    
}
