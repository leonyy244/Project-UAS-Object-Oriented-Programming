package kasirapp;

import javax.swing.SwingUtilities;
import javax.swing.UIManager;
import kasirapp.view.LoginForm;

/**
 * Entry point aplikasi Kasir.
 */
public class Main {

    public static void main(String[] args) {
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
            System.err.println("Gagal set Look and Feel: " + e.getMessage());
        }

        SwingUtilities.invokeLater(() -> {
            new LoginForm().setVisible(true);
        });
    }
}
