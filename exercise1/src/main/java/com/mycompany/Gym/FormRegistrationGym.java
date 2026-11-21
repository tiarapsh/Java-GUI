package com.mycompany.Gym;

import javax.swing.*;
import java.awt.event.*;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

public class FormRegistrationGym {
    public static void main(String[] args) {
        JFrame frame = new JFrame("Gym Member Registration Form");
        frame.setSize(420, 380);
        frame.setLayout(null);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Name Labels
        JLabel lblName = new JLabel("Member Name:");
        lblName.setBounds(20, 20, 120, 25);
        frame.add(lblName);

        // Name Input
        JTextField txtName = new JTextField();
        txtName.setBounds(150, 20, 230, 25);
        frame.add(txtName);

        // Age Labels
        JLabel lblAge = new JLabel("Age:");
        lblAge.setBounds(20, 60, 120, 25);
        frame.add(lblAge);

        // Age Input
        JTextField txtAge = new JTextField();
        txtAge.setBounds(150, 60, 230, 25);
        frame.add(txtAge);

        // Package Labels
        JLabel lblPackage = new JLabel("Gym Package:");
        lblPackage.setBounds(20, 100, 120, 25);
        frame.add(lblPackage);

        // Package Dropdown (JComboBox)
        String[] packageGym = {"Monthly", "3 Months", "Yearly"};
        JComboBox<String> cbPackage = new JComboBox<>(packageGym);
        cbPackage.setBounds(150, 100, 230, 25);
        frame.add(cbPackage);

        // Save Button
        JButton btnSave = new JButton("Member List");
        btnSave.setBounds(20, 150, 170, 30);
        frame.add(btnSave);

        // Reset Button
        JButton btnReset = new JButton("Reset");
        btnReset.setBounds(210, 150, 170, 30);
        frame.add(btnReset);

        // TextArea for results
        JTextArea areaResult = new JTextArea();
        areaResult.setBounds(20, 200, 360, 120);
        areaResult.setEditable(false);
        frame.add(areaResult);

        // SAVE TO MYSQL EVENT
        btnSave.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String name = txtName.getText().trim();
                String ageStr = txtAge.getText().trim();
                String gymPackage = cbPackage.getSelectedItem().toString();

                // Validation of empty inputs
                if (name.isEmpty() || ageStr.isEmpty()) {
                    JOptionPane.showMessageDialog(frame, "Name and age required!", "Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }

                // Age validation must be a number
                int age;
                try {
                    age = Integer.parseInt(ageStr);
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(frame, "Age must be a number!", "Error", JOptionPane.ERROR_MESSAGE);
                    return;
                }

                try {
                    // Connection to MySQL
                    Connection conn = DriverManager.getConnection(
                        "jdbc:mysql://localhost:3306/db_gym",
                        "root",
                        ""
                    );

                    // Query insert (disesuaikan dengan kolom tabel: nama, usia, paket)
                    String sql = "INSERT INTO member_gym (nama, usia, paket) VALUES (?, ?, ?)";
                    PreparedStatement stmt = conn.prepareStatement(sql);
                    stmt.setString(1, name);
                    stmt.setInt(2, age);
                    stmt.setString(3, gymPackage);

                    stmt.executeUpdate();
                    conn.close();

                    // Show results
                    areaResult.setText("SUCCESSFUL REGISTRATION:\n");
                    areaResult.append("Name: " + name + "\n");
                    areaResult.append("Age: " + age + "\n");
                    areaResult.append("Package: " + gymPackage + "\n");

                    JOptionPane.showMessageDialog(frame, "Gym member successfully registered!", "Success", JOptionPane.INFORMATION_MESSAGE);
                } catch (Exception ex) {
                    JOptionPane.showMessageDialog(frame, "Failed to save to database!\n" + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
                }
            }
        });

        // EVENT RESET FORM
        btnReset.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                txtName.setText("");
                txtAge.setText("");
                cbPackage.setSelectedIndex(0);
                areaResult.setText("");
            }
        });

        frame.setVisible(true);
    }
}