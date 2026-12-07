package keuangan.Controller;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class LaporanController {

    public static class BarisLaporan {
        private final LocalDate tanggal;
        private final String jenis;
        private final String kategori;
        private final double jumlah;
        private final String keterangan;
        private final String pencatat;

        public BarisLaporan(LocalDate tanggal, String jenis, String kategori,
                double jumlah, String keterangan, String pencatat) {
            this.tanggal = tanggal;
            this.jenis = jenis;
            this.kategori = kategori;
            this.jumlah = jumlah;
            this.keterangan = keterangan;
            this.pencatat = pencatat;
        }

        public LocalDate getTanggal() {
            return tanggal;
        }

        public String getJenis() {
            return jenis;
        }

        public String getKategori() {
            return kategori;
        }

        public double getJumlah() {
            return jumlah;
        }

        public String getKeterangan() {
            return keterangan;
        }

        public String getPencatat() {
            return pencatat;
        }
    }

    public static class RekapKategori {
        private final String kategori;
        private final String jenis;
        private final int jumlahTransaksi;
        private final double total;

        public RekapKategori(String kategori, String jenis, int jumlahTransaksi, double total) {
            this.kategori = kategori;
            this.jenis = jenis;
            this.jumlahTransaksi = jumlahTransaksi;
            this.total = total;
        }

        public String getKategori() {
            return kategori;
        }

        public String getJenis() {
            return jenis;
        }

        public int getJumlahTransaksi() {
            return jumlahTransaksi;
        }

        public double getTotal() {
            return total;
        }
    }

    public List<BarisLaporan> getRincian(LocalDate dari, LocalDate sampai, String jenis) throws SQLException {
        String sql = "SELECT t.tanggal, t.jenis, k.nama AS kategori, t.jumlah, t.keterangan, u.nama_lengkap "
                + "FROM transaksi t "
                + "JOIN kategori k ON k.id = t.id_kategori "
                + "JOIN users u ON u.id = t.id_user "
                + "WHERE t.tanggal BETWEEN ? AND ?"
                + (jenis == null ? "" : " AND t.jenis = ?")
                + " ORDER BY t.tanggal, t.id";
        List<BarisLaporan> daftar = new ArrayList<>();
        try (Connection conn = Koneksi.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            isiParameter(ps, dari, sampai, jenis);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    daftar.add(new BarisLaporan(
                            rs.getDate("tanggal").toLocalDate(),
                            rs.getString("jenis"),
                            rs.getString("kategori"),
                            rs.getDouble("jumlah"),
                            rs.getString("keterangan"),
                            rs.getString("nama_lengkap")));
                }
            }
        }
        return daftar;
    }

    public List<RekapKategori> getRekapKategori(LocalDate dari, LocalDate sampai, String jenis) throws SQLException {
        String sql = "SELECT k.nama AS kategori, t.jenis, COUNT(*) AS banyak, SUM(t.jumlah) AS total "
                + "FROM transaksi t "
                + "JOIN kategori k ON k.id = t.id_kategori "
                + "WHERE t.tanggal BETWEEN ? AND ?"
                + (jenis == null ? "" : " AND t.jenis = ?")
                + " GROUP BY k.id, k.nama, t.jenis "
                + "ORDER BY t.jenis, total DESC";
        List<RekapKategori> daftar = new ArrayList<>();
        try (Connection conn = Koneksi.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            isiParameter(ps, dari, sampai, jenis);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    daftar.add(new RekapKategori(
                            rs.getString("kategori"),
                            rs.getString("jenis"),
                            rs.getInt("banyak"),
                            rs.getDouble("total")));
                }
            }
        }
        return daftar;
    }

    private void isiParameter(PreparedStatement ps, LocalDate dari, LocalDate sampai, String jenis)
            throws SQLException {
        ps.setDate(1, Date.valueOf(dari));
        ps.setDate(2, Date.valueOf(sampai));
        if (jenis != null) {
            ps.setString(3, jenis);
        }
    }
}
