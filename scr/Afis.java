package org.example;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.sql.*;

public class Afis extends JFrame {
    private Connection connection;
    private int idUserConectat;

    public Afis(int idUserConectat) {
        this.idUserConectat = idUserConectat;
        this.connection = DatabaseConnection.connect();

        setTitle("Meniu principal");
        setSize(400, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JButton btnATVuri = new JButton("Vezi ATV-uri");
        JButton btnRezervari = new JButton("Vezi rezervarile mele");
        JButton btnAdauga = new JButton("Adauga rezervare");
        JButton btnSterge = new JButton("Sterge rezervare");

        btnATVuri.addActionListener(e -> afiseazaATVuri());
        btnRezervari.addActionListener(e -> afiseazaRezervari());
        btnAdauga.addActionListener(e -> adaugaRezervare());
        btnSterge.addActionListener(e -> stergeRezervare());

        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.add(btnATVuri);
        panel.add(Box.createVerticalStrut(10));
        panel.add(btnRezervari);
        panel.add(Box.createVerticalStrut(10));
        panel.add(btnAdauga);
        panel.add(Box.createVerticalStrut(10));
        panel.add(btnSterge);

        add(panel);

        if (connection == null) {
            JOptionPane.showMessageDialog(this, "Nu exista conexiune la baza de date.");
        }
    }

    private void afiseazaATVuri() {
        DefaultTableModel model = new DefaultTableModel();
        JTable table = new JTable(model);
        JScrollPane scrollPane = new JScrollPane(table);

        model.addColumn("ID");
        model.addColumn("Marca");
        model.addColumn("Model");
        model.addColumn("An fabricatie");
        model.addColumn("Stoc");
        model.addColumn("Pret pe zi");

        String sql = "SELECT * FROM atvuri";
        try (Statement stmt = connection.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                model.addRow(new Object[]{
                        rs.getInt("id_atv"),
                        rs.getString("marca"),
                        rs.getString("model"),
                        rs.getInt("an_fabricatie"),
                        rs.getString("stoc"),
                        rs.getString("pret_pe_zi")
                });
            }

            JFrame f = new JFrame("ATV-uri");
            f.setSize(600, 400);
            f.setLocationRelativeTo(null);
            f.add(scrollPane);
            f.setVisible(true);

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Eroare la afisare ATV-uri: " + e.getMessage());
        }
    }

    private void afiseazaRezervari() {
        DefaultTableModel model = new DefaultTableModel();
        JTable table = new JTable(model);
        JScrollPane scrollPane = new JScrollPane(table);

        model.addColumn("ID rezervare");
        model.addColumn("ID ATV");
        model.addColumn("Data inceput");
        model.addColumn("Data sfarsit");
        model.addColumn("Pret total");

        String sql = "SELECT id_rezervare, id_atv, data_inceput, data_sfarsit, pret_total FROM rezervari WHERE id_client = ?";
        try (PreparedStatement stmt = connection.prepareStatement(sql)) {
            stmt.setInt(1, idUserConectat);
            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                model.addRow(new Object[]{
                        rs.getInt("id_rezervare"),
                        rs.getInt("id_atv"),
                        rs.getDate("data_inceput"),
                        rs.getDate("data_sfarsit"),
                        rs.getDouble("pret_total")
                });
            }

            JFrame f = new JFrame("Rezervarile mele");
            f.setSize(600, 400);
            f.setLocationRelativeTo(null);
            f.add(scrollPane);
            f.setVisible(true);

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(this, "Eroare la afisare rezervari: " + e.getMessage());
        }
    }

    private void adaugaRezervare() {
        try {
            String idAtvStr = JOptionPane.showInputDialog(this, "ID ATV:");
            String dataInceput = JOptionPane.showInputDialog(this, "Data inceput (YYYY-MM-DD):");
            String dataSfarsit = JOptionPane.showInputDialog(this, "Data sfarsit (YYYY-MM-DD):");

            if (idAtvStr == null || dataInceput == null || dataSfarsit == null) return;

            int idAtv = Integer.parseInt(idAtvStr);
            String sql = "INSERT INTO rezervari (id_client, id_atv, data_inceput, data_sfarsit) VALUES (?, ?, ?, ?)";
            try (PreparedStatement stmt = connection.prepareStatement(sql)) {
                stmt.setInt(1, idUserConectat);
                stmt.setInt(2, idAtv);
                stmt.setDate(3, Date.valueOf(dataInceput));
                stmt.setDate(4, Date.valueOf(dataSfarsit));
                stmt.executeUpdate();
                JOptionPane.showMessageDialog(this, "Rezervare adaugata cu succes!");
            }

        } catch (SQLException | NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Eroare la adaugare rezervare: " + e.getMessage());
        }
    }

    private void stergeRezervare() {
        try {
            String idRezervareStr = JOptionPane.showInputDialog(this, "ID rezervare de sters:");
            if (idRezervareStr == null) return;

            int idRezervare = Integer.parseInt(idRezervareStr);

            String sql = "DELETE FROM rezervari WHERE id_rezervare = ? AND id_client = ?";
            try (PreparedStatement stmt = connection.prepareStatement(sql)) {
                stmt.setInt(1, idRezervare);
                stmt.setInt(2, idUserConectat);
                int rows = stmt.executeUpdate();
                if (rows > 0) {
                    JOptionPane.showMessageDialog(this, "Rezervare stearsa cu succes!");
                } else {
                    JOptionPane.showMessageDialog(this, "Nu exista aceasta rezervare sau nu aveti drepturi să o stergeti.");
                }
            }

        } catch (SQLException | NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Eroare la stergere rezervare: " + e.getMessage());
        }
    }
}
