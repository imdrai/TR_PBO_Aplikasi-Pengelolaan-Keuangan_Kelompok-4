package keuangan;

import javax.swing.SwingUtilities;
import javax.swing.UIManager;
import keuangan.View.LoginForm;

public class Main {
    public static void main(String[] args) {
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
            // Jika gagal, Swing memakai tampilan bawaan; aplikasi tetap jalan.
        }
        SwingUtilities.invokeLater(() -> new LoginForm().setVisible(true));
    }
}
