package keuangan.Controller;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class DashboardController {

    // Hasil ringkasan keuangan untuk ditampilkan di dashboard.
    public static class Ringkasan {
        private final double totalPemasukan;
        private final double totalPengeluaran;

        public Ringkasan(double totalPemasukan, double totalPengeluaran) {
            this.totalPemasukan = totalPemasukan;
            this.totalPengeluaran = totalPengeluaran;
        }

        public double getTotalPemasukan() {
            return totalPemasukan;
        }

        public double getTotalPengeluaran() {
            return totalPengeluaran;
        }

        public double getSaldo() {
            return totalPemasukan - totalPengeluaran;
        }
    }

    // Menjumlahkan seluruh transaksi usaha (semua user), dikelompokkan per jenis.
    public Ringkasan getRingkasan() throws SQLException {
        String sql = "SELECT "
                + "COALESCE(SUM(CASE WHEN jenis = 'PEMASUKAN' THEN jumlah END), 0) AS masuk, "
                + "COALESCE(SUM(CASE WHEN jenis = 'PENGELUARAN' THEN jumlah END), 0) AS keluar "
                + "FROM transaksi";
        try (Connection conn = Koneksi.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            rs.next();
            return new Ringkasan(rs.getDouble("masuk"), rs.getDouble("keluar"));
        }
    }
}
