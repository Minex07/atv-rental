package org.example;
import java.sql.Connection;
import javax.swing.SwingUtilities;


public class Main {
    public static void main(String[] args) {
        Connection connection = DatabaseConnection.connect();
        SwingUtilities.invokeLater(() -> {
            new LoginFrame(connection).setVisible(true);
        });
    }
}
