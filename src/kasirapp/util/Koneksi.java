package kasirapp.util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import javax.swing.JOptionPane;

/**
 * Kelas utilitas untuk membuka koneksi ke database MySQL (XAMPP).
 * Menggunakan pola Singleton sederhana agar koneksi mudah dikontrol.
 */
public class Koneksi {

    private static final String URL = "jdbc:mysql://localhost:3306/db_kasir";
    private static final String USER = "root";
    private static final String PASSWORD = "!Leonita24"; // default XAMPP kosong

    private static Connection connection;

    private Koneksi() {
        // mencegah instansiasi
    }

    public static Connection getConnection() {
        try {
            if (connection == null || connection.isClosed()) {
                Class.forName("com.mysql.cj.jdbc.Driver");
                connection = DriverManager.getConnection(URL, USER, PASSWORD);
            }
        } catch (ClassNotFoundException e) {
            JOptionPane.showMessageDialog(null,
                    "Driver MySQL (JDBC) tidak ditemukan.\n"
                    + "Pastikan mysql-connector-j sudah ditambahkan ke Libraries project.",
                    "Error Driver", JOptionPane.ERROR_MESSAGE);
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null,
                    "Gagal terhubung ke database:\n" + e.getMessage()
                    + "\n\nPastikan XAMPP (MySQL) sudah dijalankan dan database 'db_kasir' sudah dibuat.",
                    "Error Koneksi", JOptionPane.ERROR_MESSAGE);
        }
        return connection;
    }

    public static void closeConnection() {
        try {
            if (connection != null && !connection.isClosed()) {
                connection.close();
            }
        } catch (SQLException e) {
            System.err.println("Gagal menutup koneksi: " + e.getMessage());
        }
    }
}
