package org.example;

import javax.swing.*;
import java.sql.*;

public class LoginFrame extends JFrame {
    private JTextField userField;
    private JPasswordField passField;
    private JButton loginButton;
    private Connection connection;

    public LoginFrame(Connection connection) {
        this.connection = connection;

        setTitle("Autentificare");
        setSize(300, 200);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        userField = new JTextField(15);
        passField = new JPasswordField(15);
        loginButton = new JButton("Login");

        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));

        panel.add(new JLabel("User:"));
        panel.add(userField);
        panel.add(Box.createVerticalStrut(20));

        panel.add(new JLabel("Parola:"));
        panel.add(passField);
        panel.add(Box.createVerticalStrut(10));

        panel.add(loginButton);

        add(panel);

        loginButton.addActionListener(e -> {
            String user = userField.getText();
            String pass = new String(passField.getPassword());

            int idUser = autentificare(user, pass);
            if (idUser != -1) {
                JOptionPane.showMessageDialog(this, "Autentificare reusita!");
                dispose();
                SwingUtilities.invokeLater(() -> new Afis(idUser).setVisible(true));
            } else {
                JOptionPane.showMessageDialog(this, "User sau parola incorecta!");
            }
        });
    }


    private int autentificare(String username, String parola) {
        String sql = "SELECT id_user FROM useri WHERE user = ? AND parola = ?";
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setString(1, username);
            stmt.setString(2, parola);
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return rs.getInt("id_user");
                }
            }
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Eroare la autentificare: " + e.getMessage());
        }
        return -1;
    }
}
