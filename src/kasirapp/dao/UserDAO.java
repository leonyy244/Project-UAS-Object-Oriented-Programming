package kasirapp.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import kasirapp.model.User;
import kasirapp.util.Koneksi;

/**
 * Data Access Object untuk tabel users.
 * Semua query SQL terkait user dikumpulkan di sini (Single Responsibility).
 */
public class UserDAO implements IUserDAO {

    @Override
    public User login(String username, String password) {
        String sql = "SELECT * FROM users WHERE username = ? AND password = ?";
        try (Connection conn = Koneksi.getConnection();
                PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, username);
            ps.setString(2, password);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                return new User(
                        rs.getInt("id_user"),
                        rs.getString("username"),
                        rs.getString("password"),
                        rs.getString("nama_lengkap"),
                        rs.getString("role")
                );
            }
        } catch (SQLException e) {
            System.err.println("Error login: " + e.getMessage());
        }
        return null; // login gagal
    }
}
