package keuangan.Controller;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import keuangan.Model.Kategori;


public class KategoriController {

    public List<Kategori> getSemua() throws SQLException {
        String sql = "SELECT id, nama, jenis FROM kategori ORDER BY jenis, nama";
        List<Kategori> daftar = new ArrayList<>();
        try (Connection conn = Koneksi.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                daftar.add(bacaBaris(rs));
            }
        }
        return daftar;
    }

    public void tambah(Kategori k) throws SQLException {
        String sql = "INSERT INTO kategori (nama, jenis) VALUES (?, ?)";
        try (Connection conn = Koneksi.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, k.getNama());
            ps.setString(2, k.getJenis());
            ps.executeUpdate();
            try (ResultSet keys = ps.getGeneratedKeys()) {
                if (keys.next()) {
                    k.setId(keys.getInt(1));
                }
            }
        }
    }

    public void ubah(Kategori k) throws SQLException {
        String sql = "UPDATE kategori SET nama = ?, jenis = ? WHERE id = ?";
        try (Connection conn = Koneksi.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, k.getNama());
            ps.setString(2, k.getJenis());
            ps.setInt(3, k.getId());
            ps.executeUpdate();
        }
    }

    public void hapus(int id) throws SQLException {
        String sql = "DELETE FROM kategori WHERE id = ?";
        try (Connection conn = Koneksi.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.executeUpdate();
        }
    }

    public int jumlahTransaksi(int idKategori) throws SQLException {
        String sql = "SELECT COUNT(*) FROM transaksi WHERE id_kategori = ?";
        try (Connection conn = Koneksi.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, idKategori);
            try (ResultSet rs = ps.executeQuery()) {
                rs.next();
                return rs.getInt(1);
            }
        }
    }

    public boolean namaSudahAda(String nama, String jenis, int idKecuali) throws SQLException {
        String sql = "SELECT COUNT(*) FROM kategori WHERE LOWER(nama) = LOWER(?) AND jenis = ? AND id <> ?";
        try (Connection conn = Koneksi.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, nama);
            ps.setString(2, jenis);
            ps.setInt(3, idKecuali);
            try (ResultSet rs = ps.executeQuery()) {
                rs.next();
                return rs.getInt(1) > 0;
            }
        }
    }

    private Kategori bacaBaris(ResultSet rs) throws SQLException {
        Kategori k = new Kategori();
        k.setId(rs.getInt("id"));
        k.setNama(rs.getString("nama"));
        k.setJenis(rs.getString("jenis"));
        return k;
    }
}
