package keuangan.Controller;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import keuangan.Model.Kategori;
import keuangan.Model.Pemasukan;
import keuangan.Model.Pengeluaran;
import keuangan.Model.Transaksi;

// CRUD transaksi (Nayaka). Semua query memakai PreparedStatement.
public class TransaksiController {

    // Polymorphism: objek yang dibuat Pemasukan atau Pengeluaran sesuai jenisnya.
    public static Transaksi buat(String jenis) {
        return "PEMASUKAN".equals(jenis) ? new Pemasukan() : new Pengeluaran();
    }

    // READ: seluruh transaksi, terbaru di atas.
    public List<Transaksi> getSemua() throws SQLException {
        String sql = "SELECT id, tanggal, jenis, id_kategori, jumlah, keterangan, id_user "
                + "FROM transaksi ORDER BY tanggal DESC, id DESC";
        List<Transaksi> daftar = new ArrayList<>();
        try (Connection conn = Koneksi.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                Transaksi t = buat(rs.getString("jenis"));
                t.setId(rs.getInt("id"));
                t.setTanggal(rs.getDate("tanggal").toLocalDate());
                t.setIdKategori(rs.getInt("id_kategori"));
                t.setJumlah(rs.getDouble("jumlah"));
                t.setKeterangan(rs.getString("keterangan"));
                t.setIdUser(rs.getInt("id_user"));
                daftar.add(t);
            }
        }
        return daftar;
    }

    // CREATE
    public void tambah(Transaksi t) throws SQLException {
        String sql = "INSERT INTO transaksi (tanggal, jenis, id_kategori, jumlah, keterangan, id_user) "
                + "VALUES (?, ?, ?, ?, ?, ?)";
        try (Connection conn = Koneksi.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setDate(1, Date.valueOf(t.getTanggal()));
            ps.setString(2, t.getJenis());
            ps.setInt(3, t.getIdKategori());
            ps.setDouble(4, t.getJumlah());
            ps.setString(5, t.getKeterangan());
            ps.setInt(6, t.getIdUser());
            ps.executeUpdate();
            try (ResultSet keys = ps.getGeneratedKeys()) {
                if (keys.next()) {
                    t.setId(keys.getInt(1));
                }
            }
        }
    }

    // UPDATE (id_user tidak diubah: tetap pencatat awal)
    public void ubah(Transaksi t) throws SQLException {
        String sql = "UPDATE transaksi SET tanggal = ?, jenis = ?, id_kategori = ?, "
                + "jumlah = ?, keterangan = ? WHERE id = ?";
        try (Connection conn = Koneksi.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setDate(1, Date.valueOf(t.getTanggal()));
            ps.setString(2, t.getJenis());
            ps.setInt(3, t.getIdKategori());
            ps.setDouble(4, t.getJumlah());
            ps.setString(5, t.getKeterangan());
            ps.setInt(6, t.getId());
            ps.executeUpdate();
        }
    }

    // DELETE
    public void hapus(int id) throws SQLException {
        String sql = "DELETE FROM transaksi WHERE id = ?";
        try (Connection conn = Koneksi.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.executeUpdate();
        }
    }

    // Kategori untuk pilihan combo box. jenis = null berarti semua kategori.
    // Hanya membaca; pengelolaan kategori (tambah/ubah/hapus) ada di bagian Abdi.
    public List<Kategori> getKategori(String jenis) throws SQLException {
        String sql = "SELECT id, nama, jenis FROM kategori"
                + (jenis == null ? "" : " WHERE jenis = ?") + " ORDER BY nama";
        List<Kategori> daftar = new ArrayList<>();
        try (Connection conn = Koneksi.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            if (jenis != null) {
                ps.setString(1, jenis);
            }
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    Kategori k = new Kategori();
                    k.setId(rs.getInt("id"));
                    k.setNama(rs.getString("nama"));
                    k.setJenis(rs.getString("jenis"));
                    daftar.add(k);
                }
            }
        }
        return daftar;
    }
}
