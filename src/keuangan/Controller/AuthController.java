package keuangan.Controller;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import keuangan.Model.User;

public class AuthController {

    // Mengembalikan User jika username dan password cocok, null jika tidak.
    // Password di tabel users disimpan sebagai SHA-256 (hex), jadi input di-hash dulu.
    public User login(String username, String password) throws SQLException {
        String sql = "SELECT id, username, nama_lengkap FROM users WHERE username = ? AND password = ?";
        try (Connection conn = Koneksi.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, username);
            ps.setString(2, hashSha256(password));
            try (ResultSet rs = ps.executeQuery()) {
                if (!rs.next()) {
                    return null;
                }
                User user = new User();
                user.setId(rs.getInt("id"));
                user.setUsername(rs.getString("username"));
                user.setNamaLengkap(rs.getString("nama_lengkap"));
                // Hash password sengaja tidak disimpan di objek User yang aktif.
                return user;
            }
        }
    }

    public static String hashSha256(String teks) {
        try {
            MessageDigest md = MessageDigest.getInstance("SHA-256");
            byte[] hasil = md.digest(teks.getBytes(StandardCharsets.UTF_8));
            StringBuilder sb = new StringBuilder();
            for (byte b : hasil) {
                sb.append(String.format("%02x", b));
            }
            return sb.toString();
        } catch (NoSuchAlgorithmException e) {
            // SHA-256 wajib ada di setiap JVM, jadi ini tidak akan terjadi.
            throw new IllegalStateException(e);
        }
    }
}
